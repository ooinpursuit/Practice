import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Common {

    public static int[] mergeUsingStreamsApi(int[] num1, int[] num2) {
        return Stream.of(num1, num2).flatMapToInt(Arrays::stream)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .mapToInt(Integer::intValue)
                .toArray();
    }

    public static void firstDuplicateWithStreamsApi(String string) {
        Map.Entry<Character, Long> firstDuplicate = string.toLowerCase().chars().mapToObj(i->(char) i)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() > 1)
                .findFirst()
                .orElse(new AbstractMap.SimpleEntry<>(null, null));
        System.out.println("firstDuplicate: "+firstDuplicate.getKey()+" with count:: "+firstDuplicate.getValue());
    }

    public static int reverseNumber(int n) {
        int reversed = 0;
        while(n != 0) {
            int lastDigit = n % 10;
            reversed = reversed * 10 + lastDigit;
            n /= 10;
        }
        return reversed;
    }
}
