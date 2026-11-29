package clinica;

import java.time.LocalDate;

public class ReporteIngresos implements Reporte {

    private Clinica clinica;

    public ReporteIngresos(Clinica clinica) {
        this.clinica = clinica;
    }

    @Override
    public String getTitulo() {
        return "Ingresos por fechas";
    }

    @Override
    public String[] getColumnas() {
        return new String[]{"Fecha", "Comprobantes emitidos", "Total ingresado (S/)"};
    }

    @Override
    public Object[][] getDatos() {
        Comprobante[] comprobantes = clinica.getComprobantes();
        LocalDate[] fechas = new LocalDate[comprobantes.length];
        int[] cantidades = new int[comprobantes.length];
        double[] totales = new double[comprobantes.length];
        int n = 0;
        for (Comprobante c : comprobantes) {
            int pos = -1;
            for (int i = 0; i < n; i++) {
                if (fechas[i].equals(c.getFecha())) {
                    pos = i;
                }
            }
            if (pos == -1) {
                pos = n++;
                fechas[pos] = c.getFecha();
            }
            cantidades[pos]++;
            totales[pos] += c.getTotal();
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (fechas[j].isAfter(fechas[j + 1])) {
                    LocalDate f = fechas[j];
                    fechas[j] = fechas[j + 1];
                    fechas[j + 1] = f;
                    int c = cantidades[j];
                    cantidades[j] = cantidades[j + 1];
                    cantidades[j + 1] = c;
                    double t = totales[j];
                    totales[j] = totales[j + 1];
                    totales[j + 1] = t;
                }
            }
        }
        Object[][] filas = new Object[n + 1][3];
        int totalComprobantes = 0;
        double totalGeneral = 0;
        for (int i = 0; i < n; i++) {
            filas[i][0] = fechas[i].toString();
            filas[i][1] = cantidades[i];
            filas[i][2] = String.format("%.2f", totales[i]);
            totalComprobantes += cantidades[i];
            totalGeneral += totales[i];
        }
        filas[n][0] = "TOTAL";
        filas[n][1] = totalComprobantes;
        filas[n][2] = String.format("%.2f", totalGeneral);
        return filas;
    }
}
