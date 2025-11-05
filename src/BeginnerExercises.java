public class BeginnerExercises {
    public static void main(String[] args) {
        // 1. Declare a variable of type String and assign your name to it
        String myName = "Johana";
        System.out.println(myName);

        // 2. Create a variable of type int and assign your age to it
        int myAge = 23;
        System.out.println(myAge);

        // 3. Create a double variable with your height in meters
        double myHeight = 1.60;
        System.out.println(myHeight);

        // 4. Declare a boolean variable that indicates whether you like programming
        boolean likeProgramming = true;
        System.out.println(likeProgramming);

        // 5. Declare a constant with your email address
        final String EMAIL = "espanakelly30@gmail.com";
        System.out.println(EMAIL);

        // 6. Create a variable of type char and store your initial in it
        char myInitial = 'J';
        System.out.println(myInitial);

        // 7. Declare a variable of type String with your neighborhood, then change its value and print it again
        String myNeighborhood = "El Socorro";
        System.out.println(myNeighborhood);
        myNeighborhood = "San Javier";
        System.out.println(myNeighborhood);

        // 8. Create an int variable called a, another called b, and print the sum of both
        int a = 27;
        int b = 23;
        System.out.println("The total is: " + a + b);

        // 9. Print the type of the two variables created previously
        System.out.println(myNeighborhood.getClass().getSimpleName());
        System.out.println(EMAIL.getClass().getSimpleName());
    }
}
