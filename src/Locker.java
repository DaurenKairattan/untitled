public class Locker {
    private int number;
    private int size;
    private Student owner;
    public Locker(int number, int size) {
        this.number = number;
        this.size = size;
        this.owner = null;
    }
    public int getNumber() {
        return number;
    }
    public int getSize() {
        return size;
    }
    public Student getOwner() {
        return owner;
    }
    public boolean isFree() {
        return owner == null;
    }
    public boolean put(Student student) {
        if (student == null || !isFree() || student.getBagSize() > size) {
            return false;
        }
        owner = student;
        return true;
    }
    public boolean take() {
        if (isFree()) {
            return false;
        }
        owner = null;
        return true;
    }
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }
}