import java.util.ArrayList;
import java.util.Collections;

public class ArrayListTasks {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        System.out.println("1. Початковий список: " + colors);

        System.out.println("2. Ітерація по елементах:");
        for (String color : colors) {
            System.out.println("   - " + color);
        }

        colors.add(0, "White");
        System.out.println("3. Після вставки на першу позицію: " + colors);

        String element = colors.get(2);
        System.out.println("4. Елемент з індексом 2: " + element);

        colors.set(1, "Orange");
        System.out.println("5. Після оновлення елемента з індексом 1: " + colors);

        colors.remove(2);
        System.out.println("6. Після видалення третього елемента: " + colors);

        String target = "Blue";
        boolean isFound = colors.contains(target);
        int foundIndex = colors.indexOf(target);
        System.out.println("7. Пошук \"" + target + "\": знайдено = " + isFound + ", індекс = " + foundIndex);

        Collections.sort(colors);
        System.out.println("8. Після сортування: " + colors);

        @SuppressWarnings("unchecked")
        ArrayList<String> copiedColors = (ArrayList<String>) colors.clone();
        System.out.println("9. Скопійований список: " + copiedColors);

        Collections.reverse(colors);
        System.out.println("10. Після реверсу: " + colors);

        boolean areEqual = colors.equals(copiedColors);
        System.out.println("11. Чи рівні colors і copiedColors: " + areEqual);

        colors.clear();
        System.out.println("12. Після очищення: " + colors);

        System.out.println("13. Чи порожній colors: " + colors.isEmpty());
        System.out.println("    Чи порожній copiedColors: " + copiedColors.isEmpty());

        copiedColors.ensureCapacity(20);
        System.out.println("14. Місткість copiedColors збільшено до мінімум 20 (size = " + copiedColors.size() + ")");

        copiedColors.trimToSize();
        System.out.println("15. Місткість обрізано до поточного розміру (size = " + copiedColors.size() + ")");
    }
}