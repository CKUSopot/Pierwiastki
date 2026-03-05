import java.util.Scanner;
/**
 * 3. Wzorując się na przykładzie1, napisz program Pierwiastki, który poprosi użytkownika
 * o wpisanie kolejno parametrów równania kwadratowego a, b i c a następnie obliczy
 * deltę ze wzoru:
 * delta = b * b – 4 * a * c;
 * i jeżeli:
 * • delta jest ujemna wypisze: "Brak pierwiastków równania kwadratowego".
 * • delta jest równa 0 obliczy x = (-b)/(2 * a); a następnie wypisze: "Istnieje
 * jeden pierwiastek równania kwadratowego " + x.
 * • delta>0 obliczy:
 *  x1 = (-b – √delta)/(2 * a);
 *  x2 = (-b + √delta)/(2 * a);
 * następnie wypisze:
 *  "x1 = " + x1;
 *  "x2 = " + x2;
 * Za pomocą komentarza wieloliniowego skomentuj działanie programu tuż przed nazwą
 * klasy określającą nazwę pliku. Za pomocą komentarza jednoliniowego opisz działanie
 * instrukcji warunkowej.
 */
public class Pierwiastki {
    public static void main(String[] args) {
        System.out.println("delta = b * b – 4 * a * c");
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Wpiś paramet \"a\" równania kwadratowego:");
        float aparam = scanner.nextFloat();
        System.out.printf("Wpiś paramet \"b\" równania kwadratowego:");
        float bparam = scanner.nextFloat();
        System.out.printf("Wpiś paramet \"c\" równania kwadratowego:");
        float cparam = scanner.nextFloat();
        float delta = bparam * bparam - 4 * aparam * cparam;
        System.out.println("Delta jest: " + delta);
        if(delta > 0) {
            double x1 = (- bparam - Math.sqrt(delta))/(2 * aparam);
            double x2 = (- bparam + Math.sqrt(delta))/(2 * aparam);
            System.out.println("X1=" + x1);
            System.out.println("X2=" + x2);
        }
        else if (delta < 0)
            System.out.printf("Delta jest ujemna. Brak pierwiastków równania kwadratowego.", delta);
        else {
            float x = (- bparam) / (2 * aparam);
            System.out.printf("Istnieje jeden pierwiastek równania kwadratowego %.2f", x);
        }
    }
}