package practice;

public class palindrome {

	
	public static void main(String[] args) {
		
		int num = 123;
		int orgnum = num;
		int rev = 0;
		while(num> 0)
		{
			rev = rev*10+num%10;
			num = num/10;
			
		}
		if(orgnum == rev)
		{
			System.out.println("palindrome number");
		}
		else
		{
			System.out.println("not an palindrome");
		}
	}
}
