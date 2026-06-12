import java.io.*;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Predicate;

@FunctionalInterface
interface AccountIn{
    void accountin(String name, int age, String gender, String telephone);
}
@FunctionalInterface
interface SearchWay {
    boolean search(Good good);
}
// 数据处理接口
@FunctionalInterface
interface DataProcessor {
    void process(String[] values);
}
@FunctionalInterface
interface People {
    public  void displayMenu(Scanner scanner);
}
@FunctionalInterface
interface Operation{
    public void operation();
}
public class Strategy {
    // 搜索商品的方法
    public static void searchGoods(Scanner scanner, SearchWay searchWay) {
        OnlineShoppingStore onlineShoppingStore = OnlineShoppingStore.getInstance();
        boolean found = false;
        System.out.println("搜索结果：");

        for (Good good : onlineShoppingStore.goodList.values()) {
            if (searchWay.search(good)) {
                System.out.println(good);
                found = true;
            }
        }
        if (!found) {
            System.out.println(ColorText.RED+"没有找到相关商品..."+ColorText.RESET);
        }
    }
    public static void importFromFile(String filePath,DataProcessor processor) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values != null && values.length > 0){
                    processor.process(values);
                }
            }
        } catch (IOException e) {
            System.out.println("文件未找到，请检查路径：" + filePath);
            e.printStackTrace();
        }
    }
    // 通用的文件写入方法
    public static void writeToFile(List<String> data, String filePath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (String row : data) {
                bw.write(row);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("文件写入异常: " + filePath);
            e.printStackTrace();
        }
    }
    public static void EnsureOperation(Scanner scanner,Operation operation){
        System.out.println("是否继续此操作");
        System.out.println("1.是    else.否");
        int op=scanner.nextInt();
        switch (op){
            case 1:
                operation.operation();
                break;
            default:System.out.println("操作已撤销...");
        }
    }
    public static void findGoodByCondition(Customer customer,Predicate<PayedCustomedGood> condition, String notFoundMessage) {
        Optional<PayedCustomedGood> result =customer.payedgoodList.stream()
                .filter(condition)
                .findFirst();
        if (result.isPresent()) {
            System.out.println(result.get());
        } else {
            System.out.println(notFoundMessage);
        }
    }
    public static void checkAndExecute(boolean flag, Runnable action) {
        if (flag) {
            action.run();  // 执行对应的操作
        } else {
            System.out.println("由于信息未被管理员审核通过，无法使用该功能...");
        }
    }
}
