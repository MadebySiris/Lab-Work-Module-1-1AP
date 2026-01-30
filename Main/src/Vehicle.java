public class Vehicle {

    Integer numberofWheels;
    String color;
    float engineSize;
    String fuelType;

    public Vehicle(Integer numberofWheels, String color, float engineSize, String fuelType) {
        this.numberofWheels = numberofWheels;
        this.color = color;
        this.engineSize = engineSize;
        this.fuelType = fuelType;
    }

    public Vehicle(){

    }

    public String getColor() {
        return this.color;
    }
    public Integer getnumberofWheels() {
        return this.numberofWheels;

    }

    public float getEngineSize(){
        return this.engineSize;
    }

    public String getFuelType(){
        return this.fuelType;
    }

    public void setNumberofWheels(Integer numberofWheels){
        this.numberofWheels = numberofWheels;
    }

    public void setColor(String Color){
        this.color = color;
    }

    public void setEngineSize(float engineSize){
        this.engineSize = engineSize;
    }

    public void setFuelType(String fuelType){
        this.fuelType = fuelType;
    }

}


