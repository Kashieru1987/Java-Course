import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public Main() {
    }

    public List<Integer> operation(List<Integer> nums) {
        return nums.stream()
                .map(n -> n*n  + 10)
                .filter(n -> !(n % 10 == 5 || n % 10 == 6))
                .collect(Collectors.toList());
    }

    public List<String> addStar(List<String> strings) {
        return strings.stream()
                .map(s -> s + "y")
                .filter(s -> !s.contains("yy"))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        new Main();
    }

}

