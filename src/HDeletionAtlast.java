import java.util.Arrays;

public class HDeletionAtlast {
	public static void main(String[] args) {
		 int arr[]= {10,20,30,40,50};
		 int arr2[]=new int[arr.length-1];
		 for(int i=0;i<arr.length-1;i++)
		 {
			 arr2[i]=arr[i];
		 }
		 System.out.println(Arrays.toString(arr2));

	}
}
