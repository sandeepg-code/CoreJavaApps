package interviewprep.topics.immutable;

import java.util.HashMap;

/**
 * Source: https://www.journaldev.com/1432/java-immutable-class-builder
 *
 * Java Immutable class important points
 *  - The immutable class should have only getter methods.
 *  - The immutable class will have a private constructor with Builder object as parameter that will be used to create the immutable class.
 *  - If the immutable class attributes are not immutable, for example HashMap, we should perform deep copy or cloning to avoid modification of its attributes.
 *  - Using Builder Pattern is easy when number of optional attributes are more in the immutable class.
 */
public class ImmutableWithBuilder_04 {

    // required fields
    private int id;
    private String name;

    // optional fields
    private HashMap<String, String> properties;
    private String company;

    public int getId() { return id; }
    public String getName() { return name; }

    public HashMap<String, String> getProperties() {
        // return cloned object to avoid changing it by the client application.
        return (HashMap<String, String>) properties.clone();
    }

    public String getCompany() { return company; }

    private ImmutableWithBuilder_04(ImmutableClassBuilder builder) {
            this.id = builder.id;
            this.name = builder.name;
            this.properties = builder.properties;
            this.company = builder.company;
    }

    // Builder Class
    public static class ImmutableClassBuilder {
        // required fields
        private int id;
        private String name;

        // optional fields
        private HashMap<String, String> properties;
        private String company;

        public ImmutableClassBuilder(int i, String nm) {
            this.id = i;
            this.name = nm;
        }

        public ImmutableClassBuilder setProperties(HashMap<String, String> hm) {
            this.properties = (HashMap<String, String>) hm.clone();
            return this;
        }

        public ImmutableClassBuilder setCompany(String comp) {
            this.company = comp;
            return this;
        }

        public ImmutableWithBuilder_04 build() {
            return new ImmutableWithBuilder_04(this);
        }
    }
}
