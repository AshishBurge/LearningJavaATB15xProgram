package ex_03_ExceptionHandling;

public class Throw_And_Throws {
    //throw: This keyword is used when we want to throw an built-in or custom exception explicitly.
        //- Using throw keyword, we can throw checked or unchecked exceptions.
    //throws: This keyword is used to declare exceptions. It specifies that exception may occur in current method.
        //- It doesn't throw an exception. It is always used with method signature.
    public static void main(String[] args) throws InterruptedException {
        String[] arr = {"10", "20", "30", "abc", "50"};

        for (int i = 0; i <= arr.length; i++) {
            try {
                int dividend = Integer.parseInt(arr[i]);
                int result = dividend / i;
                System.out.println("Waiting for 3 sec...");
                Thread.sleep(3000);
                System.out.println("result = " + result);
            } catch (NumberFormatException e) {
                System.out.println(i + " Invalid number format!");
            } catch (ArithmeticException e) {
                System.out.println(i + " Cannot divide by zero!");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Custom Exception for array index out of bound");
                throw new ArrayIndexOutOfBoundsException("Invalid Index not allowed");
            } finally {
                System.out.println(i + " Whether exception is handled or not, finally block gets executed.");
            }
        }
    }
}
