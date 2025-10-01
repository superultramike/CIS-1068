public class CarMain {
	public static void main(String[] args) {
	    //Car(String make, String model, int year, double MPG, double milesDriven, double fuelCapacity, double fuelRemaining)
	    Car testA = new Car("testA", "S", 2021, 20, 100, 100, 100); // creates a new Car object
        testA.drive(100); // drives the Car 5 miles
        testA.fillTank(1); // put in a gallon of gas
        System.out.println(testA.getFuelRemaining()); // prints the amount of fuel left
        
        
	    
// 		Car oldJunker = new Car("Ford", "Pinto", 1972, 17.5, 132480, 12, 8); // creates a new Car object
//         oldJunker.drive(5); // drives the Car 5 miles
//         oldJunker.fillTank(1); // put in a gallon of gas
//         System.out.println(oldJunker.getFuelRemaining()); // prints the amount of fuel left
//         System.out.println(oldJunker); // prints the attributes of the car to the screen
		
// 		System.out.println("------------");
// 		oldJunker.fillTank(10); //10+8>12 
		
// 		System.out.println(oldJunker);
		    
// 		oldJunker.fillTank(1); //8+1 = 9 < 12 return 9 
// 		System.out.println(oldJunker);
		
// 		Car Cars[]; 
// 		Cars = new Car[3];
// 		Cars[0] = oldJunker ; 
// 		Car car1 = new Car("KIA", "Pinto", 2020, 17.5, 25, 12, 8);
// 		Cars[1] = car1;
// 		System.out.println(	Cars[1] );
	}
	
}
