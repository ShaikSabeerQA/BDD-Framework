package practices;

public class person {
	
	String name;
	int age;
	
	public String getname()
	{
		return name;
	}

	public void setname(String name)
	{
		this.name = name;
		
	}
	
	public int getage()
	{
		return age;
	}
	
	
	public void setage(int age)
	{
		this.age = age;
	}
	public static void main(String[] args) {
		person p = new person();
		p.setage(10);
		p.setname("sabeer");
		System.out.println(p.getage());
		System.out.println(p.getname());
	}
}
