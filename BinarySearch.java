public class BinarySearch{
    public static void main(String[] args){
       int[] arr = new int[]{10,20,30,40,50};
        int target = 20;
        int low = 0;
        int high = arr.length-1;

        for(int i = 0 ; i < arr.length; i++){
            int mid = low +(high-low)/2;
            if(target==arr[mid]){
                System.out.println("Element found at "+i+"th position");
                break;

            }else if(arr[mid]<target){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
    }
}