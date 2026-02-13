public class Lab8_3_1 {
    public static void main(String[] args) {

        Student[] students = new Student[10];

        
        for (int i = 0; i < 10; i++) {
            System.out.println("\nStudent #" + (i + 1));
            students[i] = new Student();
            students[i].readData();
            students[i].findTotal();
            students[i].computeGrade();
        }

        
        System.out.println("\n===== Grade Report =====");
        for (int i = 0; i < 10; i++) {
            students[i].showReport();
        }
    }
}
