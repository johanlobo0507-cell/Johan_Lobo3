package Test3;

public class Q8 {

	 public static void main(String[] args) {
	        int[] arr = {120, 45, 9, 632, 78, 211};
	        
	        radixSort(arr);
	        
	        System.out.print("\nFinal Sorted Array: ");
	        printArray(arr);
	    }

	    public static void radixSort(int[] arr) {
	        int max = arr[0];
	        for (int i = 1; i < arr.length; i++) {
	            if (arr[i] > max) {
	                max = arr[i];
	            }
	        }

	        for (int exp = 1; max / exp > 0; exp *= 10) {
	            countingSort(arr, exp);
	            
	            if (exp == 1) {
	                System.out.print("ones pass: ");
	            } else if (exp == 10) {
	                System.out.print("tens pass: ");
	            } else if (exp == 100) {
	                System.out.print("hundreds pass: ");
	            }
	            printArray(arr);
	        }
	    }

	    public static void countingSort(int[] arr, int exp) {
	        int n = arr.length;
	        int[] output = new int[n];
	        int[] count = new int[10];

	        for (int i = 0; i < n; i++) {
	            int digit = (arr[i] / exp) % 10;
	            count[digit]++;
	        }

	        for (int i = 1; i < 10; i++) {
	            count[i] += count[i - 1];
	        }

	        for (int i = n - 1; i >= 0; i--) {
	            int digit = (arr[i] / exp) % 10;
	            output[count[digit] - 1] = arr[i];
	            count[digit]--;
	        }

	        for (int i = 0; i < n; i++) {
	            arr[i] = output[i];
	        }
	    }

	    public static void printArray(int[] arr) {
	        System.out.print("{");
	        for (int i = 0; i < arr.length; i++) {
	            System.out.print(arr[i]);
	            if (i < arr.length - 1) {
	                System.out.print(", ");
	            }
	        }
	        System.out.println("}");
	    }
}
