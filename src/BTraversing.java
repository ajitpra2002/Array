import java.util.Arrays;
import java.util.Scanner;

public class BTraversing {

	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		System.out.println("please enter the size of the array");
		int size=s.nextInt();
		int arr1[]=new int[size] ;//dec
		System.out.println("please enter the element of the arrays");
		for(int i=0;i<arr1.length;i++)
		{
			arr1[i]=s.nextInt();
		}
		System.out.println("Element of the arrays-->");
		for(int i=0;i<arr1.length;i++)//traversing of array
		{
			System.out.println(arr1[i]);
		}
		System.out.println(Arrays.toString(arr1));

	}

}
