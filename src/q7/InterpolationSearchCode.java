package q7;

public class InterpolationSearchCode {
	public static void main(String args[]) {
		int arr[] = {10, 18, 26, 34, 42, 50, 58, 66, 74, 82};
		int index = interpolationSearch(arr,0,arr.length-1,18,0);
		if (index!=-1) {
			System.out.println("Element found at array index "+index+".");
		}
		else {
			System.out.println("Element was not found in the array.");
		}
	}
	public static int interpolationSearch(int arr[], int start, int end, int key, int count) {
		count++;
		int pos;
		if (start<end&&key>=arr[start]&&key<=arr[end]) {
			pos = start + (key-arr[start])*(end-start)/(arr[end]-arr[start]);
			System.out.println("Start = "+start);
			System.out.println("End = "+end);
			System.out.println("Position = "+pos);
			System.out.println("Value = "+arr[pos]);
			if (key==arr[pos]) {
				System.out.println("Total Steps = "+count);
				return pos;
			}
			if (key>arr[pos]) {
				return interpolationSearch(arr,pos+1,end,key,count);
			}
			if (key<arr[pos]) {
				return interpolationSearch(arr,start,pos-1,key,count);
			}
		}
		return -1;
	}
}
