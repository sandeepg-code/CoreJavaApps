package interviewprep.topics.stringclass;

/**
 * From Java Docs:
 * Returns a canonical representation for the string object.
 * A pool of strings, initially empty, is maintained privately by the class String.
 *
 * When the intern method is invoked, if the pool already contains a string equals to this String object as determined by the equals(Object) method, then the string from the pool is returned.
 * Otherwise, this String object is added to the pool and a reference to this String object is returned.
 *
 * It follows that for any two strings s and t, s.intern() == t.intern() is true if and only if s.equals(t) is true.
 * All literal strings and string-valued constant expressions are interned.
 */
public class S03_StringIntern {
    public static void main(String[] args) {
        System.out.println("************************ String.intern() ************************");

        String str1 = new String("abc");
        String str2 = new String("abc");
        System.out.println("str1 == str2 " + (str1 == str2));
        System.out.println("------------------------");

        String str5 = new String("abc").intern();
        String str6 = new String("abc").intern();
        System.out.println("str5 == str6 " + (str5 == str6));
        System.out.println("------------------------");

        String str3 = new String("xyz").intern();
        String str4 = new String("xyz").intern();
        System.out.println("str3 == str4: " + (str3 == str4));
        System.out.println("------------------------");

        String s1 = new String("hello");
        String s2 = "hello";
        String s3 = s1.intern();    // returns string from pool, now it will be same as s2.
        System.out.println("s1 == s2: " + (s1 == s2));
        System.out.println("s2 == s3: " + (s2 == s3));
        System.out.println("------------------------");

        String a1 = "Java-String";
        String a2 = a1.intern();
        String a3 = new String("Java-String");
        String a4 = a3.intern();
        System.out.println("a1 == a2: " + (a1 == a2)); // True
        System.out.println("a1 == a3: " + (a1 == a3)); // False
        System.out.println("a1 == a4: " + (a1 == a4)); // True
        System.out.println("a2 == a3: " + (a2 == a3)); // False
        System.out.println("a2 == a4: " + (a2 == a4)); // True
        System.out.println("a3 == a4: " + (a3 == a4)); // False
        System.out.println("------------------------");

        // 1. A string literal always invokes the intern() method, whether one mention the intern() method along with the string literal or not.
        String b = "x".intern();
        String c = "x"; // compiler treats it as String c = "x".intern();
        System.out.println("b == c: " + (b == c));
        System.out.println("------------------------");

        // 2. Whenever we create a String object using the new keyword, two objects are created.
        // Here, one object is created in the heap memory outside the String Constant Pool because of the usage of the new keyword. As we
        // have got the string literal too ("Some new World"); therefore, one object is created inside the String Constant Pool, provided
        // the literal "Some new World" is already not present in the String Constant Pool.
        String z = new String("Some new World");
        System.out.println("------------------------");
    }
}
