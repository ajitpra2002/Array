import java.util.Arrays;
import java.util.Scanner;

public class InsertionAtSpecficPosition {
	public static void main(String[] args) {
		 System.out.println("please enter the size of the element::");
		 int size;
		 Scanner s=new Scanner(System.in);
		 size=s.nextInt();
		 int size1=size+1;
		 int arr[]=new int[size];
		 System.out.println("please enter the element:::");
		 for(int i=0;i<size;i++) {
			 arr[i]=s.nextInt();
		 }
		 int data,pos;
		 System.out.println("please enter the data you want to insert::");
		 data=s.nextInt();
		 System.out.println("please enter the position of the arrayy:");
		 pos=s.nextInt();
		 int arr1[]=new int[size1];
		 System.out.println(arr1.length);
		 for(int i=0;i<size;i++) {
			 arr1[i]=arr[i];
		 }
		 for(int i=size1-1;i>=pos-1;i--) {
			 arr1[i]=arr1[i-1];
		 }
		// arr[pos-1]=data;
		  System.out.println(Arrays.toString(arr1));
	}
}
