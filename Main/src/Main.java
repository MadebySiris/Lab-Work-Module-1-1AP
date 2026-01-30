//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    Vehicle Vehicle1 = new Vehicle(8, "Red", 16, "premium");
    Car Car1 = new Car(4, "Red", 16, "regular", "nissian");
    Car1.honk();
    Car1.displayinfo();

    }

}