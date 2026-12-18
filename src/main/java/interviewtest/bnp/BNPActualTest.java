package interviewtest.bnp;

public class BNPActualTest {

    public static void main(String[] args) {
        stringTest();
    }

    public static void stringTest() {

        // 1. String
        String str = "Java";
        String str1 = new String("Java");

        System.out.print(str.equalsIgnoreCase(str1));
        System.out.print(" ");
        System.out.print(str == str1);
        System.out.print(" ");
        System.out.print( str.compareTo(str1));

        // 2. Exception Handling
        // If Super class method throws an exception, then subclass overridden method . . .
        // ANS ... can throw no exception.

        // 3. Polymorphism
        // Class Dog / Hound

        /** 4. Which is the right answer to the following ?
         *      A hash function h maps non-negative integer keys to integers in a fixed interval [0;:::;N-1].
         *      We call h(x) hash value of x. A hash table consists of:
         *          1. the hash function h
         *          2. an array (Called table) of size N.
         *      The idea is to store the key, value pair (k,e) at index h(k). Collisions will be handled using chaining or linear probing.
         *      Which of the following functions is least suitable for use as the hash function h(x), given that x is a non-negative integer ?
         *      gcd(x,y) represents the Greatest Common Divisor of two positive integers x and y.
         *      Pick ONE Option
         *          - h(k) = k % N ------------------- This selected.
         *          - h(k) = (k*k) % N
         *          - h(k) = (gcd(k+1, 2k+2) + k) % N
         *          - h(k) = gcd(k+1, k+2) % N
         */

        /**
         * 5. Which is the right answer to the following ?
         *  class Logger
         */

        /**
         * 6. Thread Safety
         *  Which of the following collection class ensures thread safety ?
         *      - LinkedList
         *      - Vector    ----------- This selected
         *      - ArrayList
         *      - All of Above
         */

        /**
         * 7. Collection
         *      class Test_Question7
         */

        /**
         * 8. Collection (Map)
         *  class MapEQ
         */

        /**
         * 9. Collection (HashSet)
         *  class Test_Q9
         */

        /**
         * 10. Collection (Size)
         *  class Test_Q10
         */

        /**
         * 11. Spring Core
         *  Spring class org.springframework.beans.factory.config.PropertyPlaceholderConfigurer is used to
         *
         *  Pick ONE:
         *      - Injecting values from property files in Spring Beans.
         *      - To inject One Spring Bean in Other.
         *      - To extract and inject a primitive property from one Spring Bean into Other.       --- this selected.
         */


        /**
         * 12. Spring Transaction
         *  Study the code below and answer which statement or statements are true.
         *
         *      public class HRModuleException extends Exception { }
         *
         *      public class EmployeeRepository implements Repository {
         *
         *          @Transactional(propagation = Propagation.REQUIRED)
         *          public void updateEmployee(Employee employee) throw new Exception {
         *              throw new HRModuleException();
         *          }
         *      }
         *
         *  Pick ONE:
         *      - Spring will rollback the transaction.     -- this selected.
         *      - Spring will not rollback the transaction.
         *      - Spring rolling back or not rolling back the transaction will depend on the transaction attribute of calling method.
         */

        /**
         * 13. Same bean defined in different context files.
         *      Lets say in our project, we have one ApplicationContext.xml that is imported into another ApplicationContext file called ApplicationContext2.xml.
         *
         *      Pick ONE:
         *          - It will throw a runtime exception --- this selected.
         *          - It will print: Context1
         *          - It will print: Context2
         *          - None of the above.
         */

        /**
         * 14. Collection configuration in spring.
         *
         *  What is true about collection configuration elements ?
         *
         *      Pick one:
         *      - This helps in wiring a list of values, allowing duplicates.           --- this selected.
         *      - This can be used to inject a collection of name-value pairs where the name and value are both Strings.
         *      - This helps in wiring a list of values but without any duplicates.
         *      - This can be used to inject a collection of name-value pairs where names and value can be of any type.
         *
         *
         */

        /**
         * 15. Hibernate
         *
         *  Consider the following code snippet and select the true statement:
         *
         *  Code snippet which opens hibernate session twice
         *  open session - commit - close
         *  again open session - commit - close.
         *
         *  Pick One:
         *      - It will throw NonUniqueObjectException
         *      - It will execute successfully      --- this selected.
         *      - It will throw IllegalStateException
         *      - None of these.
         */

        /**
         * 16. Hibernate to save or not to save.
         *
         * Config has below mapping
         *
         * Book - one-to-many Chapter
         *
         * Chapter - many-to-one book.
         *
         */


        /**
         * 17. Hibernate Got more than asked for.
         *
         * @ManyToOne (fetch = FetchType.EAGER)
         *
         */

        /**
         * 18. Hibernate
         *  What is the use of inverse="true" in bidirectional relationship
         *
         */


        /**
         * 24. River Records:
         *  A meteorologists maintains a record of water level readings taken on a nearby river.
         *  Initially, there was an average level that is considered to be level 0. Subsequently readings show the height
         *
         */
    }


}
