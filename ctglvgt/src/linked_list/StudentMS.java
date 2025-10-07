package linked_list;

public class StudentMS {
    private Linkedlist<Student> list;

    public StudentMS() {
        this.list = new Linkedlist<>();
    }

    public void addStudent(Student student) {
        this.list.addLast(student);
    }

    public void printList() {
        this.list.traverse();
    }

    public boolean findStudent(Student student) {
        return list.findItem(student);
    }

    public boolean update(Student student) {
        Node<Student> tmp = list.getHead();
        while (tmp != null) {
            Student st = tmp.getData();
            if (st.getId().equals(student.getId())) {
                st.setFullName(student.getFullName());
                st.setAge(student.getAge());
                st.setGpa(student.getGpa());
                return true;
            }
            tmp = tmp.getNext();
        }
        return false;
    }

    public void remove(Student student) {
        this.list.remove(student);
    }

    public int countStudent(String fullName) {
        int count = 0;
        Node<Student> tmp = list.getHead();
        while (tmp != null) {
            Student st = tmp.getData();
            if (st.getFullName().equals(fullName)) {
                count++;
            }
            tmp = tmp.getNext();
        }
        return count;
    }
}