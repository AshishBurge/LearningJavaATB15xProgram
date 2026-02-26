package ex_01_Java_Basics;

public class Lab001_Logical_AND_Operator {
    public static void main(String[] args) {
        int x = 5;
        if ((x < 0) && (x++ > 2)) {
            //Here, you will get different output with single & and double && operator.
            System.out.println("Condition true");
        }
        System.out.println("x = " + x);


    }
}
