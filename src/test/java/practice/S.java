package practice;

public class S {
	public static void main(String[] args) {
		
		String s = "praveen belong to hydrabad";
		
		String[] words = s.split(" ");
		
		for(String word : words)
		{
		
		for(int i = word.length()-1;i>=0;i--)
		{
			System.out.print(word.charAt(i));
		}
		System.out.print(" ");
		}
	}

}
