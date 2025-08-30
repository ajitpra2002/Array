import java.util.Scanner;

public class Traversal {

	public static void main(String[] args) {
		 System.out.println("please enter the size of the element::");
		 int size ;
		 Scanner s=new Scanner(System.in);
		 size=s.nextInt();
		 int arr[]=new int[size];
		 System.out.println("please enter the element:::");
		 for(int i=0;i<size;i++) {
			 arr[i]=s.nextInt();
		 }
		 System.out.println("After Traversal");
		 for(int i=0;i<size;i++) {
			  System.out.println(arr[i]);
		 }
		 
	}

}
