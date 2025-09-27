package practice;

public class Emp {
	
private String name;
private	int rollnumber;

	public String getname()
	{
		return name;
		
	}
	
	public void setname(String name)
	{
		this.name = name;
		
	}
	public void setroll(int rollnumber)
	{
		this.rollnumber = rollnumber;
	}
	
	public int getrollnumber()
	{
		return rollnumber;
	}
	public static void main(String[] args) {
		
		Emp n = new Emp();
		n.setname("sabeer");
		n.setroll(32);
		System.out.println(n.getname()+ " "+n.getrollnumber());
		
	}

}
