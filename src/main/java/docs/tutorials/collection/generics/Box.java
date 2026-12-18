package docs.tutorials.collection.generics;

public class Box {

    private Object object;

    public Object getObject() {
        return object;
    }

    public void setObject(Object object) {
        this.object = object;
    }

    public void processStringInBox() {
        System.out.println("In processStringInBox() for some String specific operation.");
        String str = (String) getObject();
        System.out.println("Str: " + str);
    }
}
