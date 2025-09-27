package practice;

public class Dog implements Animal, Vech{
	 public void barking()
	 {
		 System.out.println("Dog is barking");
	 }
	 public void bike()
	 {
		 System.out.println(" i am driving bike");
	 }
	 public static void main(String[] args) {
		Animal d = new Dog();
		d.barking();
		Vech b = new Dog();
		b.bike();
		
	}

}


