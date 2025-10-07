package linked_list;

public class Test {
    public static void main(String[] args) {
        StudentMS sms = new StudentMS();

        Student s1 = new Student("MS01", "Tran Thi A", 18, 9.8f);
        Student s2 = new Student("MS02", "Nguyen Van B", 22, 8.2f);
        Student s3 = new Student("MS03", "Nguyen Thi C", 24, 7.2f);
        Student s4 = new Student("MS04", "Tran Van D", 25, 7.5f);

        sms.addStudent(s1);
        sms.addStudent(s2);
        sms.addStudent(s3);
        sms.addStudent(s4);

        // Kiểm tra in danh sách
        sms.printList();

        // Thêm sinh viên mới
        Student s7 = new Student("MS07", "Tran Van X1", 22, 7.0f);
        sms.addStudent(s7);

        // Test đếm sinh viên
        System.out.println("So SV ten 'Tran Van X1' = " + sms.countStudent("Tran Van X1"));

        // Test xóa
        sms.remove(s3);
        sms.printList();
    }
}