package practice;

public class Fre {
	public static void main(String[] args) {
		String num = "automation";
		int[] freq = new int[256];
		for(int i = 0;i<num.length();i++)
		{
			char ch = num.charAt(i);
			freq[ch]++;
		}
		for(int i = 0;i<256;i++)
		{
			if(freq[i]>0)
			{
		System.out.println((char)i+ "=" +freq[i]);		
			}
				
			
			
		}
		
			
	
	}

}
