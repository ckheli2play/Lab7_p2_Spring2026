import java.util.Arrays;
/**
 * ArrayMethods is an accumulation of common and useful methods to be used on integer arrays.
 * The methods include finding the last occurence of a value in an array and returns that index position,
 * a method that returns all the indices of a value, a getter method of the array, a method that returns a copy of the original array,
 * a method that takes an array and returns an array with the elements in reverse order.
 * and a method that prints the original array.
 *
 * @author Christian King, cking@student.sdccd.edu
 * @version V1.0, 04.16.2026
 * @since 04.16.2026
 */
public class ArrayMethods
{    
    //Fields
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};
    
    //Methods
    
    /**
     * Given a value the mehtod finds the right-most index position of the value in the array.
     * @param key is an int type value to search for in the array.
     * @return is an int type value which is the right-most index number for the argument.
     */
    public int findLast(int key){
        int arrayIndex = -1;//Initialize return variable to -1, so it can be returned if the argument is not found.
        int i = myArray.length - 1;
        boolean found = false;//Creates boolean variable flag and set it to false.
        //While loop runs until argument value is found or until all elements are compared.
        while(!found && i >= 0){
            if(myArray[i] == key){
                arrayIndex = i;//Set the return variable to the index position for the found value. 
                found = true;//Set flag variable to true when the method argument is found as an element in the array.               
            }
            i -= 1;
        }               
        return arrayIndex;        
    }
    
    /**
     * Given a value the method finds all the index positions of the value in the array.
     * @param key is int type value to search for in the array.
     * @return is int[] array of the index position numbers
     * where the key is found in the array.
     */
    public int[] findAll(int key){        
        int count = 0;
        //For loop that compares the arguement to each element in the array, and counts the occurences 
        for(int i = 0; i < myArray.length; i++){
            if(myArray[i] == key){
                count += 1;                
            }
        }
        int[] found = new int[count];//Creates an array the size of the number of the occurences.
        //For loop that assigns the indices of the found values to positions in the new array.
        for(int i = 0, j = 0; i < myArray.length; i++){
            if(myArray[i] == key){
                found[j]= i;
                j += 1;
            }
        }
        return found;//Returns the newly built array.
    }
    
    /**
     * Method returns the original array.
     * @return int[] array type that is the original array.
     */
    public int[] getArray(){
        return myArray;
    }
    
    /**
     * Public method returns a copy of the original array.
     * @return int[] array type that is an exact match of the original array. 
     */
    public int[] copyArray(){        
        return Arrays.copyOf(myArray, myArray.length);        
    }
    
    /**
     * Public method takes an array and returns an array with same elements in reverse order.
     * @param inArray is int[] array type to be reversed in the order of elements.
     * @return is int[] array that has reversed ordered elements from the arguement array.  
     */
    public int[] reverseArray(int[] inArray){
        int temp;//Create variable to temparily hold one array value at a time in the for loop.
        
        //For loop has two int variables that increment and decrement respecitvely.
        //The loop only needs to iterate half the size of the array to swap all of the positions of the elements. 
        for(int i = 0, j = inArray.length-1; i < inArray.length/2; i++, j--){
            temp = inArray[j];//Assigns j position value to temp variable.
            inArray[j] = inArray[i];//Fill the j position with an value from the i position.
            inArray[i] = temp;//Fill the i postion with the value that was held by the temp variable.
        }
        return inArray;
    }
    
    /**
    prints an int array, nicely formatted
    @param inArray int array to print
    */
    public void print(int[] inArray)
    {
        System.out.print("{");
        int i;
        // print elements before the last, separated by commas
        for (i = 0; i < inArray.length - 1; i++)
            System.out.print(inArray[i] + ", ");
        // print last element. Careful here to handle length 0
        if (inArray.length > 0)
            System.out.print(inArray[i]);
            System.out.println("}");
    }
}