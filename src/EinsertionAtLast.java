import java.util.Arrays;
import java.util.Scanner;

public class EinsertionAtLast {
	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 4, 5 };
		Scanner s = new Scanner(System.in);
		System.out.println("please enter a element::");
		int elm = s.nextInt();
		int arr1[] = new int[arr.length + 1];
		for (int i = 0; i < arr.length; i++) {
			arr1[i] = arr[i];
		}
		arr1[arr1.length-1] = elm;
		System.out.println(Arrays.toString(arr1));
	}
}
