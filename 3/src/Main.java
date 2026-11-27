import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[8];
        int count = 0;
        System.out.println("enter 8 integers");
        for(int i = 0; i < a.length; i++){
            a[i] = scanner.nextInt();
        }
        for(int i = 0; i < a.length; i++){
            if(a[i] >= 10 && a[i] <= 20){
                count++;
            }
        }
        System.out.println("count of value from 10 to 20: "+ count);
        scanner.close();
    }
}
