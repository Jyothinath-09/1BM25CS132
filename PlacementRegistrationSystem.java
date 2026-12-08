import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class PlacementStudent {
    private final String usn;
    private final String name;
    private final String branch;
    private final double cgpa;

    public PlacementStudent(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String getUsn() {
        return usn;
    }

    @Override
    public String toString() {
        return "USN: " + usn + " | Name: " + name + " | Branch: " + branch + " | CGPA: " + cgpa;
    }
}

public class PlacementRegistrationSystem {
    private final List<PlacementStudent> studentList = new ArrayList<>();
    private final Map<String, PlacementStudent> usnIndex = new HashMap<>();

    public void registerStudent(PlacementStudent s) {
        studentList.add(s);
        usnIndex.put(s.getUsn(), s);
    }

    public void lookupByUsn(String usn) {
        PlacementStudent found = usnIndex.get(usn);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("No student registered with USN: " + usn);
        }
    }

    public void displayAll() {
        System.out.println("\n=== Registered Placement Students ===");
        for (PlacementStudent s : studentList) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        PlacementRegistrationSystem system = new PlacementRegistrationSystem();
        system.registerStudent(new PlacementStudent("1BM23CS010", "Rohan Kulkarni", "CSE", 9.12));
        system.registerStudent(new PlacementStudent("1BM23EC042", "Meera Nair", "ECE", 8.75));
        system.registerStudent(new PlacementStudent("1BM23IS018", "Karthik Hegde", "ISE", 8.94));

        system.displayAll();
        System.out.println();
        system.lookupByUsn("1BM23EC042");
    }
}
