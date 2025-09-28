package Sep27;

/*Q1.Insert element in an array dynamically.
 *Q2.Find Minimum element in an Array
 *Q3.Find Maximum element in an Array
 *Q4. Calculate sum and Average of Array Element
 
   NOTE: fetch the elements of the array using for-each loop/enhance for loop only
 * */
import java.util.Scanner;

public class insertElementArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size:");
		int size = sc.nextInt();
		
		int arr[] = new int[size];
		System.out.println("Enter the Array Element:");
		
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Array Element are: ");
		
		for (int i : arr) {
			System.out.print(i + " ");
		}

	}

}
