public class Challenge_II {
    public static void main(String[] args) {

        System.out.println(getDurationString(3945)); // This is the first test case
        System.out.println(getDurationString(65,45)); // This is the second test case
    }

    public static String getDurationString(int seconds){

        // Two step approach to get hours
        int minutes = seconds / 60;
        //int hours = minutes / 60; duplication
        //System.out.println("Hours = " + hours);

        /* One step approach to get hours
        int hours1 = seconds / 3600;
        System.out.println("Hours1 = " + hours1);
        */

        //int remainingMinutes = minutes % 60; duplication
        //System.out.println("Minutes = " + minutes);
        //System.out.println("Remaining Minutes = " + remainingMinutes);

        // int remainingSeconds = seconds % 60; duplication
        //System.out.println("Remaining Seconds = " + remainingSeconds);

        // return hours + "h " + remainingMinutes + "m " + remainingSeconds + "s ";
        //return getDurationString(minutes, seconds); duplication
        return getDurationString(minutes, seconds);
    }

    public static String getDurationString(int minutes, int seconds){


        // int minutes = seconds / 60;
        int hours = minutes / 60;

        int remainingMinutes = minutes % 60;
        int remainingSeconds = seconds % 60;

        return "";
    }
}
