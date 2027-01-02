public class Switch {
    public static void main(String[] args) {

        /* if statement

        int value = 1;
        if (value == 1){
            System.out.println("Value was 1!");
        }
        else if (value == 2){
            System.out.println("Value was 2!");
        }
        else{
            System.out.println("Value was not 1 or 2!");
        }
         */

        int switchValue = 4;


        /*switch statement

         switch (switchValue){
            case 1:
                System.out.println("Value was 1!");
                break;
            case 2:
                System.out.println("Vale was 2!");
                break;
            case 3: case 4: case 5:  // multiple cases
                System.out.println("Was a 3, a 4 or a 5!");
                System.out.println("Actually was a " + switchValue + "!");
                break;
            default:
                System.out.println("Was not 1, 2, 3, 4, or 5!");
                break;
         */


        // enhanced switch statement
        switch (switchValue) {
            case 1 -> System.out.println("Value was 1!");   // arrow token ->
            case 2 -> System.out.println("Vale was 2!");
            case 3, 4, 5 -> {
                System.out.println("Was a 3, a 4 or a 5!");
                System.out.println("Actually was a " + switchValue + "!");
            }
            default -> System.out.println("Was not 1, 2, 3, 4, or 5!");
            // easier to read, but both work!
        }

        String month = "February";
           System.out.println(month + " is in the " + getQuarter(month) + " quarter!");
    }

    public static String getQuarter(String month) {

        /*  normal switch statement

         switch(month){
            case "January":
            case "February":
            case "March":
                return "1st";

            case "April":
            case "May":
            case "June":
               return "2nd";

            case "July":
            case "August":
            case "September":
                return "3rd";

            case "October":
            case "November":
            case "December":
                return "4th";
        }
        return "bad";
        */

        // enhanced switch statement

        switch (month) {
            case "January", "February", "March" -> {
                return "1st";
            }
            case "April", "May", "June" -> {
                return "2nd";
            }
            case "July", "August", "September" -> {
                return "3rd";
            }
            case "October", "November", "December" -> {
                return "4th";
            }
        }
        return "bad";
        /*
        default -> {
            String badResponse = month + " is bad!";
            yield badResponse;

         */
    }
}
