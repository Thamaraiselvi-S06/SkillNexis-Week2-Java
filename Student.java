public class Student{
    String name;
    double marks;
    int rollno;
    void display()
    {
        System.out.println("Student details:");
        System.out.println("Name:"+name);
        System.out.println("Marks:"+marks);
        System.out.println("Rollno:"+rollno);


    }
    public static void main(String args[]){
        Student s1=new Student();
        s1.name="Thamarai";
        s1.marks=514;
        s1.rollno=91;
        s1.display();

    }



}