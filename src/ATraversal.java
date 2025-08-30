import java.util.Arrays;
import java.util.Scanner;
/*What is an Array?
An array is the simplest data structure where a collection of similar data 
elements takes place and each data element can be accessed directly by only
 using its index number.

Array Advantages
1.Random access
2.Easy sorting and iteration
3.Replacement of multiple variables
Array Disadvantages
1.Size is fixed
2.Difficult to insert and delete
3.If capacity is more and occupancy less, most of the array index are gets wasted 
Needs contiguous memory to get allocated
*/
public class ATraversal {
	public static void main(String[] args) {
		 
		int arr[]= {1,2,3,4,5,6,7};//Dec+initialization index=length-1
		System.out.println(Arrays.toString(arr));//printing like a arrays
		for(int i=0;i<arr.length;i++)//traversing of array
		{
			System.out.println("Arr"+"["+i+"]"+"-->"+arr[i]);
		}
	}
}


















