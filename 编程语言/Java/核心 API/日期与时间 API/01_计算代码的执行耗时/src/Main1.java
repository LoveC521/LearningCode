public class Main1 {
    public static void main(String[] args) {
        System.out.println("使用 System.currentTimeMillis() 方法测量代码耗时");
        long start = System.currentTimeMillis();
        long sum = 0;
        for(long i = 1; i < 100_000; i++) {
            sum += i * i;
        }
        System.out.printf("1 到 100000 的平方和: %d\n", sum);
        long end = System.currentTimeMillis();
        System.out.printf("以上代码的耗时为: %d 毫秒\n", end - start);
    }
}