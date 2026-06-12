    public class PayedCustomedGood{
    private Transport transport;
    private String payedTime;
    private CustomeGood customeGood;
    private String  receiver;
    private String transporter;
    PayedCustomedGood(String receiver,CustomeGood customeGood,Address startAddress,Address endAddress,String level){
        this.customeGood=customeGood;
        this.receiver=receiver;
        this.customeGood.setState("物流运输中");
        payedTime=Time.getTime();
        transport=new Transport(startAddress,endAddress,
                Integer.toString(100001+(OnlineShoppingStore.getInstance().OrderNumber++)),payedTime,receiver,this.customeGood.getState());
        if(transport.match()){
            switch(level){
                case "普通用户":
                    System.out.println("由于您是普通用户，本次同城运送需配送费10元...");
                    transport.setLogisticsCost(10);
                    break;
                default:
                    System.out.println("本次同城配送免费...");
            }
        }else{
            switch (level){
                case "普通用户":
                    System.out.println("由于您是普通用户，本次跨省市运送需配送费20元...");
                    transport.setLogisticsCost(20);
                    break;
                case "普通会员":
                    System.out.println("由于您是普通会员，本次跨省市运送需配送费10元...");
                    transport.setLogisticsCost(10);
                    break;
                case "高级会员":
                    System.out.println("由于您是高级会员，本次跨省市运送免配送费...");
                    break;
            }
        }
        this.transporter=OnlineShoppingStore.getInstance().OrderLogistics(this);
        System.out.println(ColorText.RED+this.transporter+ColorText.RESET+"公司将全程负责本次货物的运输，请耐心等待货物上门...");
    }

    PayedCustomedGood(String receiver,String transporter,int cost,CustomeGood customeGood,String id,String payedTime,Address startAddress,Address endAddress){
        this.customeGood=customeGood;
        this.transporter=transporter;
        this.payedTime=payedTime;
        this.receiver=receiver;
        transport=new Transport(startAddress,endAddress,id,payedTime,receiver,this.customeGood.getState());
        transport.setLogisticsCost(cost);
    }
    @Override
    public String toString(){
        return "商品名 : "+this.customeGood.getGoodName()+"  商品数量 : "+this.customeGood.getNumber()
                +"  到货情况:"+this.transport.getState()+"  运输方 : "+this.transporter+"  商品情况 :"+this.customeGood.getState();
    }
    public double getSumPrice(){
        return customeGood.getSumPrice()+transport.getLogisticsCost();
    }
    public CustomeGood getCustomeGood(){
        return customeGood;
    }
    public String toFile(){
        return transporter+","+receiver+","+transport.getLogisticsCost()+","+customeGood.toFile()+","+transport.getId()+","+payedTime+","
                +transport.getStartAddress().toFile()+","+transport.getEndAddress().toFile();
    }
    public String getTransporter(){
        return transporter;
    }
    public Transport getTransport(){
        return transport;
    }
    public void setTransporter(String name){
        transporter=name;
    }
}
