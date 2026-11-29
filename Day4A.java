
Date: 18/11/2026.

#Topics Covered: --> Optional in java and types -->optional.of()
                                            -->optional.ofNullable()
                                            -->optional.empty()
                 --> Date and time .

#Give task: Understand the optional and date&time using code implementation.
  import java.util.Optional;

public class Day4A{
    public static void main(String[] args) {

        Optional<String> a = Optional.of("Kishore");
        Optional<String> b = Optional.ofNullable(null);
        Optional<String> c = Optional.empty();

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        System.out.println(a.isPresent());
        System.out.println(b.isPresent());

        System.out.println(a.get());

        System.out.println(b.orElse("Default Name"));
    }
} 

/*Expected Output: 

Optional[Kishore]
Optional.empty
Optional.empty
true
false
Kishore
Default Name
*/

//Time and Date api Code:


    import java.time.*;
    import java.time.format.DateTimeFormatter;
    
    public class Day4B{
        public static void main(String[] args) {
    
            LocalDate date = LocalDate.now();
            LocalTime time = LocalTime.now();
            LocalDateTime dateTime = LocalDateTime.now();
    
            System.out.println("Date: " + date);
            System.out.println("Time: " + time);
            System.out.println("Date and Time: " + dateTime);
    
            System.out.println("After 5 Days: " + date.plusDays(5));
            System.out.println("After 2 Months: " + date.plusMonths(2));
    
            LocalDate dob = LocalDate.of(2005, 5, 20);
            Period p = Period.between(dob, date);
            System.out.println("Age: " + p.getYears());
    
            LocalTime start = LocalTime.of(10, 0);
            LocalTime end = LocalTime.of(12, 30);
            Duration d = Duration.between(start, end);
            System.out.println("Duration: " + d.toHours() + " Hours");
    
            DateTimeFormatter f = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            System.out.println("Formatted Date: " + date.format(f));
        }
    }
/*Expected Output:
Date: 2026-11-19
Time: 23:13:16.910770
Date and Time: 2026-11-19T23:13:16.910796
After 5 Days: 2026-11-24
After 2 Months: 2027-01-19
Age: 21
Duration: 2 Hours
Formatted Date: 19-11-2026 */
