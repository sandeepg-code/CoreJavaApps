package interviewprep.topics.immutable;

import java.util.Date;

/**
 * Source: https://howtodoinjava.com/java/basics/how-to-make-a-java-class-immutable/
 */
public class ImmutableClass_TestMain_02 {

    public static void main(String args[]) {
        System.out.println("************************ Testing ImmutableClass_01 ************************");
        ImmutableClass_01 immutableClass_01 = ImmutableClass_01.createNewInstance(100, "test", new Date());
        System.out.println(immutableClass_01);
        tryModification(immutableClass_01.getImmutableField1(), immutableClass_01.getImmutableField2(), immutableClass_01.getMutableField());
        System.out.println(immutableClass_01);
    }

    private static void tryModification(Integer immutableField1, String immutableField2, Date mutableField) {
        immutableField1 = 10000;
        immutableField2 = "test_changed";
        mutableField.setDate(10);
    }

    /**
     * As it can be seen that even changing the instance variable using their references does not change their value, so the class is immutable.
     */
}
