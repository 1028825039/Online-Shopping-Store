import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Merchant implements People{
    private String name;
    private String account;
    private String password;
    private List<Address> addresses;
    public Merchant(String[] Info){
        this.account=Info[0];
        this.password=Info[1];
        this.name=Info[2];
        this.addresses=new ArrayList<>();
    }
    public Merchant(String account,String password,String name){
        this.account=account;
        this.password=password;
        this.name=name;
        this.addresses=new ArrayList<>();
    }
    public void AddressIn(Address address){
        this.addresses.add(address);
    }
    public String getPassword(){
        return password;
    }
    public String getAccount(){
        return account;
    }
    public String getName(){
        return name;
    }
    @Override
    public void displayMenu(Scanner scanner){
        boolean flag=false;
    while(true){
        ClearConsole.clearScreen();
        System.out.println("0.退出          1.查看已有商品");
        System.out.println("2.增加新商品     3.修改原商品信息");
        int op=scanner.nextInt();
        switch (op){
            case 0:
                flag=true;
                break;
            case 1:
                Strategy.searchGoods(scanner, good -> good.getMerchantName().contains(name));
                break;
            case 2:
                AddGood(scanner);
                break;
            case 3:
                ModifyGoodInfo(scanner);
                break;
            default:
                break;
        }
        if(flag==true){
            System.out.println("尊贵的"+account+"商户欢迎下次再来...");
            break;
        }
    }
    }
    public String MerchantInfoToFile(){
        return account+","+password+","+name;
    }
    public List<String> AddressToFile(){
        List<String> temp=new ArrayList<>();
        for(int i=0;i<addresses.size();++i){
            temp.add(name+","+addresses.get(i).toFile());
        }
        return temp;
    }
    public void AddGood(Scanner scanner){
        System.out.println("请输入商品名:");
        scanner.nextLine();
        String goodname=scanner.nextLine();
        System.out.println("请输入商品价格:");
        String  price=scanner.next();
        System.out.println("请输入商品库存:");
        int number=scanner.nextInt();
        scanner.nextLine();
        System.out.println("请输入商品详细描述:");
        String description=scanner.nextLine();
        description.replaceAll(",","，");
        System.out.println("请输入商品所在地址:");
        Address address=new Address(scanner);
        System.out.println("请输入商品关键词(结束请输入end,每个关键词换行分开):");
        List<String> keyword=new ArrayList<>();
        while(true){
            String temp=scanner.next();
            if(temp.equals("end")){
                break;
            }
            keyword.add(temp);
        }
        Good good=new Good(OnlineShoppingStore.getInstance().UpdatestGoodRank+1,this.name
                ,goodname,price,number,description,address,keyword);
        System.out.println("以下是你输入的商品信息，请检查是否有误:");
        good.getAllInfo();
        System.out.println("1.确认无误    else.信息有误，取消添加");
        int op=scanner.nextInt();
        switch (op){
            case 1:
                OnlineShoppingStore.onlineShoppingStore.goodList.put(goodname,good);
                OnlineShoppingStore.onlineShoppingStore.UpdatestGoodRank++;
                break;
            default:break;
        }
    }
    public void ModifyGoodInfo(Scanner scanner){
        System.out.println("请输入你想修改的商品名");
        String goodName=scanner.next();
        if(!OnlineShoppingStore.getInstance().goodList.containsKey(goodName)){
            System.out.println("您输入的商品名未找到...");
        }else{
            Good good=OnlineShoppingStore.getInstance().goodList.get(goodName);
            System.out.println("以下是你输入的商品信息:");
            good.getAllInfo();
            System.out.println("请输入您想修改商品内容(请输入数字):");
            System.out.println("1.商品价格     2.商品库存    3.商品状态");
            System.out.println("       4.商品描述     5.商品地址      ");
            System.out.println("       6.商品关键字   else.退出      ");
            int op=scanner.nextInt();
            switch (op){
                case 1:
                    Strategy.EnsureOperation(scanner,()->{
                        System.out.println("请输入修改后的商品价格: ");
                        String Price=scanner.next();
                        good.setPrice(Price);
                    });
                case 2:
                    Strategy.EnsureOperation(scanner,()-> {
                        System.out.println("请输入修改后的商品库存: ");
                        int number=scanner.nextInt();
                        good.setNumber(number);
                    });
                case 3:
                    Strategy.EnsureOperation(scanner,()-> {
                        good.setState("Off shelves");
                    });
                    break;
                case 4:
                    Strategy.EnsureOperation(scanner,()-> {
                        System.out.println("请输入修改后的商品描述:");
                        String description=scanner.nextLine();
                        good.setDesription(description);
                    });
                    break;
                case 5:
                    Strategy.EnsureOperation(scanner,()-> {
                        System.out.println("请输入修改后的地址:");
                        Address address=new Address(scanner);
                        good.setAddress(address);
                    });
                    break;
                case 6:
                    Strategy.EnsureOperation(scanner,()-> {
                        System.out.println("请输入修改后的关键词");
                        //...具体功能实现
                    });
                    break;
                default:break;
            }
            OnlineShoppingStore.onlineShoppingStore.goodList.put(goodName,good);
        }
    }
}
