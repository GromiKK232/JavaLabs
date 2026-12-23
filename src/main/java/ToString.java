import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для управления включением класса или его отдельных полей в строковое представление.
 */
@Target({ElementType.TYPE, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ToString {

    /**
     * Получить режим отображения элемента в итоговой строке.
     *
     * @return значение перечисления Mode (по умолчанию Mode.YES)
     */
    Mode value() default Mode.YES;
}
