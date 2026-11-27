import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] a = new int[2][3];
        System.out.println("Write 2x3 matrix");
        for (int i = 0; i < a.length; i++){
            for (int j = 0; j < a[i].length; j++){
            a[i][j] = scanner.nextInt();

            }
        }
        for (int i = 0; i < a.length; i++){
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

    }
}