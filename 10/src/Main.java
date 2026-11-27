public class Main {
    public static void main(String[] args) {
        int[][] a = {
                {0,15,0},
                {0,5,4},
                {0,6,0}
        };
        int zero = 0;

        for (int i = 0; i < a.length; i++){
            for (int j = 0; j < a[i].length; j++){
             if(a[i][j] == 0){
                 zero++;
                }
            }
        }
        for (int i = 0; i < a.length; i++){
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("zeros: " + zero);

    }
}