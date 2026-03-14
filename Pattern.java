public class Pattern {
    public static void main(String[] args) {

        int n = 5;

        for (int i = 1; i <= 2 * n - 1; i++) {

            int row = (i <= n) ? i : 2 * n - i;

            for (int j = 1; j <= n + row - 1; j++) {
                if (j <= n - row)
                    System.out.print(" ");
                else if (j == n - row + 1 || j == n + row - 1)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.println();
        }
    }
}