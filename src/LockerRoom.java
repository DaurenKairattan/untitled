public class LockerRoom {
    private Locker[] lockers;
    private int count;
    public LockerRoom(int capacity) {
        lockers = new Locker[capacity];
        count = 0;
    }
    public int getCount() {
        return count;
    }
    public Locker getLocker(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        return lockers[index];
    }
    public boolean addLocker(int size) {
        if (size < 1 || size > 100 || count >= lockers.length) {
            return false;
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
        return true;
    }
    public int findLockerNumberByStudent(String name) {
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getName().equals(name)) {
                return lockers[i].getNumber();
            }
        }
        return -1;
    }
    public Locker put(Student student) {
        if (student == null || student.getBagSize() < 1 || student.getBagSize() > 100) {
            return null;
        }
        if (findLockerNumberByStudent(student.getName()) != -1) {
            return null;
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (best == null || current.getSize() < best.getSize()) {
                    best = current;
                }
            }
        }
        if (best != null && best.put(student)) {
            return best;
        }
        return null;
    }
    public int take(String name) {
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (!current.isFree() && current.getOwner().getName().equals(name)) {
                int num = current.getNumber();
                current.take();
                return num;
            }
        }
        return -1;
    }
    public void printStatus() {
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree()) {
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + " l): free");
            } else {
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + " l): "
                        + l.getOwner().getName() + ", bag " + l.getOwner().getBagSize() + " l");
            }
        }
    }
    public void printReport() {
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyInOccupied = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree()) {
                freeVolume += l.getSize();
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + " l): free");
            } else {
                occupiedCount++;
                occupiedVolume += l.getSize();
                bagsVolume += l.getOwner().getBagSize();
                emptyInOccupied += l.getEmptySpace();
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + " l): "
                        + l.getOwner().getName() + ", bag " + l.getOwner().getBagSize()
                        + " l, empty " + l.getEmptySpace() + " l");
            }
        }

        System.out.println("Occupied lockers: " + occupiedCount + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume + " l (bags " + bagsVolume + " l, empty " + emptyInOccupied + " l)");
    }
}