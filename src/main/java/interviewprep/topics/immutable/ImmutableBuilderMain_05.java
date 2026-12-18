package interviewprep.topics.immutable;

import java.util.HashMap;

public class ImmutableBuilderMain_05 {
    public static void main(String[] args) {

        //Getting immutable class only with required parameters.
        ImmutableWithBuilder_04 immutableClass = new ImmutableWithBuilder_04.ImmutableClassBuilder(1,"Sandeep").build();
        HashMap<String, String> hm = new HashMap<String, String>();
        hm.put("Name", "Pankaj");
        hm.put("City", "San Jose");

        // Getting immutable class with optional parameters
        ImmutableWithBuilder_04 immutableClass1 = new ImmutableWithBuilder_04.ImmutableClassBuilder(1, "Sandeep")
                .setCompany("Apple")
                .setProperties(hm)
                .build();

        // Testing immutability
        HashMap<String, String> hm1 = immutableClass1.getProperties();

        // lets modify the Object passed as argument or get from the Object
        hm1.put("test", "test");
        hm.put("test", "test");

        // check that immutable class properties are not changed
        System.out.println(immutableClass1.getProperties());
    }
}
