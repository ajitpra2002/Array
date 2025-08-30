import java.util.Arrays;
import java.util.Scanner;

public class CInsertionAtSpecificPosition {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 4, 5 };// --{1,2,6,3,4,5}-->ind=2
		Scanner s = new Scanner(System.in);
		System.out.println("please enter the index where you want to inser a element:");
		int ind = s.nextInt();
		System.out.println("please enter the element::");
		int elm = s.nextInt();
		int arr2[] = new int[arr.length + 1];
		for (int i = 0; i < arr2.length; i++) {
			if (i < ind) {
				arr2[i] = arr[i];
			} else if (i == ind) {
				arr2[ind] = elm;
			} else {
				arr2[i] = arr[i - 1];
			}
		}
		System.out.println(arr[1]);
		System.out.println(Arrays.toString(arr2));
  main1(arr, ind, elm);
	}

	public static void main1(int arr[], int ind, int value) {
		int arr1[]=new int[arr.length+1]; 
		for (int i = 0; i < arr1.length; i++) {
				if(i<ind) {
					arr1[i]=arr[i];
				}
				else if(i==ind) {
					arr1[i]=value;
				}
				else {
					arr1[i]=arr[i-1];
				}
		}
		System.out.println(Arrays.toString(arr1));
	}
	
}
