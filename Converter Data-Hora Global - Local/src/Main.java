import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
/*
public class Main {
    public static void main(String[] args) {
        LocalDate d04 = LocalDate.parse("2026-12-09");
        LocalDate d05 = LocalDate.parse("2026-12-09T01:30:26");
        Instant d06 = Instant.parse("2026-12-09T01:30:26Z");

        LocalDate r1 = LocalDate.ofInstant(d06, ZoneId.systemDefault());
        LocalDate r2 = LocalDate.ofInstant(d06, ZoneId.of("Portugal"));
        LocalDateTime r3 = LocalDateTime.ofInstant(d06, ZoneId.systemDefault());
        LocalDateTime r4 = LocalDateTime.ofInstant(d06, ZoneId.of("Portugal"));

        System.out.println("r1 = " + r1.toString());
        System.out.println("r2 = " + r2.toString());
        System.out.println("r3 = " + r3.toString());
        System.out.println("r4 = " + r4.toString());
    }
}*/

public class Main {
    public static void main(String[] args) {
        LocalDate d07 = LocalDate.parse("2026-12-11");
        LocalDateTime d08 = LocalDateTime.parse("2026-12-11T01:30:26");
        Instant d09 = Instant.parse("2026-12-11T01:30:26Z");

        LocalDate r1 = LocalDate.ofInstant(d09, ZoneId.systemDefault());
        LocalDateTime r2 = LocalDateTime.ofInstant(d09, ZoneId.of("Portugal"));

        System.out.println("r1 = " + r1.toString());
        System.out.println("r2 = " + r2.toString());

    }
}