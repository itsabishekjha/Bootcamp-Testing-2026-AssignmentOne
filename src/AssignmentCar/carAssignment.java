package AssignmentCar;

class Car {
	String model;
	String driver;
	
	Car(String model, String driver) {
		this.model = model;
		this.driver = driver;
	}
	void start() {
		System.out.println("Car Started.");
	}
	
	void seatbelt() {
		System.out.println("Seatbelt Fastened.");
	}

	void clutch() {
        System.out.println("Clutch pressed.");
    }

    void gear() {
        System.out.println("Gear Initialised.");
    }
    void accelerate () {
        System.out.println("Accelerating...");
    }
    void brake() {
        System.out.println("Brake Pressed.");
    }
    void stop() {
        System.out.println("Car Stopped.");
    }

    void driverInfo() {
        System.out.println("Driver: " + driver);
    }
    void carCredentials() {
        System.out.println("Car Model: " + model);
    }


}
public class carAssignment {

	public static void main(String[] args) {
		
		Car myCar = new Car("Brezza", "Abhishek");
	
		myCar.driverInfo();
		myCar.carCredentials();
		myCar.seatbelt();
		myCar.start();
		myCar.clutch();
        myCar.gear();
        myCar.accelerate();
        myCar.brake();
        myCar.stop();

	}

}
