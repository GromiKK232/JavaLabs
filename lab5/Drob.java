import java.util.Objects;

public class Drob implements DrobOper {
    private int chisl;   
    private int delitel; 

    public Drob(int chisl, int delitel) {
        obnovit_drob(chisl, delitel);
    }

    private void obnovit_drob(int chisl, int delitel) {
        if (delitel == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
        }
        if (delitel < 0) {
            this.chisl = -chisl;
            this.delitel = -delitel;
        } else {
            this.chisl = chisl;
            this.delitel = delitel;
        }
    }

    @Override
    public double get_znach() {
        System.out.println("типа считаем бубубу");
        return (double) chisl / delitel;
    }

    @Override
    public void set_chisl(int chisl) {
        this.chisl = chisl;
    }

    @Override
    public void set_delitel(int delitel) {
        obnovit_drob(this.chisl, delitel);
    }

    public int get_chisl() {
        return chisl;
    }

    public int get_delitel() {
        return delitel;
    }

    @Override
    public String toString() {
        return chisl + "/" + delitel;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Drob other = (Drob) obj;
        return chisl == other.chisl && delitel == other.delitel;
    }

    @Override
    public int hashCode() {
        return Objects.hash(chisl, delitel);
    }
}
