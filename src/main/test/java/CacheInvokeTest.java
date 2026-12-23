import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульные тесты для проверки совместной работы аннотаций @Cache и @Invoke
 * на одном классе (Задание 2, тест №7).
 */
public class CacheInvokeTest {

    /**
     * Вспомогательный класс с непустой аннотацией @Cache и методом, отмеченным @Invoke.
     */
    @Cache({"users", "orders"})
    static class ActiveCacheService {
        boolean executed = false;
        Map<String, Object> cacheStorage = new HashMap<>();

        /**
         * Загрузить данные и сохранить их в кеш, если указаны кешируемые области.
         */
        @Invoke
        public void loadData() {
            executed = true;
            String[] areas = this.getClass().getAnnotation(Cache.class).value();
            if (areas.length > 0) {
                for (String area : areas) {
                    cacheStorage.put(area, "cached_data_for_" + area);
                }
            }
        }
    }

    /**
     * Вспомогательный класс с пустым массивом в аннотации @Cache и методом @Invoke.
     */
    @Cache
    static class EmptyCacheService {
        boolean executed = false;
        Map<String, Object> cacheStorage = new HashMap<>();

        /**
         * Выполнить метод без кеширования, так как список областей пуст.
         */
        @Invoke
        public void loadData() {
            executed = true;
            String[] areas = this.getClass().getAnnotation(Cache.class).value();
            if (areas.length > 0) {
                for (String area : areas) {
                    cacheStorage.put(area, "cached_data_for_" + area);
                }
            }
        }
    }

    /**
     * Проверить чтение массива ["users", "orders"] из @Cache, автоматический вызов
     * метода с @Invoke и заполнение фиктивного кеша.
     */
    @Test
    public void testCacheAndInvokeTogetherWhenCacheNotEmpty() {
        ActiveCacheService service = new ActiveCacheService();

        assertTrue(service.getClass().isAnnotationPresent(Cache.class));
        String[] areas = service.getClass().getAnnotation(Cache.class).value();
        assertArrayEquals(new String[]{"users", "orders"}, areas);

        Annot_Obr_3.processInvoke(service);

        assertTrue(service.executed, "Метод с @Invoke должен быть выполнен");
        assertEquals(2, service.cacheStorage.size(), "Данные должны добавиться в фиктивный кеш");
        assertTrue(service.cacheStorage.containsKey("users"));
        assertTrue(service.cacheStorage.containsKey("orders"));
    }

    /**
     * Проверить, что при пустом массиве @Cache метод @Invoke выполняется,
     * но данные в фиктивный кеш не добавляются.
     */
    @Test
    public void testCacheNotActivatedWhenArrayIsEmpty() {
        EmptyCacheService service = new EmptyCacheService();

        String[] areas = service.getClass().getAnnotation(Cache.class).value();
        assertEquals(0, areas.length);

        Annot_Obr_3.processInvoke(service);

        assertTrue(service.executed, "Метод с @Invoke должен выполниться даже при пустом @Cache");
        assertTrue(service.cacheStorage.isEmpty(), "При пустом массиве @Cache кеширование не должно производиться");
    }
}
