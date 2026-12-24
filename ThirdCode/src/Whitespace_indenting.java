public class Whitespace_indenting {
    public static void main(String[] args) {

        int myVariable = 50;  // statement

        /*whitespace*/                                   myVariable++;
        myVariable--; // 2 statements

        System.out.println("This is a test.");

        System.out.println("This is " +
                           "another"  +
                            "still more!"); // 1 statement

        int anotherVariable = 50; myVariable--; System.out.println("My variable: " + myVariable); // 3 statements on one line
        // you can reformat your code with Ctrl + Alt + L


    }
}
