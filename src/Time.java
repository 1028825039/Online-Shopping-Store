import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Time{
    public static String getTime(){
        LocalDate currentDate = LocalDate.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        return currentDate.format(formatter);
    }
}

