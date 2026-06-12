import java.util.InputMismatchException;
import java.util.Scanner;

public class Test {

    public static void main(String[] args) {

        // ✅ 全局异常捕获器：任何线程抛出未捕获异常时都会触发
        Thread.setDefaultUncaughtExceptionHandler((thread, exception) -> {
            System.out.println(ColorText.RED + "\n⚠ 系统发生未处理异常：" + exception.getMessage() + ColorText.RESET);
            exception.printStackTrace();

            try {
                System.out.println(ColorText.YELLOW + "系统正在自动保存数据，请稍候..." + ColorText.RESET);
                OnlineShoppingStore.getInstance().DataExport();
                System.out.println(ColorText.GREEN + "数据保存成功，程序即将安全退出。" + ColorText.RESET);
            } catch (Exception e) {
                System.out.println(ColorText.RED + "数据保存失败：" + e.getMessage() + ColorText.RESET);
            }

            System.exit(1);
        });

        // 正常启动部分
        OnlineShoppingStore onlineShoppingStore = OnlineShoppingStore.getInstance();
        Visiter visiter = new Visiter();
        Scanner scanner = new Scanner(System.in);

        // 启动物流线程
        for (String key : onlineShoppingStore.logisticsList.keySet()) {
            Thread thread = new Thread(onlineShoppingStore.logisticsList.get(key));
            thread.setPriority(10);
            thread.start();
        }

        // 主菜单循环
        while (!visiter.getIflogin()) {
            try {
                boolean flag = false;

                System.out.println("欢迎来到我们的网上购物商城，选择我们是一个非常正确的选择:");
                System.out.println("至今为止我们已经服务了" + ColorText.PURPLE + onlineShoppingStore.UpdatestAccount + ColorText.RESET
                        + "名顾客,共收录了" + ColorText.BLUE + onlineShoppingStore.UpdatestGoodRank + ColorText.RESET
                        + "件商品\n与" + ColorText.BLACK + onlineShoppingStore.logisticsList.size() + ColorText.RESET
                        + "个物流公司建立合作关系,共处理了" + ColorText.CYAN + onlineShoppingStore.OrderNumber
                        + ColorText.RESET + "件订单!!!");
                System.out.println("0.退出          1.登录             2.注册");

                System.out.print("请选择操作：");
                String input = scanner.nextLine().trim();
                int op;

                try {
                    op = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println(ColorText.RED + "请输入数字选项！" + ColorText.RESET);
                    continue;
                }

                switch (op) {
                    case 0:
                        flag = true;
                        break;
                    case 1:
                        visiter.LogIn(scanner);
                        visiter.LogOut();
                        break;
                    case 2:
                        visiter.Register(scanner);
                        break;
                    default:
                        System.out.println(ColorText.RED + "无效选项，请重新输入。" + ColorText.RESET);
                        break;
                }

                if (flag) break;

            } catch (InputMismatchException e) {
                System.out.println(ColorText.RED + "输入类型错误，请输入数字！" + ColorText.RESET);
                scanner.nextLine(); // 清空错误输入
            } catch (Exception e) {
                // 捕获普通异常（比如逻辑错误）
                System.out.println(ColorText.RED + "系统运行中出现错误：" + e.getMessage() + ColorText.RESET);
                e.printStackTrace();
                try {
                    onlineShoppingStore.DataExport();
                    System.out.println(ColorText.YELLOW + "异常数据已自动保存。" + ColorText.RESET);
                } catch (Exception ex) {
                    System.out.println(ColorText.RED + "自动保存失败：" + ex.getMessage() + ColorText.RESET);
                }
            }
        }

        scanner.close();
        onlineShoppingStore.DataExport();
    }
}