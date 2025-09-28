package Sep27;

//Que 4 : Find Prime Number From Array
//====================================
//
//-> Write a java program to print all the prime number from array.
//
//-> Example :
//
//   Input : {1,2,3,4,5,6,7,11}
//
//   Ouput : 2,3,5,7,11
//
//-> Follow the below given requirments To devlop this program .....
//
//
//STEP 1 : Create PrimeNumbersOfArray class.
//
//STEP 2 : In PrimeNumbersOfArray class create one user defined methods like below
//       
//         -> public static boolean isPrime(int n) : this method will check given element is prime or not and will return true/false.
//
//STEP 3 : Create main method in same class and follow below steps to perform the operation.
//
//         1) Read the N size of array from user and based on N size create the new array using new keyword.
//
//         2) Read N elements from user and store into the array using loop.
//
//         3) iterate one by one elements from array using loop and call the isPrime() method to check elements are prime or not.
//             if elements is prime then only print that elements.
//
//Conditions :
//------------
//         if N<0 then print message "Error...Negative size"
//         if N==0 then print message "Error...Array size is 0"
//
//
//TEST CASE 1 :
//-------------
//sample input :  N = -5
//sample output : Error...Negative size
//
//
//TEST CASE 2 :
//-------------
//sample input :  N = 0
//sample output : Error...Array size is 0
//
//
//TEST CASE 3 :
//-------------
//sample input :  N = 11
//                int arr[N];
//                arr[]= {1,2,3,4,5,6,7,8,9,10,11}
//
//sample output : 2 3 5 7 11


import java.util.Scanner;
public class PrimeNumberFromArray {

	public static void findPrimeNumber(int arr[]) {
		int count;
		int temp;
		for (int i = 0; i < arr.length; i++) {
			count = 0;
			temp = arr[i];
			for (int j = 1; j <= temp; j++) {
				if (temp % j == 0) {
					count++;
				}
			}
			if (count == 2) {
				System.out.println(arr[i]);
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size: ");
		int size = sc.nextInt();
		if (size < 0) {
			System.err.println("Error...Array is Negative");
		} else if (size == 0) {
			System.err.println("Error...Array size of 0");
		} else {
			int arr[] = new int[size];
			System.out.println("Enter the Array Element: ");
			for (int i = 0; i < arr.length; i++) {
				arr[i] = sc.nextInt();
			}

			findPrimeNumber(arr);
		}
	}
}
