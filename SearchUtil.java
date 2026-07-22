import java.util.ArrayList;

// This class does binary search. This is where "Binary Search" is
// demonstrated. IMPORTANT: the list must already be sorted by ID
// (use SortUtil.sortByIdAscending first).
public class SearchUtil {

    // Time complexity: O(log n) - each step cuts the remaining list in half.
    public static Student binarySearchById(ArrayList<Student> sortedList, int id) {
        int low = 0;
        int high = sortedList.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int midId = sortedList.get(mid).getId();

            if (midId == id) {
                return sortedList.get(mid);
            } else if (midId < id) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null; // not found
    }
}