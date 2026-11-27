public class Main {
    public static void main(String[] args) {
        int[] a = {7, 2, 0, 6, 9, 75};
        int count = 0;
        for(int i = 0; i < a.length ; i++) {
            if(a[0] < a[i]){
                count++;
            }
        }
        System.out.println(count + " greater than " + a[0]);
    }
}
