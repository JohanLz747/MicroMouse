package pe.utp.micromouse.student;

public final class StudentShellSortResults {

    private StudentShellSortResults() {
    }

    public static void sortBySteps(int[] values) {

        int n = values.length;

        // Separación inicial
        for (int gap = n / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < n; i++) {

                int temp = values[i];
                int j = i;

                while (j >= gap && values[j - gap] > temp) {
                    values[j] = values[j - gap];
                    j -= gap;
                }

                values[j] = temp;
            }
        }
    }
}