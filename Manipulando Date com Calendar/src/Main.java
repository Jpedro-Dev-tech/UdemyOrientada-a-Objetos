import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.Date;

public class Main {
    public static void main(String[] args) throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        Instant sdfInstant = Instant.now();

        Date d = Date.from(Instant.parse("2026-12-09T01:30:26Z"));
        Date d1 = Date.from(Instant.parse("2026-12-09T01:30:26Z"));

        System.out.println(sdf.format(d));
        System.out.println(sdf.format(d1));

        Calendar cal = Calendar.getInstance();
        cal.setTime(d);
        cal.set(Calendar.HOUR_OF_DAY, 4);
        d = cal.getTime();
        d1 = cal.getTime();

        System.out.println(sdf.format(d));
        System.out.println(sdf.format(d1));
    }
}
