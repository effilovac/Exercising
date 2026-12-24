public class Challenge {
    public static void main(String[] args) {

        double firstValue = 20.00d;
        double secondValue = 80.00d;
        double result = (firstValue + secondValue) * 100.00d;
        System.out.println("My result is: " + result);

        double remainderResult = result % 40.00d;
        System.out.println("My result wit an remainder: " + remainderResult);

        boolean isNotRemainder = (remainderResult == 0) ? true : false; // ternary operator DO NOT FORGET!!!


        if(!isNotRemainder) {
            System.out.println("Got some remainder!");
        }
    }
}
