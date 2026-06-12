import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Customer {
    protected List<Address> address;
    protected List<CustomeGood> shoppingCart;
    protected List<PayedCustomedGood> payedgoodList;
    protected String account;
    protected String password;
    protected String level;
    protected double SumPay;
    public Customer() {
        address = new ArrayList<>();
        shoppingCart = new ArrayList<>();
        payedgoodList = new ArrayList<>();
        SumPay=0;
    }
    //更新总金额
    public double updateSumPay(){
       SumPay=payedgoodList.stream().mapToDouble(PayedCustomedGood::getSumPrice).sum();
       return SumPay;
    }
    // 添加地址
    public void AddressIn(Address address) {
        this.address.add(address);
    }

    // 添加已支付商品
    public void ShoppingLogIn(PayedCustomedGood payedCustomedGood) {
        payedgoodList.add(payedCustomedGood);
    }

    // 添加商品到购物车
    public void ShoppingCartIn(CustomeGood customeGood) {
        shoppingCart.add(customeGood);
    }

    // 列出所有地址
    public void listAllAddresses() {
        if (address.isEmpty()) {
            System.out.println("您还没有添加地址...");
            return;
        }
        for (int i = 0; i < address.size(); ++i) {
            System.out.println("地址 " + (i + 1) + " : " + address.get(i));
        }
    }
    //添加新地址
    public Address addNewAddress(Scanner scanner){
        boolean flag=false;
        while(true){
            Address NewAddress=new Address(scanner);
            System.out.println("以下是你新添加的地址，请确认是否无误:");
            System.out.println(NewAddress);
            System.out.println("0.退出        1.确认无误       else.重新输入");
            int op=scanner.nextInt();
            switch (op){
                case 1:
                    address.add(NewAddress);
                    return NewAddress;
                case 0:
                    flag=true;
                    break;
                default: break;
            }
            if(flag==true) break;
        }
        return null;
    }
    // 列出已支付商品
    public void listAllPaidGoods() {
        if (payedgoodList.isEmpty()) {
            System.out.println("您的购买记录为空...");
            return;
        }
        payedgoodList.forEach(good -> System.out.println(good.toString()));
    }

    // 会员升级
    public void promote() {
        double sum =updateSumPay();
        if (sum >= 1000 && this.level.equals("普通用户")) {
            this.level = "普通会员";
            System.out.println("恭喜！您已升级为普通会员...");
        } else if (sum >= 10000 && this.level.equals("普通会员")) {
            this.level = "高级会员";
            System.out.println("恭喜！您已升级为高级会员...");
        }
    }

    // 选择地址
    public Address chooseAddress(Scanner scanner) {
        System.out.println("请选择送货地址:");
        System.out.println("1.添加新地址    2.使用已添加地址   else.退出（结束购买）");
        int op=scanner.nextInt();
        switch (op){
            case 1:
                Address NewAddress=addNewAddress(scanner);
                if(NewAddress!=null){
                    return NewAddress;
                }else{
                    break;
                }
            case 2:
                System.out.println("以下是您的保存地址：");
                listAllAddresses();
                System.out.print("请输入地址编号：");
                int index = scanner.nextInt() - 1;
                return address.get(index);
            default: break;
        }
        return null;
    }

    // 商品选择与操作
    protected void chooseProductAndAddToCart(Scanner scanner, boolean isPurchase) {
        System.out.println("请选择添加商品的方式：");
        System.out.println("1. 按商品序号添加    2. 按商品名称添加");
        int option = scanner.nextInt();
        switch (option) {
            case 1:
                addProductByRank(scanner, isPurchase);
                break;
            case 2:
                addProductByName(scanner, isPurchase);
                break;
            default:
                System.out.println("无效选项！");
                break;
        }
    }

    // 通过商品序号添加商品
    protected void addProductByRank(Scanner scanner, boolean isPurchase) {
        System.out.print("请输入商品序号：");
        int rank = scanner.nextInt();
        Good product = findProductByRank(rank);
        if (product != null) {
            addProductToCartOrPaidList(scanner, product, isPurchase);
        } else {
            System.out.println("未找到该商品...");
        }
    }

    // 通过商品名添加商品
    protected void addProductByName(Scanner scanner, boolean isPurchase) {
        System.out.print("请输入商品名称：");
        String productName = scanner.next();
        Good product = OnlineShoppingStore.getInstance().goodList.get(productName);
        if (product != null) {
            addProductToCartOrPaidList(scanner, product, isPurchase);
        } else {
            System.out.println("未找到该商品...");
        }
    }

    // 通过序号查找商品
    protected Good findProductByRank(int rank) {
        return OnlineShoppingStore.getInstance().goodList.values().stream()
                .filter(good -> good.getRank() == rank)
                .findFirst()
                .orElse(null);
    }

    // 添加商品到购物车或购买操作
    protected void addProductToCartOrPaidList(Scanner scanner, Good product, boolean isPurchase) {
    System.out.println("商品信息: ");
        product.getAllInfo();
        System.out.print("请输入添加的数量（输入非正数取消）：");
        int quantity = scanner.nextInt();
        if (quantity > 0) {
            CustomeGood customGood = new CustomeGood(product, quantity, isPurchase);
            if (isPurchase) {
                System.out.println("请选择送货地址:");
                Address temp=chooseAddress(scanner);
                if(temp!=null){
                    if(product.getState().equals("On Sale")&&product.SubNumber(quantity)){
                        payedgoodList.add(new PayedCustomedGood(account,customGood,product.getAddress(),temp,this.level));
                        System.out.println("商品添加成功...");
                        promote();
                    }else{
                        System.out.println("商品可能已下架或库存低于您购买的数量，购买失败...");
                    }
                }else{
                    System.out.println("购买失败...");
                }
            } else {
                shoppingCart.add(customGood);
            }
        } else {
            System.out.println("无效的数量，未添加商品...");
        }
    }


    // 购物记录查询
    protected void VisitShoppingLog(Scanner scanner) {
        boolean flag=false;
        while(true){
            System.out.println("请输入你想要查找购物记录的方式 :");
            System.out.println("1.商品序号查找    2.商品名查找       3.购买数量查找");
            System.out.println("4.派送方式查找    5.到货状态查找       else.退出");

            int op = scanner.nextInt();
            switch (op) {
                case 1:
                    searchByRank(scanner);
                    break;
                case 2:
                    searchByName(scanner);
                    break;
                case 3:
                    searchByQuantity(scanner);
                    break;
                case 4:
                    searchByLogistics(scanner);
                    break;
                case 5:
                    searchByDeliveryStatus(scanner);
                    break;
                default:
                    flag=true;
                    System.out.println("退出购物记录查询...");
            }
            if(flag==true){
                break;
            }
        }
    }
    // 按派送公司查找
    private void searchByLogistics(Scanner scanner) {
        System.out.println("请输入想要查找的物流承担者:");
        String name = scanner.next();
        Strategy.findGoodByCondition(this,good -> good.getTransporter().equals(name), "你的购买记录中没有该商品哦...");
    }

    // 按商品序号查找
    private void searchByRank(Scanner scanner) {
        System.out.print("请输入你想要查找的商品序号: ");
        int rank = scanner.nextInt();
        Strategy.findGoodByCondition(this,good -> good.getCustomeGood().getRank() == rank, "你的购买记录中没有该商品哦...");
    }

    // 按商品名查找
    private void searchByName(Scanner scanner) {
        System.out.print("请输入你想要查找的商品名: ");
        scanner.nextLine();  // 清除换行符
        String goodName = scanner.nextLine();
        Strategy.findGoodByCondition(this,good -> good.getCustomeGood().getGoodName().equals(goodName), "你的购买记录中没有该商品哦...");
    }

    // 按购买数量查找
    private void searchByQuantity(Scanner scanner) {
        System.out.print("请输入你想要查找的商品数量（模糊查找）: ");
        int quantity = scanner.nextInt();
        List<PayedCustomedGood> results = payedgoodList.stream()
                .filter(good -> good.getCustomeGood().getNumber() == quantity)
                .collect(Collectors.toList());
        if (results.isEmpty()) {
            System.out.println("你的购买记录中没有该数量商品哦...");
        } else {
            results.forEach(good -> System.out.println(good.getCustomeGood()));
        }
    }

    // 按派送状态查找
    private void searchByDeliveryStatus(Scanner scanner) {
        System.out.println("请选择查找到货情况:");
        System.out.println("1.派送中    2.已送达    3.已收货");
        int op = scanner.nextInt();
        String state;
        switch (op) {
            case 1:
                state = "派送中";
                break;
            case 2:
                state = "已送达";
                break;
            case 3:
                state = "已收货";
                break;
            default:
                System.out.println("无效选择...");
                return;
        }
        Strategy.findGoodByCondition(this,good -> good.getTransport().getState().equals(state), "你的购买记录中没有该商品哦...");
    }
    // 购物车操作
    public void manageShoppingCart(Scanner scanner) {
        System.out.println("您的购物车：");
        if(shoppingCart.isEmpty()){
            System.out.println("您的购物车空空如也...");
            return;
        }
        shoppingCart.forEach(good -> System.out.println(good.toString()));

        System.out.println("请输入您想进行的操作：");
        System.out.println("1. 移除指定商品");
        System.out.println("2. 清空购物车");
        System.out.println("3. 购买所有商品");
        System.out.println("4. 修改商品数量");
        System.out.println("其他. 退出");

        int option = scanner.nextInt();
        switch (option) {
            case 1:
                removeItemFromCart(scanner);
                break;
            case 2:
                clearCart();
                break;
            case 3:
                purchaseAllItems(scanner);
                break;
            case 4:
                modifyItemQuantity(scanner);
                break;
            default:
                System.out.println("退出...");
        }
    }

    // 从购物车中移除商品
    protected void removeItemFromCart(Scanner scanner) {
        System.out.print("请输入想要移除的商品序号：");
        int rank = scanner.nextInt();
        boolean removed = shoppingCart.removeIf(item -> item.getRank() == rank);
        if (removed) {
            System.out.println("商品已从购物车移除...");
        } else {
            System.out.println("未找到该商品...");
        }
    }

    // 清空购物车
    protected void clearCart() {
        shoppingCart.clear();
        System.out.println("您的购物车已清空...");
    }

    // 购买购物车所有商品
    protected void purchaseAllItems(Scanner scanner) {
        if (shoppingCart.isEmpty()) {
            System.out.println("您的购物车为空...");
        } else {
            System.out.println("请确定是否购买购物车中所有商品 :");
            System.out.println("1.是                 else.否");
            int op=scanner.nextInt();
            switch (op){
                case 1:
                    Address NewAddress=chooseAddress(scanner);
                    if(NewAddress!=null){
                        shoppingCart.forEach(customeGood -> {
                            PayedCustomedGood payedCustomedGood=new PayedCustomedGood(account,customeGood,
                                    OnlineShoppingStore.onlineShoppingStore.goodList.get(
                                            customeGood.getGoodName()).getAddress(),NewAddress,this.level);
                            OnlineShoppingStore.onlineShoppingStore.OrderNumber++;
                            payedgoodList.add(payedCustomedGood);
                        });
                        shoppingCart.clear();
                        System.out.println("所有商品已购买...");
                    }else{
                        System.out.println("购买失败");
                    }
                    break;
                default:
                    break;
            }
        }
    }

    // 修改商品数量
    protected void modifyItemQuantity(Scanner scanner) {
        System.out.print("请输入想要修改数量的商品序号：");
        int rank = scanner.nextInt();
        for (CustomeGood item : shoppingCart) {
            if (item.getRank() == rank) {
                System.out.print("请输入新的数量：");
                int quantity = scanner.nextInt();
                if (quantity > 0) {
                    item.setNumber(quantity);
                    System.out.println("数量更新成功...");
                } else {
                    shoppingCart.remove(item);
                    System.out.println("商品因数量无效已从购物车移除...");
                }
                return;
            }
        }
        System.out.println("未找到该商品...");
    }
    // 浏览商品的方式
    public void browseGoods(Scanner scanner) {
        boolean ifexit=false;
        while(true){
System.out.println(ColorText.YELLOW+"|-----------------------菜单------------------------|");
                 System.out.println(" 1. 价格范围搜索                     2. 按商品名称搜索   ");
                 System.out.println(" 3. 按关键字搜索                     4.商户名称搜索     ");
                 System.out.println("|---------------------------------------------------|"+ColorText.RESET);

            int option = scanner.nextInt();
            switch (option) {
                case 0:
                    ifexit=true;
                    break;
                case 1:
                    priceRangeSearch(scanner);
                    break;
                case 2:
                    nameSearch(scanner);
                    break;
                case 3:
                    keywordSearch(scanner);
                    break;
                case 4:
                    MerchantNameSearch(scanner);
                    break;
                default:
                    System.out.println(ColorText.RED+"无效选择..."+ColorText.RESET);
            }
            if(ifexit==true) break;
        }
    }
    //商户名称浏览
    protected  void MerchantNameSearch(Scanner scanner){
        scanner.nextLine();
        System.out.println("请输入商户名:");
        String merchantName=scanner.nextLine();
        Strategy.searchGoods(scanner,good -> good.getMerchantName().equals(merchantName));
    }
    //价格范围浏览
    protected void priceRangeSearch(Scanner scanner) {
        System.out.print("请输入价格下限: ");
        int minPrice = scanner.nextInt();
        System.out.print("请输入价格上限: ");
        int maxPrice = scanner.nextInt();

        Strategy.searchGoods(scanner, good -> good.getOriginalgoodPrice() >= minPrice
                && good.getOriginalgoodPrice() <= maxPrice);
    }
    //商品名浏览
    protected void nameSearch(Scanner scanner) {
        System.out.print("请输入商品名 : ");
        String keyword = scanner.nextLine().trim();
        Strategy.searchGoods(scanner, good -> good.getGoodName().contains(keyword));
    }
    //商品关键字浏览
    protected void keywordSearch(Scanner scanner) {
        System.out.print("请输入商品关键字 : ");
        String keyword = scanner.next();
        Strategy.searchGoods(scanner, good -> good.GetKeyword().contains(keyword));
    }
    //通知取货
    public void getReceiveInfo(Scanner scanner){
        int cnt=0;
        for(int i=0;i<payedgoodList.size();++i){
            if(payedgoodList.get(i).getCustomeGood().getState().equals("已送达")){
                System.out.println("新到货的商品"+(++cnt)+" :");
                System.out.println( payedgoodList.get(i).getCustomeGood());
                System.out.println("请确认是否收到该商品");
                System.out.println("1.确认收到货物    else.未收货");
                int op=scanner.nextInt();
                switch (op){
                    case 1:
                        //通知物流已收货
                        payedgoodList.get(i).getCustomeGood().setState("已收货");
                        payedgoodList.get(i).getTransport().setState();
                        notifyLogistics(payedgoodList.get(i).getTransporter(),
                                payedgoodList.get(i).getTransport().getLogisticsId());
                    default: break;
                }
            }
        }
    }
    public void notifyLogistics(String transporter,String logisticsId){
for(int i=0;i<OnlineShoppingStore.onlineShoppingStore.logisticsList.get(transporter).getTransports().size();++i){
    if(OnlineShoppingStore.onlineShoppingStore.logisticsList
            .get(transporter).getTransports().get(i).getLogisticsId().equals(logisticsId)){
        OnlineShoppingStore.onlineShoppingStore.logisticsList
                .get(transporter).getTransports().get(i).setState();
    }
}
    }
}
