package main.humans;

public class GrandParent {
    private boolean hasPowers;
    public GrandParent(){
        hasPowers= false;
        System.out.println("This is from grandParent");
    }
    private String name;
    private int age;

    public boolean isHasPowers() {
        return hasPowers;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
