public class Challenge_II {
    public static void main(String[] args) {

        System.out.println(getDurationString(-3945)); // This is the first test case
        System.out.println(getDurationString(-65,45)); // This is the second test case
        System.out.println(getDurationString(65,145));
        System.out.println(getDurationString(65,45));
        System.out.println(getDurationString(3945));
    }

    public static String getDurationString(int seconds){

        if(seconds < 0 ){
            return "Invalid data for seconds(" + seconds +
                    " ), must be a positive integer value";
        }
        else {
            // Two step approach to get hours
            int minutes = seconds / 60;
            //int hours = minutes / 60; duplication
            //System.out.println("Hours = " + hours);

            /* One step approach to get hours
               int hours1 = seconds / 3600;
               System.out.println("Hours1 = " + hours1);
            */

            //int remainingMinutes  = minutes % 60; duplication
            //System.out.println("Minutes = " + minutes);
            //System.out.println("Remaining Minutes = " + remainingMinutes);

            // int remainingSeconds = seconds % 60; duplication
            //System.out.println("Remaining Seconds = " + remainingSeconds);

            // return hours + "h " + remainingMinutes + "m " + remainingSeconds + "s ";
            //return getDurationString(minutes, seconds); duplication
            return getDurationString(seconds / 60, seconds % 60);
        }
    }

    public static String getDurationString(int minutes, int seconds){

        if(minutes < 0 ){
            return "Invalid data for minutes(" + minutes +
                    "), must be a positive integer value";
        }
        if(seconds < 0 || seconds > 59){
            return "Invalid data for seconds(" + seconds +
                    "), must be between 0 and 59";
        }
        // int minutes = seconds / 60;
        int hours = minutes / 60;

        int remainingMinutes = minutes % 60;
        //int remainingSeconds = seconds % 60;

        return hours + "h " + minutes + "m " + seconds + "s  ";
    }
}
