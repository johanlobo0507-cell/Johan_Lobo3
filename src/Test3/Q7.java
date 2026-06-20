package Test3;

public class Q7 {

	 public static void main(String[] args) {
	        int[] arr = {10, 18, 26, 34, 42, 50, 58, 66, 74, 82};
	        int target = 18;

	        int low = 0;
	        int high = arr.length - 1;
	        int steps = 0;
	        boolean found = false;

	        while (low <= high && target >= arr[low] && target <= arr[high]) {
	            steps++;
	            
	            int pos;
	            if (low == high) {
	                pos = low;
	            } else {
	                pos = low + (int)(((double)(high - low) / (arr[high] - arr[low])) * (target - arr[low]));
	            }

	            int value = arr[pos];
	            System.out.println("Step " + steps + ": low = " + low + ", high = " + high + ", pos = " + pos + ", value = " + value);

	            if (value == target) {
	                found = true;
	                break;
	            }

	            if (value < target) {
	                low = pos + 1;
	            } else {
	                high = pos - 1;
	            }
	        }

	        System.out.println();
	        if (found) {
	            System.out.println("Target found Total steps: " + steps);
	        } else {
	            System.out.println("Target not found. Total steps: " + steps);
	        }
	    }
}
