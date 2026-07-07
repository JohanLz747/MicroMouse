package pe.utp.micromouse.student;

/** Ordena los resultados por número de pasos usando Quick Sort. */
public final class StudentQuickSortResults {

    private StudentQuickSortResults() {
    }

    public static void sortBySteps(int[] values) {
        if (values == null || values.length <= 1) {
            return;
        }
        quickSort(values, 0, values.length - 1);
    }

    private static void quickSort(int[] values, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(values, low, high);

            quickSort(values, low, pivotIndex - 1);
            quickSort(values, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] values, int low, int high) {

        int pivot = values[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (values[j] <= pivot) {
                i++;

                int temp = values[i];
                values[i] = values[j];
                values[j] = temp;
            }
        }

        int temp = values[i + 1];
        values[i + 1] = values[high];
        values[high] = temp;

        return i + 1;
    }
}