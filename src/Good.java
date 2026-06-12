import java.util.ArrayList;
import java.util.List;

public class Good {
    private String goodName;
    private String merchantName;
    private String Price;
    private double OriginalgoodPrice;
    private int number;
    private String State;
    private String desription;
    private Address address;
    private int rank;
    private List<String> keywords;
    public Good(String[] GoodInfo) {
        this.goodName = GoodInfo[2];
        this.merchantName=GoodInfo[1];
        this.rank=Integer.parseInt(GoodInfo[0]);
        this.Price=GoodInfo[3];
        if(Price.indexOf("/")>0)
        this.OriginalgoodPrice =Double.parseDouble(Price.substring(0,Price.indexOf("/")));
        this.number = Integer.parseInt(GoodInfo[4]);
        this.State = GoodInfo[5];
        this.desription=GoodInfo[6];
        keywords=new ArrayList<>();
    }
    public Good(int rank,String merchantName,String goodName,String price,int number,String desription,Address address,List<String> keywords){
        this.rank=rank;
        this.merchantName=merchantName;
        this.goodName=goodName;
        this.Price=price;
        if (Price.contains("/")) {
            this.OriginalgoodPrice = Double.parseDouble(Price.substring(0, Price.indexOf("/")));
        } else {
            this.OriginalgoodPrice = Double.parseDouble(Price);
        }

        this.number=number;
        this.desription=desription;
        this.State="On Sale";
        this.address=address;
        this.keywords=keywords;
    }
    public String getMerchantName(){
        return merchantName;
    }
    // 商品信息展示
    @Override
    public String toString() {
        return String.format("|--商品序号 : "+ColorText.BLACK+"%-4d "+ColorText.RESET+"| 商品名 : "+ColorText.PURPLE+"%-16s"
                +ColorText.RESET +" | 原价 : "+ColorText.RED+"%-5.2f"+ColorText.RESET+" | 存货 : "+ColorText.CYAN+"%-5d"+ColorText.RESET+"--|",
                rank, goodName, OriginalgoodPrice, number);
    }

    // 获取商品详细信息
    public void getAllInfo() {
        System.out.println("----------------------------------");
        System.out.println("商品名 : " +ColorText.PURPLE+goodName+ColorText.RESET+ "\n原价 : " +ColorText.RED+
                OriginalgoodPrice +ColorText.RESET+"\n关键词 : "+ColorText.BLUE + GetKeyword().replaceAll(",", " ")
                + ColorText.RESET + "\n商品仓库所在地: " +ColorText.CYAN+address+ColorText.RESET
                + "\n描述 : " +ColorText.BLACK+desription+ColorText.RESET);
        System.out.println("----------------------------------");
    }

    // 设置商品地址
    public void AddressIn(Address address) {
        this.address = address;
    }

    // 设置商品关键词
    public void KeyWordIn(String[] keyword) {
        for (int i = 1; i < keyword.length; ++i) {
            keywords.add(keyword[i]);
        }
    }

    // 获取商品关键词（以逗号分隔）
    public String GetKeyword() {
        StringBuilder keyword = new StringBuilder();
        for (String kw : keywords) {
            keyword.append(",").append(kw);
        }
        return keyword.toString();
    }

    // 将商品关键词保存到文件格式
    public String GoodKeyWordToFile() {
        if (keywords != null) {
            StringBuilder keyword = new StringBuilder();
            keyword.append(goodName).append(GetKeyword());
            return keyword.toString();
        }
        return null;
    }

    // 商品信息保存到文件格式
    public String GoodInfoToFile() {
        return rank +","+merchantName+"," + goodName + "," + Price+ "," + number + "," + State + "," + desription;
    }

    // 商品地址保存到文件格式
    public String AddressToFile() {
        if (this.address != null)
            return goodName + "," + this.address.toFile();
        return null;
    }

    // 商品的基本信息（商品名）
    public String getGoodName() {
        return goodName;
    }

    // 商品的原始价格
    public double getOriginalgoodPrice() {
        return OriginalgoodPrice;
    }

    // 获取商品的所有关键词
    public List<String> GetKeyWord() {
        return keywords;
    }

    // 设置商品名称
    public void setGoodName(String goodName) {
        this.goodName = goodName;
    }

    // 设置商品价格，并更新原价
    public void setPrice(String Price) {
        this.Price = Price;
        this.OriginalgoodPrice =Double.parseDouble(Price.substring(0,Price.indexOf("/")));
    }

    // 获取商品的数量
    public int getNumber() {
        return number;
    }

    // 获取商品的序号
    public int getRank() {
        return rank;
    }

    //获取商品地址
    public Address getAddress(){
        return address;
    }

    // 重置商品原价
    public void setOriginalgoodPrice(double OriginalgoodPrice) {
        this.OriginalgoodPrice = OriginalgoodPrice;
    }

    // 设置商品的库存数量
    public void setNumber(int number) {
        this.number = number;
    }

    // 增加商品数量
    public void AddNumber(int number) {
        this.number += number;
    }

    // 减少商品数量
    public boolean SubNumber(int number) {
        if(this.number>=number){
            this.number -= number;
            if(this.number==0){
                setState("Sold Out");
            }
            return true;
        }else{
            return false;
        }
    }

    //重置商品描述
    public void setDesription(String desription){
        this.desription=desription;
    }

    //重置商品地址
    public void setAddress(Address address){
        this.address=address;
    }
    //审核通过商品
    public void setState(String State){this.State=State;}
    //获取状态
    public String getState(){return this.State;}
}