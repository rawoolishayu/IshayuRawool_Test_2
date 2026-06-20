package q8;

public class RadixSortCode {
    public static void main(String[] args) {
        int[] array = {120, 45, 9, 632, 78, 211};
        System.out.println("Radix Sort:-");
        radixSort(array);
        System.out.println("Sorted Array:");
        printArray(array);
    }
    static void printArray(int[] arr) {
        for (int i = 0;i<arr.length;i++)
        	System.out.print(arr[i] + " ");
        System.out.println();
    }
    static void radixSort(int[] arr) {
        int max = arr[0];
        int pass = 0;
        for (int num = 0;num<arr.length;num++) {
            if (arr[num]>max)
            	max = arr[num];
        }
        for (int place = 1; max / place > 0; place *= 10) {
        	pass++;
            System.out.println("Pass "+pass+":");
        	countingSortByDigit(arr, place);
            printArray(arr);
        }
    }
    static void countingSortByDigit(int[] arr, int place) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];
        for(int i=0;i<n;i++){
            int digit = (arr[i]/place) % 10;
            count[digit]++;
        }
        for (int i = 1; i < 10; i++) {
            count[i] += count[i-1];
        }
        for (int i = n-1;i>=0;i--){
            int digit = (arr[i]/place) % 10;
            output[count[digit]-1] = arr[i];
            count[digit]--;
        }
        for (int i =0;i<n;i++){
            arr[i] = output[i];
        }
    }
}
