public class Main {
    public static void main(String[] args) {
        int[] a = {-10, -2, 3, -3, -5, 7, 9, 2, 5, -2};
        int sum = 0;
        for(int i = 0; i < a.length; i++) {
            if(a[i] > 0){
                sum += a[i];
            }
        }
        System.out.println(sum);
    }
}
