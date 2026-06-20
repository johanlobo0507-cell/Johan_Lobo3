package Test3;

public class Test2code {

	public static void main(String[] arg) {
		
		
	        int[] arr = {2, 6, 10, 14, 18, 22, 26, 30, 34, 38, 42, 46};
	        int target = 34;
	        
	        int n = arr.length;
	        int step = (int) Math.floor(Math.sqrt(n));
	        int prev = 0;

	        System.out.println("Starting Jump Search for target " + target + " with block size " + step);

	        int jumpTo = step - 1;
	        while (jumpTo < n && arr[jumpTo] < target) {
	            System.out.println("Jumped to block ending at index " + jumpTo + " (Value: " + arr[jumpTo] + ")");
	            prev = jumpTo + 1;
	            jumpTo += step;
	        }

	        int blockEnd = Math.min(jumpTo, n - 1);
	        System.out.println("Target range identified. Final block is between indices " + prev + " and " + blockEnd);

	        System.out.println("\nExecuting Linear Search inside the block...");
	        int foundIndex = -1;
	        for (int i = prev; i <= blockEnd; i++) {
	            System.out.println("  - Checking index " + i + " (Value: " + arr[i] + ")");
	            if (arr[i] == target) {
	                foundIndex = i;
	                break;
	            }
	        }

	        System.out.println();
	        if (foundIndex != -1) {
	            System.out.println("Target " + target + " was found at index: " + foundIndex);
	        } 
	    }
	}

