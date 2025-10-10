import java.util.Comparator;

public class MargemComparator implements Comparator<Produto> {

    @Override
    public int compare(Produto p1, Produto p2) {
        return Double.compare(p1.getMargin(), p2.getMargin());
    }

}