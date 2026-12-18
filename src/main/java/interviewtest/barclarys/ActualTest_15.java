package interviewtest.barclarys;

public class ActualTest_15 {
    public static void main(String[] args) {
        //A obj = new B(); // java: non-static variable this cannot be referenced from a static context
        //((MyInterface) obj).display();
    }
    interface MyInterface {
        void display();
    }

    class A implements MyInterface {
        public void display() {
            System.out.println("A's display method.");
        }
    }

    class B extends A {
        public void display() {
            System.out.println("B's display method.");
        }
    }
}
