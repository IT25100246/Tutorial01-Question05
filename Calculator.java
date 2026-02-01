public class Calculator {
	public static void main(String[] args) {
		Calculator cal = new Calculator();
		// 1st Expression
		int part1 = cal.multiply(3, 4);
		int part2 = cal.multiply(5, 7);
		int part3 = cal.add(part1, part2);
		int final1 = cal.square(part3);
		System.out.println("Expression 1 Answer: " + final1);
		
		
		// 2nd Expression
		int sum1 = cal.add(4, 7);
		int sum2 = cal.add(8, 3);
		int square1 = cal.square(sum1);
		int square2 = cal.square(sum2);
		int final2 = cal.add(square1, square2);
		System.out.println("Expression 2 Answer: " + final2);
	}
	
	public int add(int a, int b) {
		return a + b;
	}
	
	public int multiply(int a, int b) {
		return a * b;
	}
	
	public int square(int a) {
		return a * a;
	}
}