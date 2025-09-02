import java.util.Scanner;

public class cine {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println(" Bienvenido al Festival de Cine :) ");
        System.out.println(" Cuantas Peliculas participan??? ");
        int Npeliculas = entrada.nextInt();

        if(Npeliculas < 1) Npeliculas = 1;
        if(Npeliculas > 1000) Npeliculas = 1000;

        System.out.println(" A cuantas personas va a entrevistar??? ");
        int Npersonas = entrada.nextInt();

        if(Npersonas < 1) Npersonas = 1;
        if(Npersonas > 1000) Npersonas = 1000;

        entrada.nextLine();

        String[] peliculas = new String[Npeliculas];
        int[] codPeliculas = new int[Npeliculas];
        int[] totPeliculas = new int[Npeliculas];
        int[] punPeliculas = new int[Npeliculas];

        int[] identi = new int[Npersonas];
        int[][] votos = new int[Npersonas][Npeliculas];

        System.out.println(" Ingrese el titulo de sus " + Npeliculas + " peliculas ");
        for(int j = 0; j < Npeliculas; j++) {
            System.out.println(" Pelicula " + (j+1) + ":  ");
            peliculas[j] = entrada.nextLine();
            if (peliculas[j].equals(""))peliculas[j] = "Peiculas" + (j+1);
            codPeliculas[j] = j+1;
        }

        boolean salir = false;
        boolean registroVotos = false;

        while (!salir) {
            System.out.println(" MENU DE PELICULAS :) ");
            System.out.println(" 1_Registrar Votos ");
            System.out.println(" 2_Calcular total de puntos de cada Pelicula ");
            System.out.println(" 3_Calcular promedios por Pelicula ");
            System.out.println(" 4_Ver puntuacion de cada Pelicula ");
            System.out.println(" 5_Ver promedio de cada Pelicula ");
            System.out.println(" 6_Mostrar pelicula Mas y Menos Votada ");
            System.out.println(" 7_Ordenar Peliculas");
            System.out.println(" 8_Grafica de reporte de Votos ");
            System.out.println(" 9_Puntuacion de peliculas con asteriscos ");
            System.out.println(" 10_Salir del Programa");
            int opcion = entrada.nextInt();
            entrada.nextLine();

            if(opcion == 1) {
                System.out.println(" Registro de Votos :) ");
                for (int i = 0; i < Npersonas; i++ ) {
                    //System.out.print(" Por favor ingrese la Identificacion del Votante " + (i+1), ":  ");
                  //// entrada.nextLine();

                }

            }




        } 

    }

}