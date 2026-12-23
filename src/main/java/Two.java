import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для хранения пары разнотипных параметров на уровне класса.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Two {

    /**
     * Получить первое обязательное строковое свойство.
     *
     * @return строковое значение
     */
    String first();

    /**
     * Получить второе обязательное целочисленное свойство.
     *
     * @return целое число
     */
    int second();
}
