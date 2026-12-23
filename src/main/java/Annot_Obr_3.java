import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * Обработчик аннотаций @Invoke, @Default и @ToString с использованием Reflection API.
 */
public class Annot_Obr_3 {

    /**
     * Найти и автоматически вызвать все методы объекта, отмеченные аннотацией @Invoke.
     *
     * @param target экземпляр объекта для поиска и вызова методов
     * @throws IllegalArgumentException если передан объект null
     */
    public static void processInvoke(Object target) {
        if (target == null) {
            throw new IllegalArgumentException("Объект не может быть null");
        }
        Class<?> clazz = target.getClass();
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Invoke.class)) {
                try {
                    method.setAccessible(true);
                    method.invoke(target);
                } catch (Exception e) {
                    throw new RuntimeException("Ошибка при вызове метода " + method.getName(), e);
                }
            }
        }
    }

    /**
     * Считать и вывести имена классов по умолчанию из аннотации @Default на классе и его полях.
     *
     * @param clazz исследуемый класс
     * @throws IllegalArgumentException если передан класс null
     */
    public static void processDefault(Class<?> clazz) {
        if (clazz == null) {
            throw new IllegalArgumentException("Класс не может быть null");
        }
        if (clazz.isAnnotationPresent(Default.class)) {
            Default def = clazz.getAnnotation(Default.class);
            System.out.println("  Класс " + clazz.getSimpleName() + " имеет тип по умолчанию: " + def.value().getName());
        }
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Default.class)) {
                Default fieldDef = field.getAnnotation(Default.class);
                System.out.println("  Поле '" + field.getName() + "' имеет тип по умолчанию: " + fieldDef.value().getName());
            }
        }
    }

    /**
     * Сформировать строковое представление объекта с учетом аннотации @ToString на классе и полях.
     * В строку включаются поля с @ToString(Mode.YES) и неаннотированные поля; поля с Mode.NO исключаются.
     *
     * @param obj объект для преобразования в строку
     * @return строковое представление объекта
     * @throws IllegalArgumentException если передан объект null
     */
    public static String buildToString(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Объект не может быть null");
        }
        Class<?> clazz = obj.getClass();
        if (clazz.isAnnotationPresent(ToString.class) && clazz.getAnnotation(ToString.class).value() == Mode.NO) {
            return clazz.getSimpleName() + "{}";
        }

        List<String> parts = new ArrayList<>();
        for (Field field : clazz.getDeclaredFields()) {
            ToString fieldAnn = field.getAnnotation(ToString.class);
            if (fieldAnn == null || fieldAnn.value() == Mode.YES) {
                try {
                    field.setAccessible(true);
                    parts.add(field.getName() + "=" + field.get(obj));
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Нет доступа к полю " + field.getName(), e);
                }
            }
        }
        return clazz.getSimpleName() + "{" + String.join(", ", parts) + "}";
    }
}
