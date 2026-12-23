/**
 * Демонстрационный класс с перечнем кешируемых областей через аннотацию @Cache.
 */
@Cache({"users", "orders", "products"})
public class CacheDemo {
    private int id;
}
