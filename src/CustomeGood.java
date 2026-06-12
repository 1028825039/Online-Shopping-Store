import java.util.Arrays;

public class CustomeGood {
    private int rank;
    private String goodName;
    private int number;
    private double originalgoodPrice;
    private double sumPrice;
    private String State;
    public Address address;
    public CustomeGood(String []Info){
        rank=Integer.parseInt(Info[1]);
        goodName=Info[2];
        number=Integer.parseInt(Info[3]);
        sumPrice=Double.parseDouble(Info[4]);
        State=Info[5];
        originalgoodPrice=sumPrice/number;
        address=new Address(Arrays.copyOfRange(Info,6,Info.length));
    }
    public CustomeGood(Good good, int purchase, boolean ifpayed){
        rank=good.getRank();
        goodName=good.getGoodName();
        number=purchase;
        originalgoodPrice=good.getOriginalgoodPrice();
        sumPrice=number*originalgoodPrice;
        if(ifpayed) State="商城已接到订单";
        else State="未支付";
    }
    // 获取商品的排名
    public int getRank() {
        return rank;
    }

    // 获取商品名称
    public String getGoodName() {
        return goodName;
    }

    // 获取商品数量
    public int getNumber() {
        return number;
    }

    // 设置商品数量
    public void setNumber(int number) {
        this.number = number;
        updateSumPrice();
    }

    //更新状态
    public void setState(String State){
        this.State=State;
    }

    // 获取商品的状态
    public String getState() {
        return State;
    }

    // 获取商品的总价格
    public double getSumPrice() {
        return sumPrice;
    }

    // 转换为文件格式的字符串
    public String toFile() {
        return rank + "," + goodName + "," + number + "," + sumPrice + "," + State;
    }

    //更新总价
    public void updateSumPrice(){
        sumPrice=number*originalgoodPrice;
    }

    // 重写toString方法，用于打印商品信息
    @Override
    public String toString() {
        return String.format("|--Rank : %-4d   GoodName : %-16s   number : %-4d     SumPrice : %-6.2f State : %-20s--|",
                rank, goodName, number,sumPrice,State);
    }

}
