package rnd.objectstates;

public class ObjectStateNormalTest {

    public static void main(String[] args) {

        ObjectStateNormalTest objTest = new ObjectStateNormalTest();
        objTest.callProcess();

    }

    private void callProcess() {
        System.out.println("---------- STARTED: Testing Object State ---------");
        processEmployeeObject(getEmployees());
        new DummyDelayProcess().doDelayProcess();
        processEmployeeObject(getEmployees());
        System.out.println("---------- COMPLETED: Testing Object State ---------");
    }

    private void processEmployeeObject(Employee employee) {
        System.out.println("In processEmployeeObject() . . . " + employee);

        Employee empObj1 = employee;
        System.out.println("Updating empObj1 . . . ");
        empObj1.setName("Kiran");
        System.out.println("employee: " + employee);
        System.out.println("empObj1: " + empObj1);

        System.out.println("Get Clone Copy of Employee");
        Employee empObj2 = getClonedCopy(employee);
        System.out.println("empObj2: " + empObj2);
        System.out.println("Updating the Clone Copy. . . ");
        empObj2.setName("Rahul Ingale");
        System.out.println("Employee: " + employee);
        System.out.println("empObj2: " + empObj2);

    }

    private Employee getEmployees() {
        Employee emp = new Employee(25, "Sheldon", 5000.0);
        return emp;
    }

    private Employee getClonedCopy(Employee employee) {
        Employee empObj = new Employee(employee.getAge(), employee.getName(), employee.getSalary());
        return empObj;
    }
}
