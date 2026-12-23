import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для проверки формирования строкового представления объекта
 * на основе аннотации @ToString (Задание 2, тест №1).
 */
public class ToStringTest {

    /**
     * Проверить включение полей с @ToString(Mode.YES), неаннотированных полей
     * и исключение полей с @ToString(Mode.NO).
     */
    @Test
    public void testBuildToStringFiltersFieldsCorrectly() {
        PersonDemo person = new PersonDemo("Иван", 25, "topSecret99");
        String result = Annot_Obr_3.buildToString(person);

        assertTrue(result.contains("name=Иван"), "Поле с @ToString(Mode.YES) должно отображаться");
        assertTrue(result.contains("age=25"), "Неаннотированное поле должно отображаться");
        assertFalse(result.contains("secretPassword"), "Имя поля с @ToString(Mode.NO) не должно попадать в вывод");
        assertFalse(result.contains("topSecret99"), "Значение поля с @ToString(Mode.NO) не должно попадать в вывод");
    }

    /**
     * Проверить выброс исключения при передаче null в обработчик.
     */
    @Test
    public void testBuildToStringThrowsOnNull() {
        assertThrows(IllegalArgumentException.class, () -> Annot_Obr_3.buildToString(null));
    }
}
