public class Main9 {
    public static void main(String[] args) {

        int[] arr = {4, 5, 2, 10, 8};

        for (int i = 0; i < arr.length; i++) {

            int nge = -1;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[j] > arr[i]) {
                    nge = arr[j];
                    break;
                }
            }

            System.out.print(nge + " ");
        }
    }
}