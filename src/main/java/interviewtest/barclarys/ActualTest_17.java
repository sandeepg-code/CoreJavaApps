package interviewtest.barclarys;

/**
 * Observe the following Java code, and select the appropriate solution from the given options to get the below output.
 */
public class ActualTest_17 {
    public static void main(String[] args) {
        Teacher obj = new Student();
        obj.show();
    }
}

abstract class Teacher {
    protected int num = 50;

    //public void show(); //Replace public void show(); with  abstract void show();
    abstract void show();
}

class Student extends Teacher {
    private int var = 10;

    @Override
    void show() {
        System.out.print(num + " ");
        System.out.print(var + " ");
    }
}