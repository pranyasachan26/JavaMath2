public class JavaMath
{
    public static void main(String[] args)
    {
        String name = "Pranya";
        int age = 18;
        double salary = 7262007.26;

        int valA = 26;
        int valB = 80;
        int valC = 30;
        int valD = 43;

        double valADble = 26.30;
        double valBDble = 80.47;
        double valCDble = 30.69;
        double valDDble = 40.98;

        int sum = 0;
        int product = 0;
        int quotient = 0;
        int difference = 0;
        int modulus = 0;

        double sumDbl = 0.0;
        double productDbl = 0.0;
        double quotientDbl = 0.0;
        double differenceDbl = 0.0;
        double modulusDbl = 0.0;

        sum = valA + valB ;

        System.out.println("Sum of " + valA + " and " + valB + " is " + sum);

        product = valC * valD;
        System.out.println("Product of " + valC + " and " + valD + " is " + product);

        quotient = valD / valA;
        System.out.println("Quotient of " + valD + " and " + valA + " is " + quotient);

        modulus = valD % valA;
        System.out.println("modulus of " + valD + " and " + valA + " is " + modulus);

        difference = valD - valB;
        System.out.println("Difference of " + valD + " and " + valB + " is " + difference);



        double myShoeSize = 7;
        double myBirthMonth = 7;

        System.out.println("My shoe size is " + myShoeSize);
        System.out.println("My birth month is " + myBirthMonth);

    }

}