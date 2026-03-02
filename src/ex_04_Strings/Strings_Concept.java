package ex_04_Strings;

public class Strings_Concept {
    //String: Sequence of characters.
    //Why Immutable: 1. Only strings are immutable in java as it is mostly used data type.
                   //2. Memory Optimization- When we try to declare a new String object, the JVM checks whether the value already exists in SCP or not.
                   //3. Security-Let's consider banking software example. The username & password cannot be modified by any intruder because Strings are immutable.
                              //-This can make application program more secure.

    public static void main(String[] args) {
        String emp1 = "Ashish"; //JVM stores "Ashish" value in special memory area called "String Constant Pool" inside HEAP.
        String emp2 = "Ashish"; //JVM does not create a new object. It reuses existing "Ashish" object from pool.

        System.out.println(emp1 == emp2); //true as both referring to same object.
        System.out.println(emp1.equals(emp2));//true as both strings are equal. Equals method is used to compare string.

        System.out.println("--------------");

        String emp3 = new String("Sanket");//JVM creates 2 objects when new keyowrd is used - one in Heap and one in SCP. emp3 will be pointing to one in Heap.
        String emp4 = "Sanket";//JVM resues "existing "Sanket" object from pool.

        System.out.println(emp3==emp4);//false as both pointing to different objects.
        System.out.println(emp3.equals(emp4));//true as both strings are equal.

        String emp5 = new String("Sanket");//JVM creates only one object in heap but not in SCP as duplication is allowed in heap but not in SCP.

        System.out.println("--------------");

        String emp6 = "Glen";
        emp6 = "Nishima";//This will not modify existing object "Glen". New object "Nishima" will be created in SCP. This is because Strings are immutable.
        System.out.println(emp6);
    }
}
