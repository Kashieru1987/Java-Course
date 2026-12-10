import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public Main() {
    }

    public List<Integer> operation(List<Integer> nums) {
        return nums.stream()
                .map(n -> n % 10)
                .collect(Collectors.toList());
    }

    public List<String> addStar(List<String> strings) {
        return strings.stream()
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        new Main();
    }

}

