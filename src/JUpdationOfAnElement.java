import java.util.Arrays;
import java.util.Scanner;
public class JUpdationOfAnElement {
	public static void main(String[] args) {
		 int arr[]= {4,5,6,7,8,9};
		 System.out.println("please enter the index number:");
		 Scanner s =new Scanner(System.in);
		 int ind=s.nextInt();
		 System.out.println("please enter the value::");
		 int value=s.nextInt();
		 for(int i=0;i<arr.length;i++)
		 {
			 if(i==ind)
			 {
				 arr[i]=value;
			 }
		 }
		 System.out.println(Arrays.toString(arr));
	}
}
