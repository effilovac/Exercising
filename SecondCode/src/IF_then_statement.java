public class IF_then_statement {
    public static void main(String[] args) {
        System.out.println("Hello, Tim!");

        boolean isAlien = false;
        if(isAlien == false) {
            System.out.println("It is not an alien!"); // in if statement semicolon (;) goes in the end
            System.out.println("And I am scared of aliens!");
        }

        int topScore = 80;
        if (topScore <= 100){
            System.out.println("You've got a high score!");
        }

        int secondTopScore = 81;
        if((topScore > secondTopScore) && (topScore < 100)){
            System.out.println("Greater then second top score and less than 100.");
        }

       if((topScore > 90) || (secondTopScore <= 90)){
           System.out.println("Either or all conditons are true!");
       }

       int newValue = 50;
       if(newValue == 50) {  //you need to use == for if statement not =
           System.out.println("This is an error!");
       }

       boolean isCar = false;
       if(!isCar){ // we're using NOT operator (!), for true just type if(isCar)
           System.out.println("This is not supposed to happen!");
       }

       String makeOfCar = "Volkswagen";
       boolean isDomestic = makeOfCar == "Volkswagen" ? true : false;
       if(isDomestic) {
           System.out.println("This car is domestic to our country!");
       }

       String s = (isDomestic) ? "This car is domestic!" : "This car is not domestic!";
       System.out.println(s);
    }
}
