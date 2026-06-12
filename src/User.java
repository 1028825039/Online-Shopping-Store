import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class User extends Customer implements People {
    private String name;
    private int age;
    private String gender;
    private String telephone;
    private String State;

    public User(String []Info) {
        this.account = Info[0];
        this.password = Info[1];
        this.name=Info[2];
        this.age=Integer.parseInt(Info[3]);
        this.gender=Info[4];
        this.telephone=Info[5];
        this.level=Info[6];
        this.SumPay=Double.parseDouble(Info[7]);
        this.State=Info[8];
    }
    public User(String account,String password,String name,int age,String gender,String telephone){
        this.account=account;
        this.password=password;
        this.name=name;
        this.age=age;
        this.gender=gender;
        this.telephone=telephone;
        this.SumPay=0;
        level="普通用户";
        this.State="未审核";
    }
    @Override
    public void displayMenu(Scanner scanner){
        boolean ifexit=false;
        boolean flag=State.equals("审核通过");
        getReceiveInfo(scanner);//获取货物到货信息
        if(!flag){
            if(State.equals("未审核")){
                System.out.println("由于您的信息未被审核，你的权限仅限于搜索商品和修改密码和个人信息...");
            }else{
                System.out.println(State);
            }
        }
        while(true){
            ClearConsole.clearScreen();
                    System.out.println(ColorText.YELLOW+"                菜单                 ");
                    System.out.println("1.搜索商品    2.加入购物车    3.购买商品 ");
                    System.out.println("      4.查看购物车   5.查看购物记录");
                    System.out.println("      6.修改密码     7.重新提交信息"+ColorText.RESET);
            int op=scanner.nextInt();
            switch (op){
                case 1:
                    this.browseGoods(scanner);
                    break;
                case 2:
                    Strategy.checkAndExecute(flag, () -> this.chooseProductAndAddToCart(scanner, false));
                    break;
                case 3:
                    Strategy.checkAndExecute(flag, () -> this.chooseProductAndAddToCart(scanner, true));
                    break;
                case 4:
                    Strategy.checkAndExecute(flag, () -> this.manageShoppingCart(scanner));
                    break;
                case 5:
                    Strategy.checkAndExecute(flag, () -> this.VisitShoppingLog(scanner));
                    break;
                case 6:
                    if(!resetPassword(scanner)){
                        ifexit=true;
                    }
                    break;
                case 7:
                    resubmitInfo(scanner);
                    break;
                default:
                    ifexit=true;
                    break;
            }
            if(ifexit==true){
                System.out.println("尊贵的"+account+"用户欢迎下次再来...");
                break;
            }
        }
    }
    //重新提交个人信息
    public void resubmitInfo(Scanner scanner){
        OnlineShoppingStore.onlineShoppingStore.AccountInfoIn(scanner,(name,age,gender,telephone)->{
            this.name=name;this.age=age;this.gender=gender;this.telephone=telephone;this.State="未审核";
        });
    }
    // 修改密码
    public boolean resetPassword(Scanner scanner) {
        int cnt = 0;

        while (cnt < 3) {
            ClearConsole.clearScreen(); // 清屏

            // 如果是第一次，验证原密码
            if (cnt == 0) {
                System.out.println("请输入原密码确保是本人登录...");
                String oldPassword = scanner.next();
                if (!oldPassword.equals(this.password)) {
                    cnt++;
                    System.out.println("原密码输入错误... 请重新输入");
                    continue; // 重新输入原密码
                }
            }

            // 输入新密码
            System.out.println("请输入修改后的密码...");
            String newPassword = scanner.next();

            // 确认新密码
            System.out.println("请确认修改后的密码...");
            String repeatPassword = scanner.next();

            // 检查密码是否一致
            if (!newPassword.equals(repeatPassword)) {
                System.out.println("两次输入的修改后密码不同，密码修改失败...");
            } else {
                setPassword(newPassword); // 设置新密码
                return true;
            }

            // 达到最大尝试次数时退出
            if (cnt == 3) {
                System.out.println("你已连续输入3次错误，系统已将您强制退出...");
                break;
            }
        }

        return false; // 密码修改失败
    }

    // 设置密码
    public void setPassword(String password) {
        this.password = password;
    }

    // 获取密码
    public String getPassword() {
        return password;
    }

    //获取账号
    public String getAccount(){
        return this.account;
    }
    // 获取名称
    public String getName() {
        return name;
    }

    // 输出对象信息
    @Override
    public String toString() {
        return "account: " + account + " name : " + name + " age : " + age + " gender : " + gender+"telephone:"+telephone;
    }

    // 转换为文件格式字符串
    public String toFile() {
        return account + "," + password + "," + name + "," + age + "," + gender + "," + telephone + "," + level+","+SumPay+","+State;
    }

    // 将地址转换为文件格式的 List
    public List<String> AddressToFile() {
        List<String> addressToFile = new ArrayList<>();
        for (int i = 0; i < this.address.size(); ++i) {
            addressToFile.add(account + "," + this.address.get(i).toFile());
        }
        return addressToFile;
    }

    // 将已支付商品的购物记录转换为文件格式的 List
    public List<String> ShoppingLogInFile() {
        List<String> shoppingLogInFile = new ArrayList<>();
        for (int i = 0; i < payedgoodList.size(); ++i) {
            shoppingLogInFile.add(payedgoodList.get(i).toFile());
        }
        return shoppingLogInFile;
    }

    // 将购物车商品转换为文件格式的 List
    public List<String> ShoppingCartInFile() {
        List<String> shoppingCartInFile = new ArrayList<>();
        for (int i = 0; i < shoppingCart.size(); ++i) {
            shoppingCartInFile.add(account + "," + shoppingCart.get(i).toFile());
        }
        return shoppingCartInFile;
    }
    public String getState(){
        return State;
    }
    public void setState(String State){
        this.State=State;
    }
}
