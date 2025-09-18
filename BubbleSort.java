import java.util.Arrays;
public class BubbleSort{

    static void bubbleSort(int array[]){
        int size = array.length;

        for(int i = 0; i <(size -1); i++){
            //check if swapping occurs
            boolean swapped = false ;

            //loop to compare adjecent elements

            for(int j = 0; j<(size-1);j++){

                if(array[j]>array[j + 1]){

                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;

                    swapped = true;
                }
            }
    // shows sorting in each iteration 
    System.out.println("\n After iteration"+ (i+1) + "" + Arrays.toString(array));        
    // checking boolean         
    if(!swapped)
    break;        

        }
    }

public static void main(String[] args) {
    int[] data ={87 , 6 , 3 , 11 , 2 , 0 , 9 ,18 , 23};

    //call method 

   

    System.out.println("Not sorted Array :");
    System.out.print( Arrays.toString(data));

    BubbleSort.bubbleSort(data);

    System.out.println("\n Sorted Array : ");
    System.out.print(Arrays.toString(data));

    
}    

}