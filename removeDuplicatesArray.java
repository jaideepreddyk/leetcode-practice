import java.util.Scanner;

public class removeDuplicatesArray {  
    
    public static int removeDupes(int[] nums, int val){
        int k = 0;
        int back_pointer = nums.length - 1;

        for(int i=0; i<=back_pointer;i++){
            if(nums[i]==val){
                while(nums[back_pointer]==val && back_pointer>i) {
                    back_pointer--;
                }
                nums[i] = nums[back_pointer];
                back_pointer = back_pointer - 1;
            }
            k++;
        }
        return k;
    }



    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
    }
}
