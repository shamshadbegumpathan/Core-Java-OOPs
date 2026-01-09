package polymorphism;

class Plane2{
	public void fly(){
		System.out.println("Plane  is flying...");
		
	}
}

class Cargoplane extends Plane2{
	@Override
	
	public void fly() {
		System.out.println(" Cargo plane is flying at medium heights....");
	}
}
class PassengerPlane extends Plane2{
	@Override
	public void fly(){
		System.out.println("Passeger plane fly at low heights");
		
	}
}
class FighterPlane extends Plane2{
	@Override 
	public void fly(){
		System.out.println("Fighter plane flyies at higher altitude");
	}
}


public class Plane {

	public static void main(String[] args) {
		
		Cargoplane cp= new Cargoplane();
		PassengerPlane pp= new PassengerPlane();
		FighterPlane fp= new FighterPlane();
		Plane2 ref;
		
		ref=cp;
		ref.fly();
		
		ref=pp;
		ref.fly();
		
		ref=fp;
		ref.fly();
		
		

	}

}
