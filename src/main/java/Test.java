public class Test {
    public static void main(String[] args) {
        int i = 1;
        int sum = 0; // 用于统计最终的结果

        while (i <= 100) { // 循环条件
            // 相当于 sum = sum + i;
            sum += i;
            i++;
        }
        System.out.println("Sum = " + sum);
    }
}
