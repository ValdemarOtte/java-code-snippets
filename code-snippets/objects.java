public class Main {
    static class Point {
        int x;
        int y;

        Point() {
            this(0, 0);
        }

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void printPoint() {
            System.out.println("(" + this.x + "," + this.y + ")");
        }

        public void scalaPoint(int scala) {
            this.x = this.x * scala;
            this.y = this.y * scala;
        }
    }

    public static void main(String[] args) {
        Point pointOne = new Point();
        Point pointTwo = new Point(4, 2);
        pointOne.printPoint();
        pointTwo.printPoint();
        pointTwo.scalaPoint(2);
        pointTwo.printPoint();
    }
}
