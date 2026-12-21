package main.oop.polymorphism;

/**
 * Polymorphism means one name can have different forms.
 * Compile-time polymorphism happens when the compiler chooses which overloaded
 * method to use before the program runs.
 */
public class CompileTimePoly {


    public static void main(String[] args) {
        Calculator cal = new Calculator();
        System.out.println(cal.add(2,3));       // Selects add(int, int): two int arguments.
        System.out.println(cal.add(2,3, 3));    // Selects add(int, int, int): three int arguments.
        System.out.println(cal.add(2.5,3.6));   // Selects add(double, double): two double arguments.
    }
}

/**
 * The overloaded {@code add} methods share a name but have different parameter
 * lists. Their return types do not determine which overload is selected.
 */
class Calculator{
    int add(int a, int b) {
        return a+b;
    }
    int add(int a, int b, int c){
        return a+b+c;
    }
    double add(double a, double b){
        return a+b;
    }
}
