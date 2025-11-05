public class main {
        public static void main(String[] args) {

            int start = -15;
            int end = -10;

            int sumOdd = sumOdd(start, end);
            System.out.println(sumOdd);
        }

        public static boolean isOdd(int number) {
            if (number < 0) {
                return false;
            } else return number % 2 != 0;
        }

        public static int sumOdd(int start, int end){
            int sum = 0;
            if (end >= start && start > 0 && end > 0) {
                for (int i = start; i <= end; i++) {
                    if (isOdd(i)){
                        sum += i;
                    }
                }
                return sum;
            }
            return -1;
        }
    }
