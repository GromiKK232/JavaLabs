import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для указания списка типов, подлежащих проверке (валидации).
 * Применяется к классам или другим аннотациям.
 */
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Validate {

    /**
     * Получить массив классов для проверки.
     *
     * @return массив объектов Class
     */
    Class<?>[] value();
}
