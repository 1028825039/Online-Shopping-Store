import java.io.*;
import java.util.*;

public class OnlineShoppingStore {
    public static OnlineShoppingStore onlineShoppingStore;
    private static final String AdminsterFilePath="src/Resource/Adminster.csv";
    private static final String AccountFilePath="src/Resource/AccountInfo.csv";
    private static final String UserAddressFilePath="src/Resource/UserAddress.csv";
    private static final String GoodAddressFilePath="src/Resource/GoodAddress.csv";
    private static final String GoodKeyWordFilePath="src/Resource/GoodKeyWord.csv";
    private static final String ShoppingLogFilePath="src/Resource/ShoppingLog.csv";
    private static final String ShoppingCartFilePath="src/Resource/ShoppingCart.csv";
    private static final String GoodFilePath="src/Resource/Good.csv";
    private static final String ImportantInfoFilePath="src/Resource/ImportantInfo.csv";
    private static final String LogisticsFilePath="src/Resource/Logistics.csv";
    private static final String LogisticsInfoFilePath="src/Resource/LogisticsInfo.csv";
    private static final String MerchantInfoFilePath="src/Resource/MerchantInfo.csv";
    private static final String MerchantAddressFilePath="src/Resource/MerchantAddress.csv";
    public HashMap<String,Logistics> logisticsList;
    public HashMap<String,User> userList;
    public HashMap<String,Good> goodList;
    public HashMap<String,Adminster> adminsters;
    public HashMap<String,Merchant> merchantList;
    public int UpdatestAccount;
    public int UpdatestGoodRank;
    public int OrderNumber;
    public int UpdatestMerchant;
    private OnlineShoppingStore(){
        userList=new HashMap<>();
        goodList=new HashMap<>();
        adminsters=new HashMap<>();
        logisticsList=new HashMap<>();
        merchantList=new HashMap<>();
        DataImport();
    }
    public static OnlineShoppingStore getInstance(){
        if(onlineShoppingStore==null){
            onlineShoppingStore=new OnlineShoppingStore();
        }
        return onlineShoppingStore;
    }
    public String ImportantInfoToFile(){
        return UpdatestAccount+","+UpdatestGoodRank+","+OrderNumber+","+UpdatestMerchant;
    }
    private void DataImport() {
        //管理员信息导入
        Strategy.importFromFile(AdminsterFilePath, values -> {
            adminsters.put(values[0], new Adminster(values));
        });

        // 账户基本信息导入
        Strategy.importFromFile(AccountFilePath, values -> {
            int x = Integer.parseInt(values[0]);
            if (x > UpdatestAccount) {
                UpdatestAccount = x + 1;
            }
            userList.put(values[0], new User(values));
        });

        // 快递公司导入
        Strategy.importFromFile(LogisticsFilePath, values -> {
            logisticsList.put(values[0], new Logistics(values[0]));
        });

        // 快递物流信息导入
        Strategy.importFromFile(LogisticsInfoFilePath, values -> {
            if (logisticsList.containsKey(values[0])) {
                logisticsList.get(values[0]).getTransports().add(new Transport(
                        values, new Address(Arrays.copyOfRange(values, 3, 7)),
                        new Address(Arrays.copyOfRange(values, 6, 10)),
                        Integer.parseInt(values[10]), values[11]));
            }
        });

        // 用户地址导入
        Strategy.importFromFile(UserAddressFilePath, values -> {
            if (userList.containsKey(values[0])) {
                userList.get(values[0]).AddressIn(new Address(values));
            }
        });

        // 商品列表导入
        Strategy.importFromFile(GoodFilePath, values -> {
            goodList.put(values[2], new Good(values));
        });

        // 处理商品地址导入
        Strategy.importFromFile(GoodAddressFilePath, values -> {
            if (goodList.containsKey(values[0])) {
                goodList.get(values[0]).AddressIn(new Address(values));
            }
        });

        // 商品关键词导入
        Strategy.importFromFile(GoodKeyWordFilePath, values -> {
            if (goodList.containsKey(values[0])) {
                goodList.get(values[0]).KeyWordIn(values);
            }
        });

        // 处理购物日志与购物车导入
        Strategy.importFromFile(ShoppingLogFilePath, values -> {
            if (userList.get(values[1]) != null) {
                userList.get(values[1]).ShoppingLogIn(new PayedCustomedGood(
                        values[1], values[0], Integer.parseInt(values[2]),
                        new CustomeGood(Arrays.copyOfRange(values, 2, 8)),
                        values[8], values[9],
                        new Address(Arrays.copyOfRange(values, 9, 13)),
                        new Address(Arrays.copyOfRange(values, 12, 16))
                ));
            }
        });

        // 购物车导入
        Strategy.importFromFile(ShoppingCartFilePath, values -> {
            if (userList.get(values[0]) != null) {
                userList.get(values[0]).ShoppingCartIn(new CustomeGood(values));
            }
        });

        // 重要信息导入
        Strategy.importFromFile(ImportantInfoFilePath, values -> {
            UpdatestAccount = Integer.parseInt(values[0]);
            UpdatestGoodRank = Integer.parseInt(values[1]);
            OrderNumber = Integer.parseInt(values[2]);
            UpdatestMerchant = Integer.parseInt(values[3]);
        });

        // 商户信息导入
        Strategy.importFromFile(MerchantInfoFilePath, values -> {
            merchantList.put(values[0], new Merchant(values));
        });

        // 商户地址导入
        Strategy.importFromFile(MerchantAddressFilePath, values -> {
            if (merchantList.containsKey(values[0])) {
                merchantList.get(values[0]).AddressIn(new Address(values));
            }
        });
    }


    // 显示所有账户信息
    public void ShowAllAccount() {
        for (String key : userList.keySet()) {
            System.out.println(userList.get(key).toString());
        }
    }

    // 账户导出
    public void DataExport() {
        // 存储需要写入的内容
        List<String> AccountInFile = new ArrayList<>();
        List<String> AddressInFile = new ArrayList<>();
        List<String> ShoppingLogInFile = new ArrayList<>();
        List<String> ShoppingCartInFile = new ArrayList<>();
        List<String> GoodInfoInFile=new ArrayList<>();
        List<String> GoodAddressInFile=new ArrayList<>();
        List<String> AdminsterInFile=new ArrayList<>();
        List<String> GoodKeyWordInFile=new ArrayList<>();
        List<String> ImportantInfoToFile=new ArrayList<>();
        List<String> LogisticInfoToFile=new ArrayList<>();
        List<String> MerchantInfoToFile=new ArrayList<>();
        List<String> MerchantAddressToFile=new ArrayList<>();
        ImportantInfoToFile.add(ImportantInfoToFile());
        //填充管理员数据
        for(String Key:adminsters.keySet()){
            AdminsterInFile.add(adminsters.get(Key).ToFile());
        }
        // 填充用户相关数据
        for (String Key : userList.keySet()) {
            AccountInFile.add(userList.get(Key).toFile());
            List<String> ShoppingLogTemp = userList.get(Key).ShoppingLogInFile();
            List<String> ShoppingCartTemp = userList.get(Key).ShoppingCartInFile();
            List<String> AddressTemp = userList.get(Key).AddressToFile();
            if (!AddressTemp.isEmpty()) {
                AddressInFile.addAll(AddressTemp);
            }
            if (!ShoppingLogTemp.isEmpty()) {
                ShoppingLogInFile.addAll(ShoppingLogTemp);
            }
            if (!ShoppingCartTemp.isEmpty()) {
                ShoppingCartInFile.addAll(ShoppingCartTemp);
            }
        }
        //填充商品相关信息
        for(String Key:goodList.keySet()){
            GoodInfoInFile.add(goodList.get(Key).GoodInfoToFile());
            if(goodList.get(Key).AddressToFile()!=null)
            GoodAddressInFile.add(goodList.get(Key).AddressToFile());
            if(goodList.get(Key).GoodKeyWordToFile()!=null)
            GoodKeyWordInFile.add(goodList.get(Key).GoodKeyWordToFile());
        }
        //填充物流信息
        for(String Key:logisticsList.keySet()){
            List<String> logisticsTemp=logisticsList.get(Key).transportsToFile();
            if(!logisticsTemp.isEmpty())
            LogisticInfoToFile.addAll(logisticsTemp);
        }
        //填充商户信息
        for(String Key:merchantList.keySet()){
            List<String> MerchantAddressTemp=merchantList.get(Key).AddressToFile();
            if(!MerchantAddressTemp.isEmpty()){
                MerchantAddressToFile.addAll(MerchantAddressTemp);
            }
            MerchantInfoToFile.add(merchantList.get(Key).MerchantInfoToFile());
        }
        //检查是否导入成功
//        System.out.println("AccountInFile: " + AccountInFile.size());
//        System.out.println("AddressInFile: " + AddressInFile.size());
//        System.out.println("ShoppingLogInFile: " + ShoppingLogInFile.size());
//        System.out.println("ShoppingCartInFile: " + ShoppingCartInFile.size());
//        System.out.println("GoodInfoInFile: "+GoodInfoInFile.size());
//        System.out.println("GoodAddressInFile: "+GoodAddressInFile.size());
//        System.out.println("AdminsterInFile: "+AdminsterInFile.size());
//        System.out.println("GoodKeyWordInFile: "+GoodKeyWordInFile.size());
//        System.out.println("LogisticInfoToFile :"+LogisticInfoToFile.size());
//        System.out.println("MerchantInfoToFile: "+MerchantInfoToFile.size());
//        System.out.println("MerchantAddressToFile :"+MerchantAddressToFile.size());
        // 写入文件
        Strategy.writeToFile(AccountInFile, AccountFilePath);
        Strategy.writeToFile(AddressInFile, UserAddressFilePath);
        Strategy.writeToFile(ShoppingLogInFile, ShoppingLogFilePath);
        Strategy.writeToFile(ShoppingCartInFile, ShoppingCartFilePath);
        Strategy.writeToFile(GoodInfoInFile,GoodFilePath);
        Strategy.writeToFile(GoodAddressInFile,GoodAddressFilePath);
        Strategy.writeToFile(AdminsterInFile,AdminsterFilePath);
        Strategy.writeToFile(GoodKeyWordInFile,GoodKeyWordFilePath);
        Strategy.writeToFile(ImportantInfoToFile,ImportantInfoFilePath);
        Strategy.writeToFile(LogisticInfoToFile,LogisticsInfoFilePath);
        Strategy.writeToFile(MerchantInfoToFile,MerchantInfoFilePath);
        Strategy.writeToFile(MerchantAddressToFile,MerchantAddressFilePath);
    }
    
    public int Match(String account,String password){
            for(String Key:adminsters.keySet()){
                if(account.equals(adminsters.get(Key).GetAccount())&&password.equals(adminsters.get(Key).GetPassword())){
                    System.out.println("欢迎尊敬的管理员"+ColorText.PURPLE+account+ColorText.RESET+"大人回来！！！");
                    return 0;
                }
            }
        if(!userList.containsKey(account)&&!merchantList.containsKey(account)){
            System.out.println("您输入的账号错误，请重新输入...");
        }else{
            if(userList.get(account)!=null&&userList.get(account).getPassword().equals(password)){
                System.out.println("欢迎用户"+ColorText.PURPLE+userList.get(account).getName()+ColorText.RESET+"回来！！！");
                return 1;
            }else if(merchantList.get(account)!=null&&merchantList.get(account).getPassword().equals(password)){
                System.out.println("欢迎商户"+ColorText.PURPLE+merchantList.get(account).getName()+ColorText.RESET+"回来！！！");
                return 2;
            }
            System.out.println("您输入的密码与账号不匹配，请重新输入...");
        }
        return -1;
    }
    public void AccountInfoIn(Scanner scanner,AccountIn accountin){
        System.out.println("请输入你的基本信息：");
        System.out.println("请输入姓名：");
        String name=scanner.next();
        System.out.println("请输入您的年龄:");
        int age=scanner.nextInt();
        System.out.println("请输入您的性别（男性输入man,女性输入woman（暂不支持LGBT））:");
        String gender=scanner.next();
        System.out.println("请输入您的电话号码:");
        String telephone=scanner.next();
        System.out.println(ColorText.RED+"信息输入成功，请等待系统返回信息..."+ColorText.RESET);
        //系统确认信息
        if(onlineShoppingStore.ModifyInfo(name,age,gender,telephone)){
            accountin.accountin(name,age,gender,telephone);
        }
    }
    public boolean ModifyInfo(String name,int age,String gender,String telephone){
        if(!(gender.equals("man")||gender.equals("woman"))){
            System.out.println(ColorText.RED+"性别输入错误，请重新输入..."+ColorText.RESET);
            return false;
        } else if(!telephone.matches("\\d+")){
            System.out.println(ColorText.RED+"您输入的电话号码含非数字字符，请重新输入..."+ColorText.RESET);
            return false;
        }else if(telephone.length()!=11){
            System.out.println(ColorText.RED+"您输入的电话号码长度不符合规范，请重新输入..."+ColorText.RESET);
            return false;
        }else{
            return true;
             }
    }
    //指定物流公司派送
    public String OrderLogistics(PayedCustomedGood payedCustomedGood) {
        System.out.println("系统正为你联系物流公司派单...请稍后片刻");
        //策略：派单数最少的物流公司先指定
        try {
            //模拟沟通延迟
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("系统与物流公司合作异常");
            // 适当处理异常，不要直接抛出 RuntimeException，确保系统稳定性
            return null; // 可以根据实际需求决定返回值，或抛出特定异常
        }

        int min = Integer.MAX_VALUE;  // 使用 Integer.MAX_VALUE 初始化最小值
        String name = "";

        for (String Key : logisticsList.keySet()) {
            Logistics logisticsCompany = logisticsList.get(Key);

            // 确保 logisticsCompany 不为 null
            if (logisticsCompany != null && logisticsCompany.getTransports() != null) {
                int transportCount = logisticsCompany.getTransports().size();
                // 找到派单数最少的物流公司
                if (transportCount < min) {
                    min = transportCount;
                    name = logisticsCompany.getName();
                }
            }
        }

        if (name.isEmpty()) {
            System.out.println("没有找到合适的物流公司");
            return null;
        }

        // 将订单指定给找到的物流公司
        payedCustomedGood.setTransporter(name);
        logisticsList.get(name).addTransport(payedCustomedGood);
        return name;
    }

}