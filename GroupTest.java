package aitu;

public class GroupTest {
    static void main(){
        Group g=new Group("SE-2531");

        Students s1=new Student("Dana","A");
        s1.addGrade(4);
        s1.addGrade(4);

        Student s2=new Student("Madi","D");
        s2.addGrade(3);

        g.addStudent(s1);
        g.addStudent(s2);

        System.out.println(g);
        g.printHallOfFame();
    }
}
