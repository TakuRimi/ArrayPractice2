import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[7];
        double average = 0;
        double all = 0;
        int above = 0;
        System.out.println("Write 7 temperatures");
        for (int i = 0; i < a.length; i++){
            a[i] =  scanner.nextInt();
        }
        for (int i = 0; i < a.length; i++) {
            all += a[i];
        }

        average = all / a.length;

        for (int i = 0; i < a.length; i++) {
            if(a[i] > average){
                above++;
            }
            System.out.print(a[i] + " ");
        }
        System.out.println();
        System.out.println("average: " + average);
        System.out.println("above average: " + above);
    }
}
