package practice;

public class primenumber {
	public static void main(String[] args) {
		
     //int num = 28;
     
     for(int num = 2; num<=50;num++)
     {
     boolean isprime = true;
     
     for(int i = 2 ; i<=num/2 ;i++)
     {
    	 if(num%i == 0)
    	 {
    		 isprime = false;
    	 }
     }
     
     if(isprime)
     {
    	 System.out.println( +num);
    	 
     }
     }
    	 
    	 
     }

}
