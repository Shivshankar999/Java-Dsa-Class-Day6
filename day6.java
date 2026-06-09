
public class day6 {
    static int findLargest(int[] arr){

        // method 1
        // int n=arr.length;
        // Arrays.sort(arr);
        // return arr[n-1];
        
        // method 2
        int n = arr.length;

        int maxi = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > maxi) {
                maxi = arr[i];
            }
        }

        return maxi;
    }
    public static void main(String[] args) {
        int[] arr={24,78,90,13,30};
        System.out.println(findLargest(arr));
    }
}
