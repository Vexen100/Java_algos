import java.util.List;

public class KnapsackResult {
    public final long maxValue;
    public final List<Integer> selectedItem;

    public KnapsackResult(long maxValue, List<Integer> selectedItem) {
        this.maxValue = maxValue;
        this.selectedItem = selectedItem;
    }
}
