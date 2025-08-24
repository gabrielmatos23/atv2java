    public class Calculadora {

    public int soma(int a, int b) {
        return a + b;
    }

    public double soma(double a, double b) {
        return a + b;
    }

    public int soma(int a, int b, int c) {
        return a + b + c;
    }
}

public class Main {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        int resultado1 = calc.soma(5, 10);
        double resultado2 = calc.soma(3.5, 2.7);
        int resultado3 = calc.soma(1, 2, 3);

        System.out.println("Soma de 2 inteiros: " + resultado1);
        System.out.println("Soma de 2 doubles: " + resultado2);
        System.out.println("Soma de 3 inteiros: " + resultado3);
    }
}

