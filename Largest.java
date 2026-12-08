public class Largest {
    public static void main(String[] args) {
        int[] arr={10,20,406,06,40};
        int largest=arr[0];
        for(int i=1;i<arr.length;i++){
            if (arr[i]>largest) {
                largest=arr[i];
            }
        }
            System.out.println("largest:"+largest);
        }
    
}
