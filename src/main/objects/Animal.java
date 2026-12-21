package main.objects;

public class Animal {

    private String name;

    private String age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public void eat(){
        System.out.println("This Animal will eat food");
    }

    public void makeSound(){
        System.out.println("....!!!!.....");
    }
}
