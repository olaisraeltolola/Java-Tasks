public class NumberSwapInAnArray{
	public static int[] numberSwap(int[] array){
		for (int arrayRow = 0; arrayRow < array.length; arrayRow++) {
			
			int temporary = array[arrayRow];
			
			array[arrayRow] = array[arrayRow + 1];
			
			array[arrayRow + 1] = temporary;
		}
	return array;
	}
}