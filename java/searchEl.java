
import java.util.Scanner;


class searchEl {
    public static void main(String[] args) {
        int[] arr1=new int[4];
        Scanner sc =new Scanner(System.in);
        System.out.println("enter 4 element");
        for (int i = 0; i < 4; i++) {
            arr1[i]=sc.nextInt();
        }
        System.out.println("enter element to search :");
        int s=sc.nextInt();
        int f=0;
        int pos=0;
        for (int i = 0; i < 4; i++) {
            if(arr1[i]==s){
                f=1;
                pos=i;
            }

        }   

        if(f==1){
            System.out.println("element found at :"+pos);
        }
        else{
            System.out.println("element not found");
        }
    }
}
