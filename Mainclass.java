import mypackage.Addition;

public class Mainclass {
    public static void main(String[] args) {
        Addition addition = new Addition();
        int result = addition.add(10, 20);
        System.out.println("The sum of two numbers is: " + result);
    }
}