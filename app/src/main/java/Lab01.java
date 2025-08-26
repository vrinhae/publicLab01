//@name [TODO: put your name] valarie trinh
//@date and version [TODO: date and version] 8/26 version 21
//CS245 Lab 1: Find the Missing Number
import java.util.Arrays;
class Lab01{
    //method to find the missing number in unsorted array
    //@param int array of given numbers
    //@returns int missing number
    public int findMissingNum(int[] nums){
        //[TODO] your solution to the find the missing number
        int sum, temp;
        //sum including missing value
        for(int i = 0; i < nums.length + 1; i++){
            sum += i;
        }
        
        //find sum of array to find missing value
        for(int i = 0; i < nums.length; i++){
            temp += nums[i];
        }

        return sum - temp;
    }
    
    public static void main(String[] args){
    //test your code here
        System.out.println(findMissingNumb(int[0, 1, 2, 4]);
    }
    
}
