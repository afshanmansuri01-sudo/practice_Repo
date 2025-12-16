package pactise_programNEWONE;

 class animal {

	void sound() {
		System.out.println("animal sounds");
		
	}}
	 class dog extends animal 
	 {
		 @Override
		 void sound()
		 {
			 System.out.println("dog barks");
		 }	 }
	   class Driver 
	 {
		 public static void main(String [] arg) {
		 animal a= new dog();
		 a.sound();
		 System.out.println("love animal");
		 }
		 
	 }
	 

