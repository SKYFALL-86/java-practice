package Old_files.Old_Series.s13;

public class Ex2 {
    public class DicePair {
        private int die1;
        private int die2;

        public DicePair() {
            roll();
        }

        public void roll() {
            die1 = (int) (Math.random() * 6) + 1;
            die2 = (int) (Math.random() * 6) + 1;
        }

        public int total() {
            return die1 + die2;
        }

        @Override
        public String toString() {
            return "DicePair[" + die1 + ", " + die2 + "]";
        }
    }
}
