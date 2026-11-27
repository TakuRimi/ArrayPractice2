public class Main {
    public static void main(String[] args) {
        int[] a = {7, 2, 0, 6, 9, 45,2,8};
        int[] a2 = new int[8];

        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                a2[i] = a[i];
            }
        }
        for (int i = 0; i < a.length; i++) {
            if(a2[i] > 0){
                System.out.print(a2[i] + " ");
            }
        }
    }
}