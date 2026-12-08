class Search{
    public static void main(String[] args) {
        int[] arr={10,20,30,80,60,50,70};
        int search=80;
        int found=-1;
        for(int i=0;i<arr.length;i++){
            if (arr[i]==search) {
                found=i;
                break;
            }
        }
        if (found!=-1) {
            System.out.println("element found at index:"+found);

        }else{
            System.out.println("element not found....!");
        }
    }
}