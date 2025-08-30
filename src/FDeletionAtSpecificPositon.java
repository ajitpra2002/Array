import java.util.Arrays;
import java.util.Scanner;

public class FDeletionAtSpecificPositon {
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		Scanner s=new Scanner(System.in);
		System.out.println("please enter the index where you want to delet!!");
		int ind=s.nextInt();
		int arr2[]=new int[arr.length-1];
		for(int i=0;i<arr.length;i++)
		{
			if(i<ind)//let ind=2-->i is true for 0,1
			{
				arr2[i]=arr[i];
			}
			else if(i>ind)
			{
				arr2[i-1]=arr[i];
			}
		}
		System.out.println(Arrays.toString(arr2));
	}

}
