import java.math.BigInteger;
import java.util.Random;

public class CaixaPombos {

    public static void main(String[] args) {



        int n = 18;
        StringBuilder aux = new StringBuilder();
        long[] uns = new long[n + 1];
        long[][] caixapombos = new long[n+1][n+1];
        int resto;
        int x = 0;

        for(int i = 0; i < n + 1; i++) {

            aux.append("1");
            uns[i] = Long.parseLong(aux.toString());

            resto = Math.toIntExact(uns[i] % n);
            caixapombos[resto][x++] = uns[i];




        }


        int cont = 0;
        long[] uns_temp = new long[2];

        for (long[] caixapombo : caixapombos) {
            for (long i : caixapombo) {
                if (i != 0) {
                    uns_temp[cont] = i;
                    cont++;
                    if (cont == 2){
                        break;
                    }
                }

            }
            cont = 0;
        }

        long multiplo_zero_uns = Math.abs(uns_temp[0] - uns_temp[1]);

        System.out.println(n+" * "+multiplo_zero_uns/n+" = "+multiplo_zero_uns);


    }


}
