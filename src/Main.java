import model.Car;
import service.CarRentalSystem;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Car car1 = new Car("CAR001", "Toyota", "Camry", 55.0);
    Car car2 = new Car("CAR002", "Honda", "Civic", 48.0);
    Car car3 = new Car("CAR003", "Hyundai", "Tucson", 65.0);
    Car car4 = new Car("CAR004", "Ford", "Escape", 60.0);
    Car car5 = new Car("CAR005", "Kia", "K5", 52.0);
    Car car6 = new Car("CAR006", "Mazda", "CX-5", 68.0);
    Car car7 = new Car("CAR007", "Nissan", "Altima", 50.0);
    CarRentalSystem carRentalSystem = new CarRentalSystem();
    carRentalSystem.addCar(car1);
    carRentalSystem.addCar(car2);
    carRentalSystem.addCar(car3);
    carRentalSystem.addCar(car4);
    carRentalSystem.addCar(car5);
    carRentalSystem.addCar(car6);
    carRentalSystem.addCar(car7);
    carRentalSystem.menu();
}
