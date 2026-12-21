import java.util.Objects;

public class DrobCache implements DrobOper {
    private final DrobOper orig_drob;
    private Double cache_znach;         

    public DrobCache(DrobOper orig_drob) {
        if (orig_drob == null) {
            throw new IllegalArgumentException("Нельзя null");
        }
        this.orig_drob = orig_drob;
        this.cache_znach = null;
    }

    @Override
    public double get_znach() {
        if (cache_znach == null) {
            cache_znach = orig_drob.get_znach();
        }
        return cache_znach;
    }

    @Override
    public void set_chisl(int chisl) {
        orig_drob.set_chisl(chisl);
        cache_znach = null; 
    }

    @Override
    public void set_delitel(int delitel) {
        orig_drob.set_delitel(delitel);
        cache_znach = null; 
    }

    @Override
    public String toString() {
        return orig_drob.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        DrobCache other = (DrobCache) obj;
        return Objects.equals(orig_drob, other.orig_drob);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orig_drob);
    }
}
