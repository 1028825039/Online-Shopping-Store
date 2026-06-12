
import java.util.Scanner;

public class Visiter {
    private boolean iflogin;
    private User user;
    private Adminster adminster;
    private Merchant merchant;
    //初始状态：未登录
    Visiter(){
        iflogin=false;
        user=null;
        adminster=null;
    }
    //登录
    public void LogIn(Scanner scanner){
        System.out.println("请输入账号：");
        String account=scanner.next();
        System.out.println("请输入密码: ");
        String password=scanner.next();
        int result=OnlineShoppingStore.onlineShoppingStore.Match(account,password);
        if(result==0){
            adminster=OnlineShoppingStore.onlineShoppingStore.adminsters.get(account);
            iflogin=true;
            adminster.displayMenu(scanner);
        }else if(result==1){
            user=OnlineShoppingStore.onlineShoppingStore.userList.get(account);
            iflogin=true;
            user.displayMenu(scanner);
        }else if(result==2){
            merchant=OnlineShoppingStore.onlineShoppingStore.merchantList.get(account);
            iflogin=true;
            merchant.displayMenu(scanner);
        }
    }
    //登出
    public void LogOut(){
        iflogin=false;
        user=null;
        adminster=null;
    }
    //获得Visiter状态是否已登录
    public boolean getIflogin(){
        return iflogin;
    }
    //注册
    public void Register(Scanner scanner){
        System.out.println("请选择注册成为商户或是用户:");
        System.out.println("1.成为用户     2.成为商户    else.退出");
        int op=scanner.nextInt();
        switch (op){
            case 1:
                OnlineShoppingStore.onlineShoppingStore.AccountInfoIn(scanner,(name,age,gender,telephone)->{
                    OnlineShoppingStore.onlineShoppingStore.ModifyInfo(name,age,gender,telephone);
                    String account=String.valueOf((100001+(OnlineShoppingStore.onlineShoppingStore.UpdatestAccount++)));
                    User user=new User(account,"123456",name,age,gender,telephone);
                    System.out.println(ColorText.RED+"您输入的信息没有格式问题,管理员审核通过后将为你打开更多功能模块（现在登录仅支持商品查询）..."+ColorText.RESET);
                    System.out.println("您的账号是:"+ColorText.CYAN+user.getAccount()+ColorText.RESET+"您的初始密码是:"+ColorText.CYAN+user.getPassword()+ColorText.RESET);
                    OnlineShoppingStore.onlineShoppingStore.userList.put(account,user);
                });
                break;
            case 2:
                System.out.println("请输入您的商户名:");
                scanner.next();
                String name=scanner.nextLine();
                String account=String.valueOf(10000001+(OnlineShoppingStore.onlineShoppingStore.UpdatestMerchant)++);
                Merchant merchant=new Merchant(account,"888888",name);
                OnlineShoppingStore.onlineShoppingStore.merchantList.put(account,merchant);
                System.out.println("您的账号是:"+ColorText.CYAN+merchant.getAccount()+ColorText.RESET+"您的初始密码是:"+ColorText.CYAN+merchant.getPassword()+ColorText.RESET);
                break;
            default: break;
        }
    }
}

