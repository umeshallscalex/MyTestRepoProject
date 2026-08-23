//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Student s=new Student();
    s.learnCSE(10,"Aishwarya");

    Car c=new Car();
    c.drive();
    c.engineModelOp();

    c=new AltoCar();
    c.engineModelOp();

    System.out.println("Colour "+c.color);
    c.setLogo("MyLogo");
    System.out.println(c.getLogo());

    Calculator c1=new Calculator();
    c1.add(4,5);
    c1.add(4,6,8);
    AltoCar alto=new AltoCar();

}
