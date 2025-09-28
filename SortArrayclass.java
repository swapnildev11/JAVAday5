package Sep27;

//Que 5 : Sorting Array Using User-Defined Logic
//==============================================
//
//-> Write a java program to sort the array in Ascending order and Descending order.
//
//-> Example :
//
//   Input : {5,2,1,4,3};
// 
//   Output :
//         Ascending Order  : [1,2,3,4,5]
//         Descending Order : [5,4,3,2,1]
//
//-> Follow the below given requirments To devlop this program .....
//
//
//STEP 1 : Create SortArray class.
//
//STEP 2 : In SortArray class create 2 user defined methods like below
//       
//         -> public static int[] ascendingSort(int arr[]) : this method will return sorted array object in ascending order.
//
//         -> public static int[] descendingSort(int arr[]) : this method will return sorted array object in descending order.
//
//STEP 3 : Create main method in same class and follow below steps to perform the operation.
//
//         1) Read the N size of array from user and based on N size create the new array using new keyword.
//
//         2) Read N elements from user and store into the array using loop.
//
//         3) Call above both methods by passing array object. and also stored objects into some array variable which is return by both methods like below.
//           
//             int result1 [] = ascendingSort(arr);
//             int result2 [] = descendingSort(arr);
//         
//         4) print the result1 and result2 object.
//             
//
//Conditions :
//------------
//         if N<0 then print message "Error...Negative size"
//         if N==0 then print message "Error...Array size is 0"
//         if array == null then print "Error...Array object is null"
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
//sample input :  N = 5
//                int arr[N];
//                arr=null;
//
//sample output : Error...Array object is null
//
//
//TEST CASE 4 :
//-------------
//sample input :  N = 5
//                int arr[N];
//                arr[]= {10,5,6,1,20}
//
//sample output :  Ascending order = 1 5 6 10 20
//                 Descending order = 20 10 6 5 1


import java.util.Scanner;
//2 6 5 3 
public class SortArrayclass {

	
	public static void ascOrder(int arr[]) {
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-i-1;j++){
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		System.out.println("\nShorting Array Ascending Order : ");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}
	public static void decOrder(int arr[]) {
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-i-1;j++) {
				if(arr[j]<arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		System.out.println("\nShorting Array Decending Order :");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Size of Array: ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter Array Element: ");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Before Shorting Array:");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		ascOrder(arr);
		decOrder(arr);
	}

}
