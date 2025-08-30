import java.util.Arrays;
import java.util.Scanner;

public class DInsertionAtBegning {
	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 4, 5 };
		Scanner s = new Scanner(System.in);
		System.out.println("please enter a element::");
		int elm = s.nextInt();
		int arr1[] = new int[arr.length + 1];
		for (int i = 1; i < arr1.length; i++) {
			arr1[0] = elm;
			arr1[i] = arr[i - 1];
		}
		System.out.println(Arrays.toString(arr1));
	}

}
