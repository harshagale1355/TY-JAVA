import java.util.Date;
import java.text.SimpleDateFormat;

public class DateFormats {
    public static void main(String[] args) {

        // Current system date and time
        Date now = new Date();

        // 1) 31/08/2021
        SimpleDateFormat f1 = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Current date is : " + f1.format(now));

        // 2) 08-31-2021
        SimpleDateFormat f2 = new SimpleDateFormat("MM-dd-yyyy");
        System.out.println("Current date is : " + f2.format(now));

        // 3) Tuesday August 31 2021
        SimpleDateFormat f3 = new SimpleDateFormat("EEEE MMMM dd yyyy");
        System.out.println("Current date is : " + f3.format(now));

        // 4) Fri August 31 15:25:59 IST 2021
        SimpleDateFormat f4 = new SimpleDateFormat("EEE MMMM dd HH:mm:ss z yyyy");
        System.out.println("Current date and time is : " + f4.format(now));

        // 5) 31/08/21 15:25:59 PM +0530
        SimpleDateFormat f5 = new SimpleDateFormat("dd/MM/yy HH:mm:ss a Z");
        System.out.println("Current date and time is : " + f5.format(now));

        // 6) Current time only → 15:25:59
        SimpleDateFormat f6 = new SimpleDateFormat("HH:mm:ss");
        System.out.println("Current time is : " + f6.format(now));

        // 7) Current week of year → 35
        SimpleDateFormat f7 = new SimpleDateFormat("w");
        System.out.println("Current week of year is : " + f7.format(now));

        // 8) Current week of month → 5
        SimpleDateFormat f8 = new SimpleDateFormat("W");
        System.out.println("Current week of month : " + f8.format(now));

        // 9) Current day of year → 243
        SimpleDateFormat f9 = new SimpleDateFormat("D");
        System.out.println("Current day of the year is : " + f9.format(now));
    }
}
