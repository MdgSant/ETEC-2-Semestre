public class Equacao {
    int a;
    int b;
    int c;
    int delta;

    void calcDelta() {
        delta = (b * b) - 4 * a * c;
        System.out.println(delta);
    }

    String raiz() {
        if (delta < 0) {
            return("Não existe raiz real!");
        } else if (delta == 0) {
            return("Exite uma raiz real: " + delta);
        }
        else {
            return "Existem duas raizes reais!";
        }
    }

    void calcfinal() {
        if (delta == 0) {
            int fim;
            fim = -b/(2*a);
        }
        else if(delta > 0){
            double raiz;
            raiz = Math.sqrt(delta);

            double fimpositivo = (-b + raiz) / (2*a);
            double fimnegativo = (-b - raiz) / (2*a);

            System.out.println("O resultado final é: " + fimnegativo + " ou " + fimpositivo);
        }
    }
}
