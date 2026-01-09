public class singlearr1 {
    public static void main(String[] args) {
       int arr[] =  new int [5];
       arr[0] = 1 ; 
       arr[1] = 2 ;
       arr[2] = 4 ;
       arr[3] = 4 ;
       arr[4] = 3; 


       int first = 0 ,  second  =-1 ;  
       for(int i= 0 ; i<5; i++){
           if(arr[i]> first){
            second = first ; 
            first = arr[i]; 
           }else if (arr[i]!= first && arr[i]>second){
            second = arr[i] ; 
           }
        } 
        System.out.println(second); 
    }
}
