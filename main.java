class student{
    private int studentid;
    private String studentname;
    private double marks;

    student(int id , String name , double marks){
        studentid = id;
        studentname = name;
        marks = marks;
    }
    public int getstudentid(){
        return studentid;
    }
    public String getstudentname(){
        return studentname;
    }
    public double getmarks(){
        return marks;
    }
    public void setstudentid(int id){
        studentid=id;
    }
    public void setstudentname(String name){
        studentname=name;
    }
    public void setmarks(double marks){
        marks=marks;
    }
    void displayDetails(){
        System.out.println("studentid :"+ studentid);
        System.out.println("studentName : "+studentname);
        System.out.println("marks :" +marks);
    }
}
public class main{
    public static void main(String[] args) {
        student s = new student(1,"teja",90);
        s.displayDetails();
    }
}