public class Main {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 6, 95, 745};
        for(int i = 0; i < a.length ; i++) {
            a[i] += 5;

        }
        for(int i = 0; i < a.length ; i++) {
            System.out.print(a[i] + " ");
        }
    }
}