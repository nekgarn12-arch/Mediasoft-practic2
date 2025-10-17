import java.util.*;

public class CarModelsExample {
    public static void main(String[] args) {
        // Создаем список с дубликатами
        List<String> carModels = new ArrayList<>(Arrays.asList(
                "Toyota Camry", "BMW X5", "Tesla Model S", "Honda Civic",
                "Toyota Camry", "Tesla Model 3", "Audi A4", "BMW X5"
        ));

        System.out.println("Исходный список: " + carModels);

        // Удаляем дубликаты через LinkedHashSet для сохранения порядка
        Set<String> uniqueModels = new LinkedHashSet<>(carModels);
        List<String> sortedModels = new ArrayList<>(uniqueModels);

        // Сортируем в обратном алфавитном порядке
        sortedModels.sort(Collections.reverseOrder());

        System.out.println("После удаления дубликатов и сортировки: " + sortedModels);

        // Заменяем Tesla на ELECTRO_CAR
        for (int i = 0; i < sortedModels.size(); i++) {
            if (sortedModels.get(i).contains("Tesla")) {
                sortedModels.set(i, "ELECTRO_CAR");
            }
        }

        System.out.println("После замены Tesla: " + sortedModels);

        // Сохраняем в Set
        Set<String> finalSet = new TreeSet<>(sortedModels);
        System.out.println("Финальный Set: " + finalSet);
    }
}