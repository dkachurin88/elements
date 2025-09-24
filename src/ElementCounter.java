import java.util.Map;
import java.util.HashMap;

public class ElementCounter {
    public static void main(String[] args) {
        System.out.println("Программа запущена успешно!");
        String[] fruits = {"apple", "banana", "apple", "orange", "banana", "apple"};
        Map<String, Integer> result = countElements(fruits);
        System.out.println("Результат подсчета: " + result);
    }

    public static <T> Map<T, Integer> countElements(T[] array) {
        Map<T, Integer> resultMap = new HashMap<>();
        for (T element : array) {
            if (resultMap.containsKey(element)) {
                int currentCount = resultMap.get(element);
                resultMap.put(element, currentCount + 1);
            } else {
                resultMap.put(element, 1);
            }
        }

        return resultMap;
    }
}
