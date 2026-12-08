import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteManager {
    private final LinkedList<String> routeStops = new LinkedList<>();

    public void addAtBeginning(String stop) {
        routeStops.addFirst(stop);
        System.out.println("Added \"" + stop + "\" at the beginning of the route.");
    }

    public void addAtEnd(String stop) {
        routeStops.addLast(stop);
        System.out.println("Added \"" + stop + "\" at the end of the route.");
    }

    public void addAtPosition(int position, String stop) {
        int index = position - 1;
        if (index < 0 || index > routeStops.size()) {
            System.out.println("Invalid position " + position + ". Valid range is 1 to " + (routeStops.size() + 1) + ".");
            return;
        }
        routeStops.add(index, stop);
        System.out.println("Added \"" + stop + "\" at position " + position + ".");
    }

    public void removeByName(String stop) {
        if (routeStops.remove(stop)) {
            System.out.println("Removed bus stop \"" + stop + "\" from the route.");
        } else {
            System.out.println("Bus stop \"" + stop + "\" not found in the route.");
        }
    }

    public void removeByPosition(int position) {
        int index = position - 1;
        if (index < 0 || index >= routeStops.size()) {
            System.out.println("Invalid position " + position + ". Cannot remove stop.");
            return;
        }
        String removed = routeStops.remove(index);
        System.out.println("Removed bus stop \"" + removed + "\" from position " + position + ".");
    }

    public void searchStop(String stop) {
        int index = routeStops.indexOf(stop);
        if (index != -1) {
            System.out.println("Bus stop \"" + stop + "\" found at position " + (index + 1) + ".");
        } else {
            System.out.println("Bus stop \"" + stop + "\" not found in the route.");
        }
    }

    public void displayRoute() {
        System.out.println("\n--- Current Bus Route (" + routeStops.size() + " stops) ---");
        if (routeStops.isEmpty()) {
            System.out.println("Route is empty.");
            return;
        }
        for (int i = 0; i < routeStops.size(); i++) {
            System.out.println((i + 1) + ". " + routeStops.get(i));
        }
    }

    public static void main(String[] args) {
        BusRouteManager manager = new BusRouteManager();
        Scanner sc = new Scanner(System.in);

        manager.addAtEnd("Banashankari");
        manager.addAtEnd("Jayanagar 4th Block");
        manager.addAtEnd("Majestic");
        manager.addAtBeginning("Padmanabhanagar");
        manager.addAtPosition(3, "South End Circle");
        manager.displayRoute();

        System.out.print("\nEnter stop name to search: ");
        manager.searchStop(sc.nextLine().trim());

        System.out.print("Enter stop name to remove: ");
        manager.removeByName(sc.nextLine().trim());

        System.out.print("Enter position number to remove: ");
        if (sc.hasNextInt()) {
            int pos = sc.nextInt();
            sc.nextLine();
            manager.removeByPosition(pos);
        }

        manager.displayRoute();
        sc.close();
    }
}
