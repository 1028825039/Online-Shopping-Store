public class Transport {
    private String id;//订单编号
    private String logisticsId;//物流单号
    private Address StartAddress;
    private Address EndAddress;
    private String State;
    private String receiver;
    private int logisticsCost;
    Transport(Address startAddress, Address endAddress, String id, String time,String receiver,String State){
        this.StartAddress=startAddress;
        this.EndAddress=endAddress;
        this.receiver=receiver;
        this.id=id;
        this.logisticsId=time+"-"+this.id;
        this.logisticsCost=0;
        if(State.equals("已收货")){
            this.State="已收货";
        }else{
            updateState();
        }
    }
    Transport(String[] Info,Address startAddress,Address endAddress,int cost,String State){
        this.receiver=Info[1];
        this.id=Info[2];
        this.logisticsId=Info[3];
        this.StartAddress=startAddress;
        this.EndAddress=endAddress;
        this.logisticsCost=cost;
        this.State=State;
    }
    public String getId(){
        return id;
    }
    public String getLogisticsId(){
        return logisticsId;
    }
    public Address getStartAddress(){
        return StartAddress;
    }
    public Address getEndAddress(){
        return EndAddress;
    }
    public String getReceiver(){
        return receiver;
    }
    public boolean match(){
        if(StartAddress.getProvince().equals(EndAddress.getProvince())
                &&StartAddress.getCity().equals(EndAddress.getCity())){
            return true;
        }else{
            return false;
        }
    }
    public boolean updateState(){
        System.out.println(Time.getTime()+" "+logisticsId.substring(0,10));
        if(Time.getTime().compareTo(logisticsId.substring(0,10))>0){
            State="已送达";
            return true;
        }else{
            State="派送中";
            return false;
        }
    }
    public void setState(){
        State="已收货";
    }
    public String getState(){return State;}
    public String toFile(){
        return receiver+","+id+","+logisticsId+","+StartAddress.toFile()+","+EndAddress.toFile()+","+logisticsCost+","+State;
    }
    public void setLogisticsCost(int cost){
        this.logisticsCost=cost;
    }
    public int getLogisticsCost(){
        return logisticsCost;
    }
}
