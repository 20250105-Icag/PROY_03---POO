package clinica;

public class ReporteServicios implements Reporte {

    private Clinica clinica;

    public ReporteServicios(Clinica clinica) {
        this.clinica = clinica;
    }

    @Override
    public String getTitulo() {
        return "Servicios más solicitados";
    }

    @Override
    public String[] getColumnas() {
        return new String[]{"Código", "Servicio", "Atenciones finalizadas"};
    }

    @Override
    public Object[][] getDatos() {
        Servicio[] servicios = clinica.getServicios();
        AtencionVeterinaria[] atenciones = clinica.getAtenciones();
        Object[][] filas = new Object[servicios.length][3];
        for (int i = 0; i < servicios.length; i++) {
            int cantidad = 0;
            for (AtencionVeterinaria a : atenciones) {
                if (a.getEstado().equals("Finalizada") && a.getCita().getServicio() == servicios[i]) {
                    cantidad++;
                }
            }
            filas[i][0] = servicios[i].getCodigo();
            filas[i][1] = servicios[i].getNombre();
            filas[i][2] = cantidad;
        }
        Reporte.ordenarDescendente(filas, 2);
        return filas;
    }
}
