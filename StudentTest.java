package aitu;


public class StudentTest {
    static void main() {
        Student[] students = new Student[3];
        students[0] = new Student("Alikhan", "Bek");
        students[1] = new Student("Akbota", "Nur");
        students[2] = new Student("Dana","Almas");

        Random rand=new Random();

        for(Student s:students){
            for(int i=0;i<5;i++){
                s.addGrade(2.0+rand.nextDouble()*2.0);
            }
        }

        for(Student s:students){
            System.out.println(
                    s.getId()+" "+s.getFullName()+" "+s.getEmail()+" "+String.format("%.2f",s.getGpa())
            )
        }
    }
}
