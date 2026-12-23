import java.util.Arrays;

/**
 * Обработчик аннотаций @Validate, @Two и @Cache с использованием Reflection API.
 */
public class Annot_Obr_7 {

    /**
     * Извлечь и вывести список классов, указанных в аннотации @Validate.
     *
     * @param clazz проверяемый класс
     * @return массив классов из аннотации
     * @throws IllegalArgumentException если класс null, не аннотирован или массив пуст
     */
    public static Class<?>[] processValidate(Class<?> clazz) {
        if (clazz == null || !clazz.isAnnotationPresent(Validate.class)) {
            throw new IllegalArgumentException("Класс не отмечен аннотацией @Validate");
        }
        Class<?>[] classes = clazz.getAnnotation(Validate.class).value();
        if (classes.length == 0) {
            throw new IllegalArgumentException("Массив классов в @Validate не может быть пустым");
        }
        System.out.print("  Классы для валидации: ");
        for (int i = 0; i < classes.length; i++) {
            System.out.print(classes[i].getSimpleName() + (i < classes.length - 1 ? ", " : "\n"));
        }
        return classes;
    }

    /**
     * Считать и вывести строковое (first) и числовое (second) свойства аннотации @Two.
     *
     * @param clazz исследуемый класс
     * @throws IllegalArgumentException если класс не аннотирован или свойства заданы некорректно
     */
    public static void processTwo(Class<?> clazz) {
        if (clazz == null || !clazz.isAnnotationPresent(Two.class)) {
            throw new IllegalArgumentException("Класс не отмечен аннотацией @Two");
        }
        Two two = clazz.getAnnotation(Two.class);
        if (two.first().isEmpty() || two.second() < 0) {
            throw new IllegalArgumentException("Некорректные значения свойств аннотации @Two");
        }
        System.out.println("  Свойства @Two: first = \"" + two.first() + "\", second = " + two.second());
    }

    /**
     * Вывести список кешируемых областей из аннотации @Cache или сообщение об отсутствии областей.
     *
     * @param clazz исследуемый класс
     * @return массив названий кешируемых областей
     * @throws IllegalArgumentException если класс не отмечен @Cache
     */
    public static String[] processCache(Class<?> clazz) {
        if (clazz == null || !clazz.isAnnotationPresent(Cache.class)) {
            throw new IllegalArgumentException("Класс не отмечен аннотацией @Cache");
        }
        String[] areas = clazz.getAnnotation(Cache.class).value();
        if (areas.length == 0) {
            System.out.println("  Список кешируемых областей пуст.");
        } else {
            System.out.println("  Кешируемые области: " + Arrays.toString(areas));
        }
        return areas;
    }
}
