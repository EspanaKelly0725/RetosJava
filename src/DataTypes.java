public class DataTypes {
    public static void main(String[] args) {
        // Primitive data types

        int myInt = 23;
        System.out.println(myInt);

        double myDouble = 1.77;
        System.out.println(myDouble);

        float myFloat = 123.45f;
        System.out.println(myFloat);

        long aLong = 345678899;
        System.out.println(aLong);

        byte myByte = -128;
        System.out.println(myByte);

        short myShort = 32767;
        System.out.println(myShort);

        // The characters are enclosed in single quotation marks
        char myChar = 'a';
        System.out.println(myChar);

        boolean myBoolean = true;
        System.out.println(myBoolean);

        // It is not a primitive data type
        String myString = "Hello World!";
        System.out.println(myString);

        // Data type at compile time
        System.out.println(myString.getClass().getSimpleName());
    }
}
