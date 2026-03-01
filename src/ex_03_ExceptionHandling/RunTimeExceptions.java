package ex_03_ExceptionHandling;

public class RunTimeExceptions {
    //Unchecked Exception: The exceptions that are checked by JVM during run time.
    //Unchecked Exception Examples: ArrayIndexOutOfBoundsException, ArithmeticException etc.
    //If runtime exception occurs in the method & it is not handled then JVM terminates the program without execution of rest of the code.
    //In case of runtime exceptions, no need to declare it using throws as it is not going to be checked by compiler.

    static int[] oddNum = {1,3,5,7};
    static int[] evenNum= {2,4,6};

    public static void main(String[] args)  {
        System.out.print("Odd Numbers are = ");
        printArrayElements(oddNum);
        System.out.println(" ");
        System.out.print("Even Numbers are = ");
        printArrayElements(evenNum);

        divOfTwoNum(8,0);
        divOfTwoNum(40,5);//This will not be executed as above divOfTwoNum will give Arithmetic Exception which is not handled in the method.
    }

    private static void printArrayElements(int[] array)
    {
        for(int i = 0; i<=3; i++)
        {
            try {
                System.out.print(array[i]/0 + " ");
            }
            catch (ArrayIndexOutOfBoundsException e)
            {
                System.out.println("\n"+e.getMessage());
            }
            catch (ArithmeticException e) {
                System.out.println("Arithmetic Exception");
            }
        }
    }

    private static void divOfTwoNum(int dividend, int divisor)
    {
        int result = dividend/divisor;
        System.out.println("result = "+ result);
    }
}
