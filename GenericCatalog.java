import java.util.ArrayList;
import java.util.List;

public class GenericCatalog<T> {
    private List<T> catalog;

    public GenericCatalog() {
        catalog = new ArrayList<>();
    }

    public void addItem(T item) {
        catalog.add(item);
    }

    public boolean removeItem(T item) {
        return catalog.remove(item);
    }

    public void displayCatalog() {
        for (T item : catalog) {
            System.out.println(item);
        }
    }

    public List<T> getCatalog() {
        return catalog;
    }
}
