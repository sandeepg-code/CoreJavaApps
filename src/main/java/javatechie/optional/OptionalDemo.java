package javatechie.optional;

import javatechie.stream.mapnflatmap.Customer;
import javatechie.stream.mapnflatmap.EKartDatabase;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalDemo {

    public static void main(String[] args) throws Exception {
        //Customer customer = new Customer(101, "john", null, Arrays.asList("397937955","21654725"));
        Customer customer = new Customer(101, "john", "test@gmail.com", Arrays.asList("397937955","21654725"));

        // Three ways to create Optional Object.
        // 1. empty()
        // 2. of()
        // 3. ofNullable()

        Optional<Object> emptyOptional = Optional.empty();
        System.out.println(emptyOptional);

        //Optional<String> emailOptional = Optional.of(customer.getEmail());
        //System.out.println(emailOptional); // This will throw java.lang.NullPointerException

        Optional<String> emailOptional2 = Optional.ofNullable(customer.getEmail());
        System.out.println(emailOptional2);
        //System.out.println(emailOptional2.get()); // This will throw java.util.NoSuchElementException
        // to handle above NoSuchElementException.
        if (emailOptional2.isPresent())
            System.out.println(emailOptional2.get());
        // OrElse() is also an alternate way.
        //System.out.println(emailOptional2.orElse("default@gmail.com"));

        // OrElseThrow() to throw any custom Exception.
        //System.out.println(emailOptional2.orElseThrow(()->new IllegalArgumentException("email not present.")));
        System.out.println(emailOptional2.map(String::toUpperCase).orElseGet(()->"default email . . . "));

        getCustomerByEmailId("abc"); // Throws java.util.NoSuchElementException

        // Optional - Best Practice.
        // In POJO/Bean getter methods always return Optional<dataType> using Optional.ofNullable(). If mo value than return empty optional.

    }

    public static Customer getCustomerByEmailId (String email) throws Exception {
        List<Customer> cutomers = EKartDatabase.getAll();
        /*return cutomers.stream().filter(customer -> customer.getEmail().equals(email)).findAny().get();*/ // Throw error if no value present/found.
        return cutomers.stream().filter(customer -> customer.getEmail().equals(email)).findAny().orElseThrow(()-> new Exception("No customer present with this email id."));
    }
}
