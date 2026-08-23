public class Car extends Vehicle{

    int model;
    int size;
    private String logo="MyLogo";

    void engineModelOp()
    {
        System.out.println("I am car of type Vehicle");
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }
}
