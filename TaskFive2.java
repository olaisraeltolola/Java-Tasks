public class TaskFive2 {
	public static void main(String[] args){

		for(int counter = 1; counter <= 10; counter++){
			if (counter % 4 == 0) {
				for (int index = 1; index <= 5; index++) {
					System.out.print(counter);
				}
			}
		}
		System.out.print(" ");
	}
}