import java.util.*;

class Car implements Comparable<Car> {
    private String VIN;
    private String model;
    private String manufacturer;
    private int releaseYear;
    private int mileage;
    private double price;

    public Car(String VIN, String model, String manufacturer, int releaseYear, int mileage, double price) {
        this.VIN = VIN;
        this.model = model;
        this.manufacturer = manufacturer;
        this.releaseYear = releaseYear;
        this.mileage = mileage;
        this.price = price;
    }

    // Геттеры
    public String getVIN() { return VIN; }
    public String getModel() { return model; }
    public String getManufacturer() { return manufacturer; }
    public int getReleaseYear() { return releaseYear; }
    public int getMileage() { return mileage; }
    public double getPrice() { return price; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(VIN, car.VIN);
    }

    @Override
    public int hashCode() {
        return Objects.hash(VIN);
    }

    @Override
    public int compareTo(Car other) {
        // Сортировка от новых к старым
        return Integer.compare(other.releaseYear, this.releaseYear);
    }

    @Override
    public String toString() {
        return String.format("Car{VIN='%s', model='%s', year=%d, price=%.2f}",
                VIN, model, releaseYear, price);
    }
}

public class CarEqualsHashCodeExample {
    public static void main(String[] args) {
        Set<Car> carSet = new HashSet<>();

        // Создаем машины, включая дубликаты по VIN
        Car car1 = new Car("VIN001", "Camry", "Toyota", 2020, 45000, 25000);
        Car car2 = new Car("VIN002", "X5", "BMW", 2022, 15000, 55000);
        Car car3 = new Car("VIN001", "Corolla", "Toyota", 2018, 60000, 18000); // Дубликат VIN
        Car car4 = new Car("VIN003", "Civic", "Honda", 2021, 30000, 22000);

        // Добавляем в HashSet
        System.out.println("Добавление машин в HashSet:");
        System.out.println("car1 добавлен: " + carSet.add(car1));
        System.out.println("car2 добавлен: " + carSet.add(car2));
        System.out.println("car3 добавлен: " + carSet.add(car3)); // Должен вернуть false
        System.out.println("car4 добавлен: " + carSet.add(car4));

        System.out.println("\nМашины в HashSet: " + carSet.size());
        carSet.forEach(System.out::println);

        // Демонстрация сортировки
        List<Car> carList = new ArrayList<>(carSet);
        Collections.sort(carList);
        System.out.println("\nОтсортированные по году (новые сначала):");
        carList.forEach(System.out::println);
    }
}