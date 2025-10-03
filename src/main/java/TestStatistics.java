public class TestStatistics {
    public static void main(String[] args) {
        int[] scores = {85, 92, 76, 88, 95, 67, 80, 90, 73, 84};

        double average = getAverage(scores);
        int highScore = getHighScore(scores);
        int lowScore = getLowScore(scores);
        double median = getMedian(scores);

        System.out.println("Average: " + average);
        System.out.println("High Score: " + highScore);
        System.out.println("Low Score: " + lowScore);
        System.out.println("Median: " + median);
        System.out.println("Difference between average and median: " + (average - median));
    }

    public static double getAverage(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return (double) sum / arr.length;
    }

    public static int getHighScore(int[] arr) {
        int high = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > high) {
                high = arr[i];
            }
        }
        return high;
    }

    public static int getLowScore(int[] arr) {
        int low = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < low) {
                low = arr[i];
            }
        }
        return low;
    }

    public static double getMedian(int[] arr) {
        java.util.Arrays.sort(arr);
        int n = arr.length;
        if (n % 2 == 0) {
            return (arr[n / 2 - 1] + arr[n / 2]) / 2.0;
        } else {
            return arr[n / 2];
        }
    }
}
