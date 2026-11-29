package clinica;

public class ReporteClientesFrecuentes implements Reporte {

    private Clinica clinica;

    public ReporteClientesFrecuentes(Clinica clinica) {
        this.clinica = clinica;
    }

    @Override
    public String getTitulo() {
        return "Ranking de clientes frecuentes";
    }

    @Override
    public String[] getColumnas() {
        return new String[]{"Puesto", "DNI", "Cliente", "Atenciones finalizadas", "Categoría"};
    }

    @Override
    public Object[][] getDatos() {
        Cliente[] clientes = clinica.getClientes();
        Object[][] filas = new Object[clientes.length][5];
        for (int i = 0; i < clientes.length; i++) {
            filas[i][0] = 0;
            filas[i][1] = clientes[i].getDni();
            filas[i][2] = clientes[i].getNombreCompleto();
            filas[i][3] = clientes[i].getAtencionesFinalizadas();
            filas[i][4] = clientes[i].getCategoria();
        }
        Reporte.ordenarDescendente(filas, 3);
        for (int i = 0; i < filas.length; i++) {
            filas[i][0] = i + 1;
        }
        return filas;
    }
}
