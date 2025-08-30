import java.util.Arrays;

public class GDeletionAtBegning {

	public static void main(String[] args) {
		 int arr[]= {10,20,30,40,50};
		 int arr2[]=new int[arr.length-1];
		 for(int i=1;i<arr.length;i++)
		 {
			 arr2[i-1]=arr[i];
		 }
		 System.out.println(Arrays.toString(arr2));

	}

}
