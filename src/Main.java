import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLine()) {
            return;
        }
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: invalid number of lockers");
            return;
        }
        if (n < 1) {
            System.out.println("Error: invalid number of lockers");
            return;
        }
        LockerRoom room = new LockerRoom(n);

        if (!scanner.hasNextLine()) {
            return;
        }
        String[] sizesLine = scanner.nextLine().trim().split("\\s+");
        if (sizesLine.length != n) {
            System.out.println("Error: invalid number of locker sizes");
            return;
        }

        for (int i = 0; i < n; i++) {
            int size;
            try {
                size = Integer.parseInt(sizesLine[i]);
            } catch (NumberFormatException e) {
                System.out.println("Error: a locker size must be 1-100");
                return;
            }
            if (!room.addLocker(size)) {
                System.out.println("Error: a locker size must be 1-100");
                return;
            }
        }

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split("\\s+");
            String cmd = parts[0];

            if (cmd.equals("put")) {
                if (parts.length < 3) {
                    System.out.println("Error: invalid put command");
                    continue;
                }
                String name = parts[1];
                int bagSize;
                try {
                    bagSize = Integer.parseInt(parts[2]);
                } catch (NumberFormatException e) {
                    System.out.println("Error: bag size must be an integer");
                    continue;
                }

                if (bagSize < 1 || bagSize > 100) {
                    System.out.println("Error: a bag must have 1-100 l");
                    continue;
                }
                if (room.findLockerNumberByStudent(name) != -1) {
                    System.out.println("Error: " + name + " already has a locker");
                    continue;
                }

                Student student = new Student(name, bagSize);
                Locker assigned = room.put(student);
                if (assigned == null) {
                    System.out.println("Error: no free locker for " + name);
                } else {
                    System.out.println(name + " -> locker " + assigned.getNumber() + " (" + assigned.getSize() + " l)");
                }
            } else if (cmd.equals("take")) {
                if (parts.length < 2) {
                    System.out.println("Error: invalid take command");
                    continue;
                }
                String name = parts[1];
                int lockerNum = room.take(name);
                if (lockerNum == -1) {
                    System.out.println("Error: " + name + " has no locker");
                } else {
                    System.out.println(name + " took the bag from locker " + lockerNum);
                }
            } else if (cmd.equals("where")) {
                if (parts.length < 2) {
                    System.out.println("Error: invalid where command");
                    continue;
                }
                String name = parts[1];
                int lockerNum = room.findLockerNumberByStudent(name);
                if (lockerNum == -1) {
                    System.out.println("Error: " + name + " has no locker");
                } else {
                    System.out.println(name + ": locker " + lockerNum);
                }
            } else if (cmd.equals("status")) {
                room.printStatus();
            } else if (cmd.equals("report")) {
                room.printReport();
            } else {
                System.out.println("Error: unknown command");
            }
        }
    }
}