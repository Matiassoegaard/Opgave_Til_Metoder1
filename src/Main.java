import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Opgave 3
//        isItEven(5);
//------------------------------------------------------------
        // Opgave 3.b

//        String bogstav = remakeCharacter();
//
//        System.out.println(bogstav);
//-----------------------------------------------------------
        // Opgave 4
//        System.out.print("Hvad er højden på trekanten? ");
//        double height = input.nextDouble();
//        System.out.print("Hvad er længden på trekanten? ");
//        double width = input.nextDouble();
//        System.out.println("Arealet på trekanten er: " + triangleCalculation());
//-----------------------------------------------------------------------------------------
        // Opgave 5
//        double height = input.nextDouble();
//        double width = input.nextDouble();
//        double area = rectangleCalculation(height, width);
//        System.out.println(area);
//--------------------------------------------------------------
        // Opgave 6
//       double circumference = rectanglecircumference(5,10);
//        System.out.println(circumference);
//-----------------------------------------------------------------------------------
        // Opgave 6.a
//        double brugerSquared = input.nextDouble();
//        double squared = kvadratroden(brugerSquared);
//        System.out.println(squared);
//---------------------------------------------------------------
        // Opgave 7
//        float calculation = distanceCalculation(4,3,7,9);
//        System.out.println(calculation);
//-------------------------------------------------------------------------
        // Opgave 8
//        System.out.println(whatIsBigger(6,9));
//-------------------------------------------------------------------------
        // Opgave 12
//        System.out.print("Indtasat det år du ville finde ud af om er skudår: ");
//        int year = input.nextInt();
//        isItLeapYear(year);
//-------------------------------------------------------------------------------
        // Opgave 13
        System.out.println("Hvillken måned er det? ");
        String month = input.nextLine().toLowerCase();
        System.out.println("Hvilket år er det? ");
        int year = input.nextInt();
        howManyDays(month, year);

    }

    //opgave 3
    public static void isItEven(int number) {
        if (number % 2 == 0) {
            System.out.println(number + " Is even");
        } else {
            System.out.println(number + " Is odd");
        }
    }

    // Opgave 3.b
    public static String remakeCharacter() {
        Scanner input = new Scanner(System.in);
        String character = input.next();

        String upperCaseCharacter = character.toUpperCase();
        return upperCaseCharacter;

    }

    //Opgave 4
    public static double triangleCalculation() {
        Scanner input = new Scanner(System.in);
        System.out.print("hvad er højden? ");
        double height = input.nextDouble();
        System.out.print("Hvad er længden? ");
        double width = input.nextDouble();
        double areaTriangle = (height * width) / 2;
        return areaTriangle;
    }

    //Opgave 5
    public static double rectangleCalculation(double height, double width) {
        double area = height * width;
        return area;
    }

    //Opgave 6
    public static double rectanglecircumference(double height, double width) {
        double circumference = (height * 2) + (width * 2);
        return circumference;
    }

    // Opgave 6.a
    public static double kvadratroden(double squared) {
        return Math.sqrt(squared);

    }

    // Opgave 7
    public static float distanceCalculation(float x1, float x2, float y1, float y2) {
        float distanceBetween = (float) Math.sqrt(((x2 - x1) * 2) + ((y2 - y1) * 2));
        return distanceBetween;
    }

    // Opgave 8
    public static boolean whatIsBigger(int number1, int number2) {
        if (number1 > number2) {
            System.out.println(number1 + " Is bigger than " + number2);
            return true;
        } else {
            System.out.println(number2 + " Is bigger than " + number1);
            return true;
        }
    }


    // Opgave 9
    //Kig på opgave 8

    // Opgave 10
    //Kig opgave 9

    // Opgave 11
    //Kig opgave 10

    //Opgave 12
    public static boolean isItLeapYear(int year) {
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println("It is a leap year");
            return true;
        } else {
            System.out.println("It is not a leap year");
            return false;
        }
    }

    // Opgave 13
    public static int howManyDays(String month, int year) {

        int amountOfDays = 0;

        switch (month) {
            case "januar", "marts", "maj", "juli", "august", "oktober", "december":
                amountOfDays = 31;
                System.out.println("Der er" + amountOfDays + "dage");
                break;
            case "febuar":
                if (isItLeapYear(year)) {
                    amountOfDays = 29;
                    System.out.println("Der er " + amountOfDays + " dage");
                    break;
                } else {
                    amountOfDays = 28;
                    System.out.println("Der er " + amountOfDays + " dage");
                    break;
                }
            case "april", "juni", "september", "november":
                amountOfDays = 30;
                System.out.println("Der er " + amountOfDays + " dage");
                break;
        }
        return amountOfDays;
    }
}







