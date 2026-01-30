public class Car extends Vehicle{
    String brand;

    public Car(Integer numberofWheels, String color, float engineSize, String fuelType, String brand) {
        super(numberofWheels, color, engineSize, fuelType);
        this.brand = brand;

    }

    public Car(){

    }


    public void honk(){
        System.out.println("Honk, honk!" );
    }

    public void displayinfo(){
        System.out.println("This is the number of Wheels: " + numberofWheels);
        System.out.println("This is the brand of the car: " + brand);
        System.out.println("This is the color of car: " + color);
        System.out.println("This is the fuel type for the car: " + fuelType);
        System.out.println("This is the engine size of the car : " + engineSize);
    }

}