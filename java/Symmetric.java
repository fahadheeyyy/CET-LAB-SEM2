import java.util.Scanner;

class Symmetric{
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        
        int[][] arr = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("["+i+"]["+j+"] : ");
                arr[i][j]=sc.nextInt();
            }
            System.out.println();
        }

        int f=0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (arr[i][j]!=arr[j][i]) {
                    f=1;
                }

            }
        }

        if (f==0) {
            System.out.println("matrix is symmetric");

        }
        else{
            System.out.println("matrix is not symmetric");
        }

    }
}