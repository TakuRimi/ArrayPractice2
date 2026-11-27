public class Main {
    public static void main(String[] args) {
        int[] a = {810, 42, 3, 6, 95, 72, 745};
        int min = a[0];
        int index = 0;
        for(int i = 0; i < a.length ; i++){
            if(a[i] < min){
                min = a[i];
                index = i;
            }
        }
        System.out.println("Min: " + min);
        System.out.println("index: "+ index);
    }
}