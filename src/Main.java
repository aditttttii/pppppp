import java.util.*;
public class Main {
    static ArrayDeque<String> line = new ArrayDeque<>();
    static HashMap<String, Integer> arrivalTime = new HashMap<>();
    static int currentTime = 0;
    static long totalWait = 0;
    static int servedCount = 0;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        printHelp();
        while (true) {
            System.out.print(">");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                continue;
            }
            String[] parts = input.split(" ");
            String command = parts[0].toUpperCase();
            switch (command) {
                case "HELP":
                    printHelp();
                    break;
                case "ARRIVE":
                    if (parts.length < 2) {
                        System.out.println("Usage: ARRIVE <name>");
                    } else {
                        arrive(parts[1]);
                    }
                    break;
                case "VIP_ARRIVE":
                    if (parts.length < 2) {
                        System.out.println("Usage: VIP_ARRIVE <name>");
                    } else {
                        vipArrive(parts[1]);
                    }
                    break;
                case "SERVE":
                    serve();
                    break;
                case "LEAVE":
                    if (parts.length < 2) {
                        System.out.println("Usage: LEAVE <name>");
                    } else {
                        leave(parts[1]);
                    }
                    break;
                case "PEEK":
                    peek();
                    break;
                case "SIZE":
                    System.out.println("Line size: " + line.size());
                    break;
                case "PRINT":
                    System.out.println("Line (front -> back): " + line);
                    break;
                case "TICK":
                    if (parts.length < 2) {
                        System.out.println("Usage: TICK <minutes>");
                    } else {
                        tick(parts[1]);
                    }
                    break;
                case "STATS":
                    stats();
                    break;
                case "EXIT":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Unknown command. Type HELP.");
            }
        }
    }
    static void printHelp() {
        System.out.println("Cafeteria Line Manager — Commands:");
        System.out.println("HELP");
        System.out.println("ARRIVE <name>");
        System.out.println("VIP_ARRIVE <name>");
        System.out.println("SERVE");
        System.out.println("LEAVE <name>");
        System.out.println("PEEK");
        System.out.println("SIZE");
        System.out.println("PRINT");
        System.out.println("TICK <minutes>");
        System.out.println("STATS");
        System.out.println("EXIT");
    }
    static void arrive(String name) {
        if (arrivalTime.containsKey(name)) {
            System.out.println("Name already in system");
            return;
        }
        line.addLast(name);
        arrivalTime.put(name, currentTime);
        System.out.println(name + " arrived at time " + currentTime +
                ". Line size = " + line.size());
    }
    static void vipArrive(String name) {
        if (arrivalTime.containsKey(name)) {
            System.out.println("Name already in system");
            return;
        }
        line.addFirst(name);
        arrivalTime.put(name, currentTime);

        System.out.println("VIP " + name + " arrived at front. Line size = " + line.size());
    }

    static void serve() {

        if (line.isEmpty()) {
            System.out.println("No one to serve.");
            return;
        }

        String name = line.removeFirst();
        int arrival = arrivalTime.get(name);

        int wait = currentTime - arrival;

        totalWait += wait;
        servedCount++;

        arrivalTime.remove(name);

        System.out.println("Served: " + name + " (waited " + wait + " min)");
    }

    static void leave(String name) {

        boolean removed = line.removeFirstOccurrence(name);

        if (!removed) {
            System.out.println("Not found");
            return;
        }

        arrivalTime.remove(name);

        System.out.println(name + " left the line. Line size = " + line.size());
    }

    static void peek() {

        if (line.isEmpty()) {
            System.out.println("Line is empty.");
        } else {
            System.out.println("Next: " + line.peekFirst());
        }
    }

    static void tick(String value) {

        try {

            int minutes = Integer.parseInt(value);

            if (minutes < 0) {
                System.out.println("Minutes must be >= 0");
                return;
            }

            currentTime += minutes;

            System.out.println("Time advanced by " + minutes +
                    ". Current time = " + currentTime);

        } catch (NumberFormatException e) {

            System.out.println("Invalid number");

        }
    }

    static void stats() {

        double avg = 0;

        if (servedCount > 0) {
            avg = (double) totalWait / servedCount;
        }

        System.out.printf("Served count = %d, Avg wait = %.2f min\n",
                servedCount, avg);
    }
}