import java.util.Scanner;

public class ISearchingOfElement {
	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40, 50 };
		Scanner s = new Scanner(System.in);
		System.out.println("please enter a element which you want to search::");
		int search = s.nextInt();
		int t =0 ;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == search) {
				System.out.println(search + " is present at index number " + i);
				t = 1;
			}
		}
		if (t == 1) 
		{
			
		} 
		else
		{
			System.out.println("element is not present!!!!!");
		}
	}
}
