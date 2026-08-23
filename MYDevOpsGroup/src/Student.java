public class Student {

    int studno;
    String studName;

    public void setStudName(String studName) {
        this.studName = studName;
    }

    public void setStudno(int studno) {
        this.studno = studno;
    }

    public int getStudno() {
        return studno;
    }

    public String getStudName() {
        return studName;
    }

    void learnCSE(int no,String name)
    {
        System.out.println("I belongs CSE department"+" id=" +no+" Name="+name);
    }

}
