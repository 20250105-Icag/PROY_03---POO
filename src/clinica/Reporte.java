package clinica;

public interface Reporte {

    String getTitulo();

    String[] getColumnas();

    Object[][] getDatos();

    static void ordenarDescendente(Object[][] filas, int columna) {
        for (int i = 0; i < filas.length - 1; i++) {
            for (int j = 0; j < filas.length - 1 - i; j++) {
                if (((Number) filas[j][columna]).doubleValue() < ((Number) filas[j + 1][columna]).doubleValue()) {
                    Object[] aux = filas[j];
                    filas[j] = filas[j + 1];
                    filas[j + 1] = aux;
                }
            }
        }
    }
}
