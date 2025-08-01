public class Calculator {

    public int sum(int x, int y) {
        System.out.println("Tiek izsaukta int versija");

        return x + y;
    }

    public double sum(double x, double y) {
        System.out.println("Tiek izsaukta double versija");

        return x + y;
    }

    public int sum(int x, int y, int z) {
        System.out.println("Tiek izsaukta int versija ar 3 param");

        return x + y + z;
    }
}
