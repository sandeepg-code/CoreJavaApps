package udemy.javaspringboot;

/**
 * Track Library Members with Static Members
 * Build a LibraryMember class that demonstrates the difference between instance variables and static variables.
 *
 * Each library member should have its own:
 * String name
 * int memberId
 *
 * The class should also maintain one shared variable:
 * static int totalMembers
 * This value represents how many LibraryMember objects have been created.
 *
 * Create this constructor:
 * LibraryMember(String name, int memberId)
 * The constructor should:
 * initialize the member's name
 * initialize the member ID
 * increase the shared totalMembers count by one
 * Implement:
 * String getMemberInfo()
 * Return the member information in this exact format:
 * 202 - Meera
 * Implement:
 * static int getTotalMembers()
 * Return the number of members created.
 *
 * Also implement:
 * static void resetMemberCount()
 * Set the shared member count back to 0.
 *
 * Learning Objective: Differentiate between instance and class-level state by using static fields and static methods.
 */

class LibraryMember {
    String name;
    int memberId;

    static int totalMembers = 0;

    LibraryMember(String name, int memberId) {
        // TODO: initialize name and memberId
        this.name = name;
        this.memberId = memberId;
        // TODO: increase the shared member count
        totalMembers++;
    }

    String getMemberInfo() {
        return this.memberId + " - " + this.name; // TODO
    }

    static int getTotalMembers() {
        return totalMembers; // TODO
    }

    static void resetMemberCount() {
        // TODO: reset the shared member count
        totalMembers = 0;
    }
}

public class Ex7_TrackLibraryMember {
    public static void main(String[] args) {
        LibraryMember libraryMember = new LibraryMember("Pinto", 101);
        System.out.println(libraryMember.getMemberInfo() + " totalMembers: " + LibraryMember.getTotalMembers());

        LibraryMember pranav = new LibraryMember("Pranav", 201);
        System.out.println(pranav.getMemberInfo() + " totalMembers: " + LibraryMember.getTotalMembers());

        LibraryMember.resetMemberCount();
        System.out.println(libraryMember.getMemberInfo() + " totalMembers: " + LibraryMember.getTotalMembers());
    }
}
