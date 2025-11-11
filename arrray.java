import java.util.Scanner;

public class arrray {
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);

        System.out.println("enter the nu of student");
         int size=sc.nextInt();
           sc.nextLine();
        
         
         String[] names=new String[size];

         for( int i=0; i<size; i++){
            System.out.println("enter the name "+(i+1+":"));
            names[i]=sc.nextLine();
         }
         System.out.println("---student-----");
            for(int i=0; i<size; i++){
                System.out.println((i+1)+":"+names[i]);
            }
    }
    
}
