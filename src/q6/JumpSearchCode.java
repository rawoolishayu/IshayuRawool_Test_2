package q6;

public class JumpSearchCode {
	public static void main(String args[]) {
		int arr[] = {2, 6, 10, 14, 18, 22, 26, 30, 34, 38, 42, 46};
		int key = 34;
		int index = jumpSearch(arr,key);
		if (index!=-1)
			System.out.println(key+" was found at array index "+index+".");
		else
			System.out.println(key+" was not found in array.");
	}
	public static int jumpSearch(int arr[], int key) {
		int jump = (int)Math.sqrt(arr.length);
		int prev = 0;
		System.out.println("Jumping to Block "+(jump/(int)Math.sqrt(arr.length)));
		while(arr[Math.min(jump, arr.length)-1]<key) {
			prev = jump;
			jump += (int)Math.sqrt(arr.length);
			System.out.println("Jumping to Block "+(jump/(int)Math.sqrt(arr.length)));
			if (prev>=arr.length) {
				return -1;
			}
		}
		while (prev<Math.min(jump, arr.length)) {
			if (arr[prev]==key) {
				System.out.println("arr["+prev+"] == "+key);
				return prev;
			}
			System.out.println("arr["+prev+"] < "+key);
			prev++;
		}
		return -1;
	}
}
