import java.util.Arrays;
import java.util.List;

class LambdaExpressions {
    public static void main(String[] args) {

        // 1. Tạo danh sách số nguyên
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9,10);

        // 2. In các số chẵn (Lambda)
        System.out.println("Các số chẵn:");
        numbers.forEach(n -> {
            if (n % 2 == 0) {
                System.out.print(n + " ");
            }
        });

        // 3. Tính tổng (Lambda + stream)
        int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);

        System.out.println("\nTổng các số: " + sum);
    }
}