//ALARM CLOCK PROGRAM
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner myScanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;

        while(alarmTime == null){
            try{
                System.out.println("Please enter an alarm time (HH:MM:SS)");
                String inputTime = myScanner.nextLine();

                alarmTime = LocalTime.parse(inputTime,formatter);
                System.out.println("Alarm is set for " + alarmTime);
            } catch (DateTimeParseException e) {
                System.out.println("An error has occurred due to invalid formatting" );
            }

        }
        AlarmClock alarmClock = new AlarmClock(alarmTime);
        Thread alarmThread = new Thread(alarmClock);

        alarmThread.start();

        myScanner.close();
    }
}
