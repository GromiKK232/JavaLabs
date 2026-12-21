import java.util.ArrayList;
import java.util.List;

public class SpisokSliyanie {
    private List<Integer> spisok_l1;
    private List<Integer> spisok_l2;

    public SpisokSliyanie(List<Integer> spisok_l1, List<Integer> spisok_l2) {
        if (spisok_l1 == null || spisok_l2 == null) {
            throw new IllegalArgumentException("Нельзя null");
        }
        proverit_poryadok(spisok_l1, "L1");
        proverit_poryadok(spisok_l2, "L2");

        this.spisok_l1 = new ArrayList<>(spisok_l1);
        this.spisok_l2 = new ArrayList<>(spisok_l2);
    }

    private void proverit_poryadok(List<Integer> spisok, String nazvanie) {
        for (int i = 1; i < spisok.size(); i++) {
            if (spisok.get(i) < spisok.get(i - 1)) {
                throw new IllegalArgumentException("Список " + nazvanie + " не упорядочен по возрастанию");
            }
        }
    }

    public void vstavit_v_l1() {
        int index_l1 = 0;

        for (Integer elem_l2 : spisok_l2) {
            while (index_l1 < spisok_l1.size() && spisok_l1.get(index_l1) <= elem_l2) {
                index_l1++;
            }
            spisok_l1.add(index_l1, elem_l2);
            index_l1++;
        }
    }

    public List<Integer> get_spisok_l1() {
        return spisok_l1;
    }

    public List<Integer> get_spisok_l2() {
        return spisok_l2;
    }

    @Override
    public String toString() {
        return "L1 = " + spisok_l1 + ", L2 = " + spisok_l2;
    }
}
