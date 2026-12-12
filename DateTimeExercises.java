import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Scanner;
import java.util.Set;

public class DateTimeExercises {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //1 Prints today's date
        LocalDate today = LocalDate.now();
        System.out.println("Today's date: " + today);
        //2 String into LocalDate
        LocalDate parsedDate = LocalDate.parse("2025-12-31");
        System.out.println("\nParsed date: " + parsedDate);
        //3 Calculates age
        LocalDate birthDate = LocalDate.parse("2000-06-15");
        int age = Period.between(birthDate, today).getYears();
        System.out.println("\nAge in years: " + age);
        //4 Input a date and add 100 days
        System.out.print("\nEnter a date (YYYY--MM-DD): ");
        LocalDate inputDate = LocalDate.parse(scanner.nextLine());
        LocalDate datePlus100 = inputDate.plusDays(100);
        System.out.println("\nDate after 100 days: " + datePlus100);
        //5 Current system time
        LocalTime currentTime = LocalTime.now();
        System.out.println("\nCurrent system time: " + currentTime);
        //6 Current time in Tokyo, New York, Yerevan
        ZonedDateTime tokyoTime = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
        ZonedDateTime newYorkTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
        ZonedDateTime yerevanTime = ZonedDateTime.now(ZoneId.of("Asia/Yerevan"));
        System.out.println("\nCurrent time in cities:");
        System.out.println("Tokyo: " + tokyoTime);
        System.out.println("New York " + newYorkTime);
        System.out.println("Yerevan: " + yerevanTime);
        //7 Yerevan time to London and LA
        LocalDateTime meetingLocal = LocalDateTime.parse("2025-07-26T14:00");
        ZonedDateTime meetingYerevan = meetingLocal.atZone(ZoneId.of("Asia/Yerevan"));
        ZonedDateTime meetingLondon = meetingYerevan.withZoneSameInstant(ZoneId.of("Europe/London"));
        ZonedDateTime meetingLA = meetingYerevan.withZoneSameInstant(ZoneId.of("America/Los_Angeles"));
        System.out.println("\nMeeting time: ");
        System.out.println("Yerevan: " + meetingYerevan);
        System.out.println("London: " + meetingLondon);
        System.out.println("Los Angeles: " + meetingLA);
        //8 Calculates time difference
        LocalTime startTime = LocalTime.of(8, 0);
        LocalTime endTime = LocalTime.of(15, 45);
        Duration difference = Duration.between(startTime, endTime);
        System.out.println("\nTime difference: " + difference.toHours() + " hours, " + difference.toMinutesPart() + " minutes");
        //9 Checks if user entered date is Saturday or Sunday
        System.out.println("\nEnter a date to check weekend (YYYY-MM-DD): ");
        LocalDate checkDate = LocalDate.parse(scanner.nextLine());
        DayOfWeek dayOfWeek = checkDate.getDayOfWeek();
        if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
            System.out.println(checkDate + " is a weekend (" + dayOfWeek + ").");
        } else {
            System.out.println(checkDate + " is not a weekend (" + dayOfWeek + ").");
        }
        //10 Prints all available time zone IDs
        System.out.println("\nAvailable time zone IDs: ");
        Set<String> zoneIds = ZoneId.getAvailableZoneIds();
        for (String zone : zoneIds) {
            System.out.println(zone);
        }
    }
}
