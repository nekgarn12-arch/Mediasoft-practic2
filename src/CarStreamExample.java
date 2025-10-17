import java.util.*;
import java.util.stream.Collectors;

public class CarStreamExample {
    public static void main(String[] args) {
        // Создаем список машин
        List<Car> cars = Arrays.asList(
                new Car("VIN001", "Camry", "Toyota", 2020, 45000, 25000),
                new Car("VIN002", "X5", "BMW", 2022, 15000, 55000),
                new Car("VIN003", "Civic", "Honda", 2021, 30000, 22000),
                new Car("VIN004", "Model S", "Tesla", 2023, 10000, 75000),
                new Car("VIN005", "A4", "Audi", 2019, 60000, 35000),
                new Car("VIN006", "Rio", "Kia", 2020, 55000, 15000),
                new Car("VIN007", "Model 3", "Tesla", 2022, 20000, 45000)
        );

        // 1. Фильтрация по пробегу < 50,000 км
        System.out.println("Машины с пробегом < 50,000 км:");
        cars.stream()
                .filter(car -> car.getMileage() < 50000)
                .forEach(car -> System.out.println(car.getModel() + " - " + car.getMileage() + " км"));

        // 2. Сортировка по цене (по убыванию) и топ-3 самые дорогие
        System.out.println("\nТоп-3 самые дорогие машины:");
        cars.stream()
                .sorted((c1, c2) -> Double.compare(c2.getPrice(), c1.getPrice()))
                .limit(3)
                .forEach(car -> System.out.println(car.getModel() + " - $" + car.getPrice()));

        // 3. Средний пробег всех машин
        double averageMileage = cars.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0);
        System.out.println("\nСредний пробег всех машин: " + String.format("%.2f", averageMileage) + " км");

        // 4. Группировка по производителю
        Map<String, List<Car>> carsByManufacturer = cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));

        System.out.println("\nМашины по производителям:");
        carsByManufacturer.forEach((manufacturer, carList) -> {
            System.out.println(manufacturer + ": " +
                    carList.stream()
                            .map(Car::getModel)
                            .collect(Collectors.joining(", ")));
        });
    }
}