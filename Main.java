public class Main {
    public static void main(String[] args) {
        Circulo c1 = new Circulo(5);

        System.out.println("Objeto: " + c1);
        System.out.println("Radio: " + c1.getRadio());
        System.out.println("Área: " + c1.area());
        System.out.println("Perímetro: " + c1.perimetro());
    }
}

