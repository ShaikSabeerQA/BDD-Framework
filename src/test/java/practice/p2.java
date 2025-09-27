package practice;

public class p2 {
    public static void main(String[] args) {
        int[] ar = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int max = ar[0];
        int cmax= ar[0];
        for(int i = 0; i<ar.length;i++)
        {
        	if(cmax+ar[i]>ar[i])
        	{
        		cmax = cmax+ar[i];
        		System.out.println(cmax);
        	}
        	else
        	{
        		cmax=ar[i];
        		//System.out.println(cmax);
        	}
        }
        
        
        

    }
}
