package ex_03_ExceptionHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class CompileTimeExceptions {
    //If we remove exceptions added with throws keyword then compiler gives error.
    //CheckedException: The exceptions that are checked by Java compiler at compilation time.
    //Checked Exceptions examples: InterruptedException, FileNotFoundException, etc.
    //Checked exceptions must be handled either using try & catch block or declared using throws clause in the method declaration, else it gives compile time error.
    //If the method does NOT handle checked exception using 'try & catch' block and instead declares it using throws, then the caller (main) MUST handle or declare it.

    public static void main(String[] args) throws InterruptedException {
        int result = sum(25,40);
        System.out.println("Sum = " + result);

        readFile();
    }


    public static int sum(int a, int b) throws InterruptedException {
        int sum = a + b;
        System.out.println("Waiting 5 sec for operation to complete");
        Thread.sleep(5000); //This throws InterruptedException
        return sum;
    }

    public static void readFile() {
        try {
            FileReader fr = new FileReader("test.txt");
            System.out.println(fr);
        } catch (FileNotFoundException e) {
            System.out.println("File not found!"); //Customized Message
            System.out.println(e.getMessage()); //Bult-in message;
        }
    }
}