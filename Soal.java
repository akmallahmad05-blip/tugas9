public class Soal {

    // 1. Luas dan keliling persegi panjang
    static double luas(double p, double l) { return p * l; }
    static double keliling(double p, double l) { return 2 * (p + l); }

    // 2. Konversi suhu dari Celcius
    static double fahrenheit(double c) { return c * 9 / 5 + 32; }
    static double kelvin(double c) { return c + 273.15; }
    static double reamur(double c) { return c * 4 / 5; }

    public static void main(String[] args) {
        System.out.println("=== 1. Persegi Panjang ===");
        System.out.println("Luas     = " + luas(8, 5));
        System.out.println("Keliling = " + keliling(8, 5));

        System.out.println("\n=== 2. Konversi Suhu ===");
        double c = 100;
        System.out.println(c + " C = " + fahrenheit(c) + " F");
        System.out.println(c + " C = " + kelvin(c) + " K");
        System.out.println(c + " C = " + reamur(c) + " R");
    }
}