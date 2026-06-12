import java.util.Scanner;

public class Adminster implements People{
private String account;
private String password;
public Adminster(String []Info){
    account=Info[0];
    password=Info[1];
}
public String ToFile(){
    return account+","+password;
}
public String GetAccount(){
    return account;
}
public String GetPassword(){
    return password;
}
@Override
public void displayMenu(Scanner scanner){
    boolean flag=false;
    while(true){
        ClearConsole.clearScreen();
        System.out.println("0.退出           1.审核商品信息 ");
        System.out.println("2.审核用户信息     3.重置用户密码 ");
        int op=scanner.nextInt();
        switch (op){
            case 0:
                flag=true;
                break;
            case 1:
                AuditGood(scanner);
                break;
            case 2:
                AuditAccount(scanner);
                break;
            case 3:
                ResetAccountPassword(scanner);
                break;
            default:
                System.out.println("无效操作...");
                break;
        }
        if(flag){
            System.out.println("尊贵的"+account+"管理员欢迎下次再来...");
            break;
        }
    }
}
public void AuditGood(Scanner scanner){
    boolean ifexist=false;
    boolean flag=false;
    ClearConsole.clearScreen();
    for(String Key:OnlineShoppingStore.onlineShoppingStore.goodList.keySet()){
        Good good=OnlineShoppingStore.onlineShoppingStore.goodList.get(Key);
        if(good.getState().equals("未审核")){
            ifexist=true;
            System.out.println("以下是需要审核的商品信息:");
            good.getAllInfo();
            System.out.println("1.审核通过     2.审核未通过   else.停止审核");
            int op=scanner.nextInt();
            switch (op){
                case 1:
                    good.setState("On Sale");
                    OnlineShoppingStore.onlineShoppingStore.goodList.put(good.getGoodName(),good);
                    break;
                case 2:
                    System.out.println("请说明未通过原因:");
                    String reason=scanner.next();
                    good.setState("审核未通过,理由:"+reason);
                    OnlineShoppingStore.onlineShoppingStore.goodList.put(good.getGoodName(),good);
                    break;
                default:
                    flag=true;
                    break;
            }
        }
        if(flag==true){
            break;
        }
    }
    if(ifexist==false){
        System.out.println("没有需要审核的商品信息哦...");
    }
}
public void DeleteGood(Scanner scanner){
    System.out.println("请输入您想要删除的商品名:");
    String goodname=scanner.next();
    if(!OnlineShoppingStore.getInstance().goodList.containsKey(goodname)){
        System.out.println("您输入的商品名未找到...");
    }else{
        System.out.println("以下是您想删除商品的信息:");
        OnlineShoppingStore.getInstance().goodList.get(goodname).getAllInfo();
        System.out.println("是否继续删除操作:");
        System.out.println("1.继续     else.取消");
        int op=scanner.nextInt();
        switch (op){
            case 1:
                OnlineShoppingStore.getInstance().goodList.remove(goodname);
                System.out.println("删除商品成功...");
                break;
            default:break;
        }
    }
}
public void AuditAccount(Scanner scanner){
    boolean ifexist=false;
    boolean flag=false;
    ClearConsole.clearScreen();
    for(String Key:OnlineShoppingStore.onlineShoppingStore.userList.keySet()){
        User user=OnlineShoppingStore.onlineShoppingStore.userList.get(Key);
        if(user.getState().equals("未审核")){
            ifexist=true;
            System.out.println("以下是需要审核的用户信息:");
            System.out.println(user);
            System.out.println("1.审核通过     2.审核未通过   else.停止审核");
            int op=scanner.nextInt();
            switch (op){
                case 1:
                    user.setState("审核通过");
                    OnlineShoppingStore.onlineShoppingStore.userList.put(user.getAccount(),user);
                    break;
                case 2:
                    System.out.println("请说明未通过原因:");
                    String reason=scanner.next();
                    user.setState("审核未通过,理由:"+reason);
                    break;
                default:
                    flag=true;
                    break;
            }
        }
        if(flag==true){
            break;
        }
    }
    if(ifexist==false){
        System.out.println("没有需要审核的用户信息哦...");
    }
}
public void ResetAccountPassword(Scanner scanner){
    System.out.println("请输入需要重置的账号名:");
    String account=scanner.next();
    if(!OnlineShoppingStore.onlineShoppingStore.userList.containsKey(account)){
        System.out.println("该账号不存在，密码重置失败...");
    }else{
        OnlineShoppingStore.onlineShoppingStore.userList.get(account).setPassword(account);//重置密码与账号名一致
        System.out.println("账号"+account+"密码重置成功...");
    }
}
}
