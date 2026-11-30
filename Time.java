
/*
 * Name: Joshua
 * Class: CISC 191
 * Assignment: OOP-I - The Time Class
 * Description: This program creates a Time class
 * using three constructors. It uses getter methods
 * to display the hour, minute, and second.
 */

public class Time {

    // Data fields
    private int hour;
    private int minute;
    private int second;

    // No-argument constructor
    // Sets the time to the current time
    public Time() {
        setTime(System.currentTimeMillis());
    }

    // Constructor using elapsed milliseconds
    public Time(long elapsedTime) {
        setTime(elapsedTime);
    }

    // Constructor using hour, minute, and second
    public Time(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    // Getter for hour
    public int getHour() {
        return hour;
    }

    // Getter for minute
    public int getMinute() {
        return minute;
    }

    // Getter for second
    public int getSecond() {
        return second;
    }

    // Sets the time using elapsed milliseconds
    public void setTime(long elapsedTime) {
        long totalSeconds = elapsedTime / 1000;

        second = (int)(totalSeconds % 60);

        long totalMinutes = totalSeconds / 60;
        minute = (int)(totalMinutes % 60);

        long totalHours = totalMinutes / 60;
        hour = (int)(totalHours % 24);
    }

    // Main method to test the Time class
    public static void main(String[] args) {

        // Create a Time object using current time
        Time time1 = new Time();

        // Create a Time object using elapsed milliseconds
        Time time2 = new Time(555550000L);

        // Create a Time object using specific values
        Time time3 = new Time(5, 23, 55);

        // Display the first time
        System.out.println("Current Time: "
                + time1.getHour() + ":"
                + time1.getMinute() + ":"
                + time1.getSecond());

        // Display the second time
        System.out.println("Elapsed Time: "
                + time2.getHour() + ":"
                + time2.getMinute() + ":"
                + time2.getSecond());

        // Display the third time
        System.out.println("Specified Time: "
                + time3.getHour() + ":"
                + time3.getMinute() + ":"
                + time3.getSecond());
    }
}
