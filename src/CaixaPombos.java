import java.math.BigInteger;
import java.util.Random;

public class CaixaPombos {

    public static void main(String[] args) {



        int n = 6;
        StringBuilder aux = new StringBuilder("");
        int[] uns = new int[n + 1];
        int[][] caixapombos = new int[n + 1][n + 1];
        int resto;
        int x = 0;

        for(int i = 0; i < n + 1; i++) {

            aux.append("1");
            uns[i] = Integer.parseInt(aux.toString());

            resto = uns[i] % n;
            caixapombos[resto][x++] = uns[i];




        }


        int cont = 0;
        int[] uns_temp = new int[2];

        for (int[] caixapombo : caixapombos) {
            for (int i : caixapombo) {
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

        int multiplo_zero_uns = Math.abs(uns_temp[0] - uns_temp[1]);

        System.out.println(n+" * "+multiplo_zero_uns/n+" = "+multiplo_zero_uns);


    }


}
