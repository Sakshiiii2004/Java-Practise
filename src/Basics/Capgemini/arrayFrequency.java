package Basics.Capgemini;
import java.util.Arrays;
public class arrayFrequency {
    public static void countFrequency(int[] arr){
        Arrays.sort(arr);
        int n = arr.length;
        int count = 1;
        for(int i = 1; i < n; i++){
            if(arr[i] == arr[i-1]){
                count++;
            }
            else{
                System.out.println(arr[i-1] +" occurs "+count+" times");
                count = 1;
            }
        }
        System.out.println(arr[n-1] +" occurs "+count+" times");
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,2,3,1};
        countFrequency(arr);
    }
}
