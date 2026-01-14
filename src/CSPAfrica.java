import java.util.*;

class GrafoAfrica {
    int v;
    Map<String, List<String>> adj;

    public GrafoAfrica(String[] paises) {
        this.v = paises.length;
        adj = new HashMap<>();
        for (String pais : paises) {
            adj.put(pais, new ArrayList<>());
        }
    } //GrafoAfrica

    public void conectar(String p1, String p2) {
        adj.get(p1).add(p2);
        adj.get(p2).add(p1);
    } // conectar
} // GrafoAfrica

public class CSPAfrica {
    private static Map<String, Integer> coloresAsignados = new HashMap<>();
    private static final int[] COLORES = {1, 2, 3}; 

    public static void main(String[] args) {
        String[] paises = {"Argelia", "Libia", "Mali", "Niger", "Chad"};
        GrafoAfrica mapa = new GrafoAfrica(paises);

        mapa.conectar("Argelia", "Libia");
        mapa.conectar("Argelia", "Mali");
        mapa.conectar("Argelia", "Niger");
        mapa.conectar("Libia", "Niger");
        mapa.conectar("Libia", "Chad");
        mapa.conectar("Mali", "Niger");
        mapa.conectar("Niger", "Chad");

        if (resolver(0, paises, mapa)) {
            System.out.println("Solución CSP encontrada (Representación numérica):");
            coloresAsignados.forEach((pais, color) -> 
                System.out.println( pais + " color " + color));
        } else {
            System.out.println("No se encontró solución con " + COLORES.length + " colores.");
        }
    } //main

    private static boolean resolver(int indice, String[] paises, GrafoAfrica grafo) {
        if (indice == paises.length) return true;

        String paisActual = paises[indice];

        for (int color : COLORES) {
            if (esSeguro(paisActual, color, grafo)) {
                coloresAsignados.put(paisActual, color);

                if (resolver(indice + 1, paises, grafo)) return true;

                coloresAsignados.remove(paisActual); // Backtracking
            }
        }
        return false;
    } //resolver

    private static boolean esSeguro(String pais, int color, GrafoAfrica grafo) {
        for (String vecino : grafo.adj.get(pais)) {
            if (coloresAsignados.containsKey(vecino) && coloresAsignados.get(vecino) == color) {
                return false;
            }
        }
        return true;
    } //esSeguro
} //CSPAfrica