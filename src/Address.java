import java.io.Console;
import java.util.Scanner;

public class Address{
    private String province;
    private String city;
    private String ConcretePosition;
    public Address(String []Address) {
        this.province = Address[0];
        this.city = Address[1];
        this.ConcretePosition = Address[2];
    }
    @Override
    public String toString(){
        return ColorText.BLUE+province+ColorText.RESET+"省"+ColorText.RED+city+ColorText.RESET
                +"市（县，直辖区，自治州）" +ColorText.PURPLE+ConcretePosition+ColorText.RESET;
    }
    public String getProvince(){return province;}
    public String getCity(){return city;}
    public String toFile(){
        return province+","+city+","+ConcretePosition;
    }
}