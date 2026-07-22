import java.util.ArrayList;
import java.util.HashMap;

// This class stores all the students and has methods to add, remove,
// and search them. This is where "ArrayList" and "HashMap" are demonstrated.
public class StudentManagementSystem {

    // ArrayList: like an array, but it can grow/shrink automatically.
    ArrayList<Student> studentList = new ArrayList<Student>();

    // HashMap: stores id -> Student, so we can find a student by id very fast
    // (O(1) - same speed no matter how many students there are), instead of
    // checking every student one by one.
    HashMap<Integer, Student> studentMap = new HashMap<Integer, Student>();

    // ---------- ADD ----------
    public void addStudent(Student s) {
        if (studentMap.containsKey(s.getId())) {
            throw new IllegalArgumentException("A student with this ID already exists.");
        }
        studentList.add(s);
        studentMap.put(s.getId(), s);
    }

    // ---------- REMOVE ----------
    public void removeStudent(int id) {
        Student s = studentMap.get(id);
        if (s == null) {
            throw new IllegalArgumentException("No student found with this ID.");
        }
        studentList.remove(s);
        studentMap.remove(id);
    }

    // ---------- SEARCH using HashMap (fast, O(1)) ----------
    public Student searchByHashMap(int id) {
        Student s = studentMap.get(id);
        if (s == null) {
            throw new IllegalArgumentException("No student found with this ID.");
        }
        return s;
    }

    // ---------- SEARCH using Binary Search (O(log n)) ----------
    public Student searchByBinarySearch(int id) {
        ArrayList<Student> sortedList = new ArrayList<Student>(studentList);
        SortUtil.sortByIdAscending(sortedList);
        return SearchUtil.binarySearchById(sortedList, id);
    }

    // ---------- GET ALL, sorted by marks ----------
    public ArrayList<Student> getSortedByMarks() {
        ArrayList<Student> copy = new ArrayList<Student>(studentList);
        SortUtil.sortByMarksDescending(copy);
        return copy;
    }

    // ---------- GET ALL, original order ----------
    public ArrayList<Student> getAllStudents() {
        return studentList;
    }
}
