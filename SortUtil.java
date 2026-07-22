import java.util.ArrayList;

// This class sorts a list of students. This is where "Sorting" is
// demonstrated, using Bubble Sort: repeatedly compare two neighbours
// and swap them if they're in the wrong order. Time complexity O(n^2).
public class SortUtil {

    // Sorts by ID, ascending. Needed before binary search.
    public static void sortByIdAscending(ArrayList<Student> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (list.get(j).getId() > list.get(j + 1).getId()) {
                    Student temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }

    // Sorts by marks, descending (highest first). For display only.
    public static void sortByMarksDescending(ArrayList<Student> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (list.get(j).getMarks() < list.get(j + 1).getMarks()) {
                    Student temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }
}