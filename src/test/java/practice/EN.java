package practice;

public class EN {

	int length;
	int breadth;
	
	EN(int leng,int bread)
	{
		this.length = leng;
		this.breadth = bread;
	}
	
	public void getarea()
	{
		int a = length*breadth;
		System.out.print(a);
	}
	public static void main(String args[])
	{
	EN s = new EN(5,4);
	s.getarea();
	}
}
