package clinica;

public class ReporteVeterinarios implements Reporte {

    private Clinica clinica;

    public ReporteVeterinarios(Clinica clinica) {
        this.clinica = clinica;
    }

    @Override
    public String getTitulo() {
        return "Atenciones por veterinario";
    }

    @Override
    public String[] getColumnas() {
        return new String[]{"DNI", "Veterinario", "Atenciones realizadas"};
    }

    @Override
    public Object[][] getDatos() {
        Empleado[] empleados = clinica.getEmpleados();
        AtencionVeterinaria[] atenciones = clinica.getAtenciones();
        int n = 0;
        for (Empleado e : empleados) {
            if (e instanceof Veterinario) {
                n++;
            }
        }
        Object[][] filas = new Object[n][3];
        int k = 0;
        for (Empleado e : empleados) {
            if (e instanceof Veterinario) {
                int cantidad = 0;
                for (AtencionVeterinaria a : atenciones) {
                    if (a.getEstado().equals("Finalizada") && a.getCita().getVeterinario() == e) {
                        cantidad++;
                    }
                }
                filas[k][0] = e.getDni();
                filas[k][1] = e.getNombreCompleto();
                filas[k][2] = cantidad;
                k++;
            }
        }
        Reporte.ordenarDescendente(filas, 2);
        return filas;
    }
}
