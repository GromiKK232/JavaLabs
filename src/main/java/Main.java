/**
 * Главный класс программы для демонстрации работы всех 6 пользовательских аннотаций
 * и их обработчиков через Reflection API.
 */
public class Main {

    /**
     * Запустить последовательную демонстрацию заданий 1.1 – 1.6.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        System.out.println("Задание 1.1. Аннотация @Invoke (автоматический вызов методов):");
        InvokeDemo invokeDemo = new InvokeDemo();
        Annot_Obr_3.processInvoke(invokeDemo);

        System.out.println("\nЗадание 1.2. Аннотация @Default (тип по умолчанию):");
        Annot_Obr_3.processDefault(DefaultDemo.class);

        System.out.println("\nЗадание 1.3. Аннотация @ToString (строковое представление объекта):");
        PersonDemo person = new PersonDemo("Алексей", 20, "qwerty12345");
        System.out.println("  Результат: " + Annot_Obr_3.buildToString(person));

        System.out.println("\nЗадание 1.4. Аннотация @Validate (список типов для проверки):");
        Annot_Obr_7.processValidate(ValidateDemo.class);

        System.out.println("\nЗадание 1.5. Аннотация @Two (два обязательных свойства):");
        Annot_Obr_7.processTwo(TwoDemo.class);

        System.out.println("\nЗадание 1.6. Аннотация @Cache (список кешируемых областей):");
        Annot_Obr_7.processCache(CacheDemo.class);

        System.out.println("\nДемонстрация всех заданий завершена.");
    }
}
