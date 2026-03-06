import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class lec1 {


        static List<List<Integer>> subsetDuplicate(int[] arr) {

            Arrays.sort(arr); // sort array so duplicates come together

            List<List<Integer>> outer = new ArrayList<>();
            outer.add(new ArrayList<>());

            int start = 0;
            int end = 0;

            for (int i = 0; i < arr.length; i++) {

                start = 0;

                if (i > 0 && arr[i] == arr[i - 1]) {
                    start = end + 1;
                }

                end = outer.size() - 1;
                int n = outer.size();

                for (int j = start; j < n; j++) {

                    List<Integer> internal = new ArrayList<>(outer.get(j));
                    internal.add(arr[i]);
                    outer.add(internal);
                }
            }

            return outer;
        }

        // ⭐ main method to run program
        public static void main(String[] args) {

            int[] arr = {1, 2, 2};

            List<List<Integer>> result = subsetDuplicate(arr);

            System.out.println(result);
        }
    }

