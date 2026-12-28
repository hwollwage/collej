public class Case4 {
    public static void main(String[] args) {
        char letter = 'A';
        int max = 15; // huruf 0 adalah huruf ke 15 (batas huruf sampai o)

        int rows = 0;
        int totalLetters = 0;

        while (totalLetters < max) {
            rows++;
            totalLetters += rows;
        }

        totalLetters = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < rows - i - 1; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j <= i; j++) {
                if (totalLetters < max) {
                    System.out.print(letter + " ");
                    letter++;
                    totalLetters++;
                }
            }

            System.out.println();
        }
    }
}
