package ex_03_ExceptionHandling;

public class TryCatchFinally {
//Exception Handling: It's technique that allows us to handle runtime errors in a program so that the normal flow of the program can be maintained.
//Try block: The Java code that may generate an exception during the execution of program, must be placed within a try block.
    //- With each try block either catch or finally block is needed i.e if no catch block then finally block should be there.
//Catch block: In this we write exception handling code. For each try block there can be zero or more catch blocks.
//finally block: It is block used to execute important code such as closing the connection, etc. It is optional.
    //- It is always executed whether an exception is handled or not.
    //- The finally block will not be executed if program exits (either by calling System.exit() or by causing fatal error that causes process to abort).
    //- Only one finally block is there for each try block.

    public static void main(String[] args) {
        String[] arr = {"10", "20", "30", "abc", "40"};

        for (int i = 0; i <= arr.length; i++) {
            try {
                int dividend = Integer.parseInt(arr[i]);
                int result = dividend / i;
            } catch (NumberFormatException e) {
                System.out.println(i + " Invalid number format!");
            } catch (ArithmeticException e) {
                System.out.println(i+ " Cannot divide by zero!");
            } finally {
                System.out.println( i +" Whether exception is handled or not, finally block gets executed.");
            }
        }
    }
}
