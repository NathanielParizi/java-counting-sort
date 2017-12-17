import java.util.Arrays;

public final class CountingSort {
    public static void sort(int[] a, int maxBuckets) {
        if (maxBuckets < 1) throw new IllegalArgumentException("Expected a positive bucket budget");
        if (a.length < 2) return;
        int min = a[0];
        int max = a[0];
        for (int value : a) {
            min = Math.min(min, value);
            max = Math.max(max, value);
        }
        long range = (long) max - min + 1;
        if (range > maxBuckets) throw new IllegalArgumentException("Range exceeds bucket budget");
        int[] counts = new int[(int) range];
        for (int value : a) counts[value - min]++;
        int out = 0;
        for (int i = 0; i < counts.length; i++) {
            for (int copies = counts[i]; copies > 0; copies--) a[out++] = min + i;
        }
    }

    public static void main(String[] args) {
        int[] values = {5, -2, 4, 4, 0};
        sort(values, 256);
        System.out.println(Arrays.toString(values));
    }
}
