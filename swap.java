class swap{
    
    public static void main(String[] args) {
        int arr[] =  new int [5];
        arr[0] = 1 ; 
        arr[1] = 2 ;
        arr[2] = 3 ;
        arr[3] = 4 ;
        arr[4] = 5; 
         
      for(int  it : arr){
            System.out.println("array "+ it);
        }
        System.out.println();

        for(int i=1 ; i<5 ; i++){
            int temp  = arr[i];
            arr[i] = arr[i-1];
            arr[i-1] = temp ; 
        }
        for(int  it : arr){
            System.out.println("swap array "+ it);
        }
          
    }
}
