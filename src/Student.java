public class Student {
        private String name;
        private int bagSize;
        public Student(String name, int bagSize) {
            this.name = name;
            this.bagSize = bagSize;
        }
        public String getName() {
            return name;
        }
        public int getBagSize() {
            return bagSize;
        }
        public boolean setBagSize(int bagSize) {
            if (bagSize < 1 || bagSize > 100) {
                return false;
            }
            this.bagSize = bagSize;
            return true;
        }
    }