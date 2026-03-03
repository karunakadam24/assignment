package logicaloperator;

public class Assignment1 {
	public static void main(String[] args) {
		int i = 10;
		i++; 
		--i; 
		System.out.println(i++); //10
		i++; 
		System.out.println(i % 20); // 12
		--i; 
		System.out.println(i += 6); // 17
		i++; 
		int b = i + 5; 
		System.out.println(i++); // 18
		--i; 
		i %= 30; 
		System.out.println(i++); // 18
		++i; 
		System.out.println(i + 2);// 22
		
	}
}
