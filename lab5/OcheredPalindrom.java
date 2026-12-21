import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class OcheredPalindrom<T> {
    private List<T> ishodnyi_spisok;
    private Queue<T> ochered;

    public OcheredPalindrom(List<T> ishodnyi_spisok) {
        if (ishodnyi_spisok == null || ishodnyi_spisok.isEmpty()) {
            throw new IllegalArgumentException("Исходный список не может быть null или пустым");
        }
        this.ishodnyi_spisok = new ArrayList<>(ishodnyi_spisok);
        this.ochered = new ArrayDeque<>();
    }

    public Queue<T> postroit_ochered() {
        ochered.clear();

        for (int i = 0; i < ishodnyi_spisok.size(); i++) {
            ochered.offer(ishodnyi_spisok.get(i));
        }

        for (int i = ishodnyi_spisok.size() - 1; i >= 0; i--) {
            ochered.offer(ishodnyi_spisok.get(i));
        }

        return ochered;
    }

    public Queue<T> get_ochered() {
        return ochered;
    }

    public List<T> get_ishodnyi_spisok() {
        return ishodnyi_spisok;
    }

    @Override
    public String toString() {
        return "Список: " + ishodnyi_spisok + " -> Очередь: " + ochered;
    }
}
