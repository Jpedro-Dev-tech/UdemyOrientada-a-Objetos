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
        LocalDateTime d1 = LocalDateTime.parse("2026-12-09T01:30:26");

        System.out.println(sdf.format(d));
        System.out.println();

        Calendar cal = Calendar.getInstance();
        LocalDateTime hora = LocalDateTime.parse("2026-12-09T01:30:26");
        cal.setTime(d);
        cal.set(Calendar.HOUR_OF_DAY, 4);
        d = cal.getTime();
        d1 = hora;

        System.out.println(sdf.format(d));
        System.out.println(d1);
    }
}
