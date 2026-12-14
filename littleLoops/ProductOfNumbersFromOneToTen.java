package littleLoops;
public class ProductOfNumbersFromOneToTen{

	public static void main(String[] args){

int product = 1;

for (int counter = 1; counter <= 10; counter++){
product *= counter;
}
System.out.println(product);

}
}