public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = new int[]{10,45,12,78,122};
        int target = 12;
        for(int i = 0; i < arr.length; i++){
            if(target==arr[i]){
                System.out.println("Element found at "+i+"th position.");
            }
        }
    }
}
