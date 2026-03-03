package logicaloperator;

public class Assignment {
	public static void main(String[] args) {
		int i = 5;
		i++; 
		--i; 
		System.out.println(i++); // 5
		i++; 
		System.out.println(i % 20); // 7
		--i; 
		System.out.println(i += 6); // 12
		i++; 
		int b = i + 5; // 
		System.out.println(i++); // 13
		--i; 
		i %= 30; 
		System.out.println(i++); // 13
		++i; 
		System.out.println(i + 2);// 17

		System.out.println("______________________________");
		System.out.println(i);// 15
	}

}
