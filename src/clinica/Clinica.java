package clinica;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;

public class Clinica {

    public static final double IGV = 0.18;
    public static final LocalTime APERTURA = LocalTime.of(8, 0);
    public static final LocalTime CIERRE = LocalTime.of(18, 0);
    private static final int MAX = 200;

    private Empleado[] empleados = new Empleado[MAX];
    private int nEmpleados;
    private Cliente[] clientes = new Cliente[MAX];
    private int nClientes;
    private Mascota[] mascotas = new Mascota[MAX];
    private int nMascotas;
    private Servicio[] servicios = new Servicio[MAX];
    private int nServicios;
    private Medicamento[] medicamentos = new Medicamento[MAX];
    private int nMedicamentos;
    private Cita[] citas = new Cita[MAX];
    private int nCitas;
    private AtencionVeterinaria[] atenciones = new AtencionVeterinaria[MAX];
    private int nAtenciones;
    private Comprobante[] comprobantes = new Comprobante[MAX];
    private int nComprobantes;
    private int correlativoCita = 1;
    private int correlativoBoleta = 1;
    private int correlativoFactura = 1;

    public Clinica() {
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        empleados[nEmpleados++] = new Administrador("10000001", "Ana", "Torres", "admin", "admin123");
        empleados[nEmpleados++] = new Recepcionista("10000002", "Luis", "Pérez", "recep", "recep123");
        empleados[nEmpleados++] = new Veterinario("10000003", "María", "Salas", "vet", "vet123");
        empleados[nEmpleados++] = new Veterinario("10000004", "Carlos", "Rojas", "vet2", "vet123");
        servicios[nServicios++] = new Servicio("S01", "Consulta médica", 50, 30);
        servicios[nServicios++] = new Servicio("S02", "Vacunación", 40, 20);
        servicios[nServicios++] = new Servicio("S03", "Baño", 30, 45);
        servicios[nServicios++] = new Servicio("S04", "Peluquería", 45, 60);
        servicios[nServicios++] = new Servicio("S05", "Hospitalización", 120, 120);
        servicios[nServicios++] = new Servicio("S06", "Cirugía menor", 250, 90);
        medicamentos[nMedicamentos++] = new Medicamento("M01", "Amoxicilina", 50, 8.50, LocalDate.of(2027, 12, 31));
        medicamentos[nMedicamentos++] = new Medicamento("M02", "Antiparasitario", 30, 12.00, LocalDate.of(2027, 6, 30));
        medicamentos[nMedicamentos++] = new Medicamento("M03", "Vacuna antirrábica", 20, 25.00, LocalDate.of(2027, 3, 31));
        medicamentos[nMedicamentos++] = new Medicamento("M04", "Ibuprofeno veterinario", 10, 6.00, LocalDate.of(2024, 1, 31));
        clientes[nClientes++] = new Cliente("20000001", "Rosa", "Vela", "987654321", "rosa@correo.com", "Jr. Lima 123, Tarapoto");
        mascotas[nMascotas++] = new Perro("P001", "20000001", "Firulais", "Mestizo", "Macho", LocalDate.of(2020, 5, 10), 12, "Activa");
        mascotas[nMascotas++] = new Gato("G001", "20000001", "Michi", "Siamés", "Hembra", LocalDate.of(2021, 3, 2), 4.5, "Activa");
        mascotas[nMascotas++] = new Ave("A001", "20000001", "Lorito", "Loro", "Macho", LocalDate.of(2022, 8, 15), 0.4, "Activa");
    }

    public static LocalDate leerFecha(String texto, String campo) throws Exception {
        try {
            return LocalDate.parse(texto.trim());
        } catch (Exception e) {
            throw new Exception(campo + " inválida. Use el formato AAAA-MM-DD (ejemplo 2026-12-15)");
        }
    }

    public static LocalTime leerHora(String texto) throws Exception {
        try {
            return LocalTime.parse(texto.trim());
        } catch (Exception e) {
            throw new Exception("Hora inválida. Use el formato HH:MM (ejemplo 09:30)");
        }
    }

    public static double leerDecimal(String texto, String campo) throws Exception {
        try {
            return Double.parseDouble(texto.trim());
        } catch (Exception e) {
            throw new Exception(campo + " debe ser un número");
        }
    }

    public static int leerEntero(String texto, String campo) throws Exception {
        try {
            return Integer.parseInt(texto.trim());
        } catch (Exception e) {
            throw new Exception(campo + " debe ser un número entero");
        }
    }

    private void obligatorio(String valor, String campo) throws Exception {
        if (valor == null || valor.trim().isEmpty()) {
            throw new Exception("El campo " + campo + " es obligatorio");
        }
    }

    private void validarPersona(String dni, String nombres, String apellidos) throws Exception {
        obligatorio(dni, "DNI");
        if (!dni.matches("\\d{8}")) {
            throw new Exception("El DNI debe tener 8 dígitos");
        }
        obligatorio(nombres, "Nombres");
        obligatorio(apellidos, "Apellidos");
    }

    public Empleado[] getEmpleados() {
        return Arrays.copyOf(empleados, nEmpleados);
    }

    public Cliente[] getClientes() {
        return Arrays.copyOf(clientes, nClientes);
    }

    public Mascota[] getMascotas() {
        return Arrays.copyOf(mascotas, nMascotas);
    }

    public Servicio[] getServicios() {
        return Arrays.copyOf(servicios, nServicios);
    }

    public Medicamento[] getMedicamentos() {
        return Arrays.copyOf(medicamentos, nMedicamentos);
    }

    public Cita[] getCitas() {
        return Arrays.copyOf(citas, nCitas);
    }

    public AtencionVeterinaria[] getAtenciones() {
        return Arrays.copyOf(atenciones, nAtenciones);
    }

    public Comprobante[] getComprobantes() {
        return Arrays.copyOf(comprobantes, nComprobantes);
    }

    public Empleado autenticar(String usuario, String contrasena) {
        for (int i = 0; i < nEmpleados; i++) {
            if (empleados[i].getUsuario().equals(usuario) && empleados[i].getContrasena().equals(contrasena)) {
                return empleados[i];
            }
        }
        return null;
    }

    public Empleado buscarEmpleado(String dni) {
        for (int i = 0; i < nEmpleados; i++) {
            if (empleados[i].getDni().equals(dni)) {
                return empleados[i];
            }
        }
        return null;
    }

    public void agregarEmpleado(Empleado e) throws Exception {
        validarPersona(e.getDni(), e.getNombres(), e.getApellidos());
        obligatorio(e.getUsuario(), "Usuario");
        obligatorio(e.getContrasena(), "Contraseña");
        if (buscarEmpleado(e.getDni()) != null) {
            throw new Exception("Ya existe un empleado con el DNI " + e.getDni());
        }
        for (int i = 0; i < nEmpleados; i++) {
            if (empleados[i].getUsuario().equalsIgnoreCase(e.getUsuario())) {
                throw new Exception("El usuario " + e.getUsuario() + " ya está en uso");
            }
        }
        if (nEmpleados == MAX) {
            throw new Exception("No hay espacio para más empleados");
        }
        empleados[nEmpleados++] = e;
    }

    public void modificarEmpleado(String dni, String nombres, String apellidos, String usuario, String contrasena) throws Exception {
        Empleado e = buscarEmpleado(dni);
        if (e == null) {
            throw new Exception("No existe un empleado con el DNI " + dni);
        }
        validarPersona(dni, nombres, apellidos);
        obligatorio(usuario, "Usuario");
        obligatorio(contrasena, "Contraseña");
        for (int i = 0; i < nEmpleados; i++) {
            if (empleados[i] != e && empleados[i].getUsuario().equalsIgnoreCase(usuario)) {
                throw new Exception("El usuario " + usuario + " ya está en uso");
            }
        }
        e.setNombres(nombres.trim());
        e.setApellidos(apellidos.trim());
        e.setUsuario(usuario.trim());
        e.setContrasena(contrasena);
    }

    public void eliminarEmpleado(String dni, String dniSesion) throws Exception {
        Empleado e = buscarEmpleado(dni);
        if (e == null) {
            throw new Exception("No existe un empleado con el DNI " + dni);
        }
        if (dni.equals(dniSesion)) {
            throw new Exception("No puede eliminar al empleado con la sesión iniciada");
        }
        for (int i = 0; i < nCitas; i++) {
            if (citas[i].getVeterinario() == e) {
                throw new Exception("El veterinario tiene citas registradas y no puede eliminarse");
            }
        }
        for (int i = 0; i < nEmpleados; i++) {
            if (empleados[i] == e) {
                for (int j = i; j < nEmpleados - 1; j++) {
                    empleados[j] = empleados[j + 1];
                }
                empleados[--nEmpleados] = null;
                return;
            }
        }
    }

    public Cliente buscarCliente(String dni) {
        for (int i = 0; i < nClientes; i++) {
            if (clientes[i].getDni().equals(dni)) {
                return clientes[i];
            }
        }
        return null;
    }

    private void validarContacto(String telefono, String correo, String direccion) throws Exception {
        obligatorio(telefono, "Teléfono");
        if (!telefono.trim().matches("\\d{7,9}")) {
            throw new Exception("El teléfono debe tener entre 7 y 9 dígitos");
        }
        obligatorio(correo, "Correo electrónico");
        if (!correo.trim().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            throw new Exception("El correo electrónico no es válido");
        }
        obligatorio(direccion, "Dirección");
    }

    public void agregarCliente(Cliente c) throws Exception {
        validarPersona(c.getDni(), c.getNombres(), c.getApellidos());
        validarContacto(c.getTelefono(), c.getCorreo(), c.getDireccion());
        if (buscarCliente(c.getDni()) != null) {
            throw new Exception("Ya existe un cliente con el DNI " + c.getDni());
        }
        if (nClientes == MAX) {
            throw new Exception("No hay espacio para más clientes");
        }
        clientes[nClientes++] = c;
    }

    public void modificarCliente(String dni, String nombres, String apellidos, String telefono, String correo, String direccion) throws Exception {
        Cliente c = buscarCliente(dni);
        if (c == null) {
            throw new Exception("No existe un cliente con el DNI " + dni);
        }
        validarPersona(dni, nombres, apellidos);
        validarContacto(telefono, correo, direccion);
        c.setNombres(nombres.trim());
        c.setApellidos(apellidos.trim());
        c.setTelefono(telefono.trim());
        c.setCorreo(correo.trim());
        c.setDireccion(direccion.trim());
    }

    public void eliminarCliente(String dni) throws Exception {
        Cliente c = buscarCliente(dni);
        if (c == null) {
            throw new Exception("No existe un cliente con el DNI " + dni);
        }
        for (int i = 0; i < nMascotas; i++) {
            if (mascotas[i].getDniCliente().equals(dni)) {
                throw new Exception("El cliente tiene mascotas registradas y no puede eliminarse");
            }
        }
        for (int i = 0; i < nClientes; i++) {
            if (clientes[i] == c) {
                for (int j = i; j < nClientes - 1; j++) {
                    clientes[j] = clientes[j + 1];
                }
                clientes[--nClientes] = null;
                return;
            }
        }
    }

    public Mascota buscarMascota(String codigo) {
        for (int i = 0; i < nMascotas; i++) {
            if (mascotas[i].getCodigo().equalsIgnoreCase(codigo)) {
                return mascotas[i];
            }
        }
        return null;
    }

    public Mascota crearMascota(String especie, String codigo, String dniCliente, String nombre, String raza,
            String sexo, String fecha, String peso, String estado) throws Exception {
        obligatorio(codigo, "Código de mascota");
        obligatorio(dniCliente, "DNI del cliente");
        obligatorio(nombre, "Nombre");
        obligatorio(raza, "Raza");
        if (buscarMascota(codigo.trim()) != null) {
            throw new Exception("Ya existe una mascota con el código " + codigo);
        }
        if (buscarCliente(dniCliente.trim()) == null) {
            throw new Exception("El cliente con DNI " + dniCliente + " no está registrado");
        }
        LocalDate nacimiento = leerFecha(fecha, "Fecha de nacimiento");
        if (nacimiento.isAfter(LocalDate.now())) {
            throw new Exception("La fecha de nacimiento no puede ser futura");
        }
        double p = leerDecimal(peso, "El peso");
        if (p <= 0) {
            throw new Exception("El peso debe ser mayor que cero");
        }
        Mascota m;
        if (especie.equals("Perro")) {
            m = new Perro(codigo.trim(), dniCliente.trim(), nombre.trim(), raza.trim(), sexo, nacimiento, p, estado);
        } else if (especie.equals("Gato")) {
            m = new Gato(codigo.trim(), dniCliente.trim(), nombre.trim(), raza.trim(), sexo, nacimiento, p, estado);
        } else {
            m = new Ave(codigo.trim(), dniCliente.trim(), nombre.trim(), raza.trim(), sexo, nacimiento, p, estado);
        }
        if (nMascotas == MAX) {
            throw new Exception("No hay espacio para más mascotas");
        }
        mascotas[nMascotas++] = m;
        return m;
    }

    public void modificarMascota(String codigo, String nombre, String raza, String sexo, String fecha, String peso, String estado) throws Exception {
        Mascota m = buscarMascota(codigo);
        if (m == null) {
            throw new Exception("No existe una mascota con el código " + codigo);
        }
        obligatorio(nombre, "Nombre");
        obligatorio(raza, "Raza");
        LocalDate nacimiento = leerFecha(fecha, "Fecha de nacimiento");
        if (nacimiento.isAfter(LocalDate.now())) {
            throw new Exception("La fecha de nacimiento no puede ser futura");
        }
        double p = leerDecimal(peso, "El peso");
        if (p <= 0) {
            throw new Exception("El peso debe ser mayor que cero");
        }
        m.setNombre(nombre.trim());
        m.setRaza(raza.trim());
        m.setSexo(sexo);
        m.setFechaNacimiento(nacimiento);
        m.setPeso(p);
        m.setEstado(estado);
    }

    public void eliminarMascota(String codigo) throws Exception {
        Mascota m = buscarMascota(codigo);
        if (m == null) {
            throw new Exception("No existe una mascota con el código " + codigo);
        }
        for (int i = 0; i < nCitas; i++) {
            if (citas[i].getMascota() == m) {
                throw new Exception("La mascota tiene citas registradas y no puede eliminarse");
            }
        }
        for (int i = 0; i < nMascotas; i++) {
            if (mascotas[i] == m) {
                for (int j = i; j < nMascotas - 1; j++) {
                    mascotas[j] = mascotas[j + 1];
                }
                mascotas[--nMascotas] = null;
                return;
            }
        }
    }

    public Servicio buscarServicio(String codigo) {
        for (int i = 0; i < nServicios; i++) {
            if (servicios[i].getCodigo().equalsIgnoreCase(codigo)) {
                return servicios[i];
            }
        }
        return null;
    }

    public void agregarServicio(String codigo, String nombre, String precio, String duracion) throws Exception {
        obligatorio(codigo, "Código");
        obligatorio(nombre, "Nombre");
        if (buscarServicio(codigo.trim()) != null) {
            throw new Exception("Ya existe un servicio con el código " + codigo);
        }
        double p = leerDecimal(precio, "El precio base");
        int d = leerEntero(duracion, "La duración");
        if (p < 0 || d <= 0) {
            throw new Exception("El precio no puede ser negativo y la duración debe ser mayor que cero");
        }
        if (nServicios == MAX) {
            throw new Exception("No hay espacio para más servicios");
        }
        servicios[nServicios++] = new Servicio(codigo.trim(), nombre.trim(), p, d);
    }

    public void modificarServicio(String codigo, String nombre, String precio, String duracion) throws Exception {
        Servicio s = buscarServicio(codigo);
        if (s == null) {
            throw new Exception("No existe un servicio con el código " + codigo);
        }
        obligatorio(nombre, "Nombre");
        double p = leerDecimal(precio, "El precio base");
        int d = leerEntero(duracion, "La duración");
        if (p < 0 || d <= 0) {
            throw new Exception("El precio no puede ser negativo y la duración debe ser mayor que cero");
        }
        s.setNombre(nombre.trim());
        s.setPrecioBase(p);
        s.setDuracionMinutos(d);
    }

    public void eliminarServicio(String codigo) throws Exception {
        Servicio s = buscarServicio(codigo);
        if (s == null) {
            throw new Exception("No existe un servicio con el código " + codigo);
        }
        for (int i = 0; i < nCitas; i++) {
            if (citas[i].getServicio() == s) {
                throw new Exception("El servicio se usa en citas registradas y no puede eliminarse");
            }
        }
        for (int i = 0; i < nServicios; i++) {
            if (servicios[i] == s) {
                for (int j = i; j < nServicios - 1; j++) {
                    servicios[j] = servicios[j + 1];
                }
                servicios[--nServicios] = null;
                return;
            }
        }
    }

    public Medicamento buscarMedicamento(String codigo) {
        for (int i = 0; i < nMedicamentos; i++) {
            if (medicamentos[i].getCodigo().equalsIgnoreCase(codigo)) {
                return medicamentos[i];
            }
        }
        return null;
    }

    public void agregarMedicamento(String codigo, String nombre, String stock, String precio, String vencimiento) throws Exception {
        obligatorio(codigo, "Código");
        obligatorio(nombre, "Nombre");
        if (buscarMedicamento(codigo.trim()) != null) {
            throw new Exception("Ya existe un medicamento con el código " + codigo);
        }
        int s = leerEntero(stock, "El stock");
        double p = leerDecimal(precio, "El precio unitario");
        LocalDate v = leerFecha(vencimiento, "Fecha de vencimiento");
        if (s < 0 || p < 0) {
            throw new Exception("El stock y el precio no pueden ser negativos");
        }
        if (nMedicamentos == MAX) {
            throw new Exception("No hay espacio para más medicamentos");
        }
        medicamentos[nMedicamentos++] = new Medicamento(codigo.trim(), nombre.trim(), s, p, v);
    }

    public void modificarMedicamento(String codigo, String nombre, String stock, String precio, String vencimiento) throws Exception {
        Medicamento m = buscarMedicamento(codigo);
        if (m == null) {
            throw new Exception("No existe un medicamento con el código " + codigo);
        }
        obligatorio(nombre, "Nombre");
        int s = leerEntero(stock, "El stock");
        double p = leerDecimal(precio, "El precio unitario");
        LocalDate v = leerFecha(vencimiento, "Fecha de vencimiento");
        if (s < 0 || p < 0) {
            throw new Exception("El stock y el precio no pueden ser negativos");
        }
        m.setNombre(nombre.trim());
        m.setStock(s);
        m.setPrecioUnitario(p);
        m.setVencimiento(v);
    }

    public void eliminarMedicamento(String codigo) throws Exception {
        Medicamento m = buscarMedicamento(codigo);
        if (m == null) {
            throw new Exception("No existe un medicamento con el código " + codigo);
        }
        for (int i = 0; i < nAtenciones; i++) {
            if (atenciones[i].cantidadDe(m) > 0) {
                throw new Exception("El medicamento se usa en atenciones registradas y no puede eliminarse");
            }
        }
        for (int i = 0; i < nMedicamentos; i++) {
            if (medicamentos[i] == m) {
                for (int j = i; j < nMedicamentos - 1; j++) {
                    medicamentos[j] = medicamentos[j + 1];
                }
                medicamentos[--nMedicamentos] = null;
                return;
            }
        }
    }

    public Cita buscarCita(int numero) {
        for (int i = 0; i < nCitas; i++) {
            if (citas[i].getNumero() == numero) {
                return citas[i];
            }
        }
        return null;
    }

    public Cita crearCita(String codMascota, String dniVeterinario, String codServicio, String fecha, String hora) throws Exception {
        Mascota m = codMascota == null ? null : buscarMascota(codMascota);
        if (m == null) {
            throw new Exception("La mascota no está registrada");
        }
        Empleado e = dniVeterinario == null ? null : buscarEmpleado(dniVeterinario);
        if (!(e instanceof Veterinario)) {
            throw new Exception("Debe seleccionar un veterinario registrado");
        }
        Servicio s = codServicio == null ? null : buscarServicio(codServicio);
        if (s == null) {
            throw new Exception("Debe seleccionar un servicio");
        }
        LocalDate f = leerFecha(fecha, "Fecha");
        LocalTime h = leerHora(hora);
        if (f.isBefore(LocalDate.now())) {
            throw new Exception("Cita rechazada: la fecha ya pasó");
        }
        LocalTime fin = h.plusMinutes(s.getDuracionMinutos());
        if (h.isBefore(APERTURA) || fin.isAfter(CIERRE) || fin.isBefore(h)) {
            throw new Exception("Cita rechazada: fuera del horario de atención (" + APERTURA + " a " + CIERRE
                    + "). El servicio termina a las " + fin);
        }
        for (int i = 0; i < nCitas; i++) {
            Cita c = citas[i];
            if (c.estaActiva() && c.getVeterinario() == e && c.getFecha().equals(f)
                    && h.isBefore(c.getHoraFin()) && c.getHora().isBefore(fin)) {
                throw new Exception("Cita rechazada: el veterinario " + e.getNombreCompleto()
                        + " no está disponible, tiene la cita N° " + c.getNumero() + " de " + c.getHora() + " a " + c.getHoraFin());
            }
        }
        if (nCitas == MAX) {
            throw new Exception("No hay espacio para más citas");
        }
        Cita nueva = new Cita(correlativoCita++, m, (Veterinario) e, f, h, s);
        citas[nCitas++] = nueva;
        return nueva;
    }

    public AtencionVeterinaria buscarAtencion(int numeroCita) {
        for (int i = 0; i < nAtenciones; i++) {
            if (atenciones[i].getCita().getNumero() == numeroCita) {
                return atenciones[i];
            }
        }
        return null;
    }

    public AtencionVeterinaria iniciarAtencion(int numeroCita) throws Exception {
        Cita c = buscarCita(numeroCita);
        if (c == null) {
            throw new Exception("No existe la cita N° " + numeroCita);
        }
        if (!c.getEstado().equals("Programada")) {
            throw new Exception("Solo se puede iniciar una cita en estado Programada. Estado actual: " + c.getEstado());
        }
        AtencionVeterinaria a = new AtencionVeterinaria(c);
        atenciones[nAtenciones++] = a;
        return a;
    }

    private AtencionVeterinaria atencionEditable(int numeroCita) throws Exception {
        AtencionVeterinaria a = buscarAtencion(numeroCita);
        if (a == null) {
            throw new Exception("La cita aún no inició su atención");
        }
        if (a.getEstado().equals("Finalizada")) {
            throw new Exception("Una atención finalizada no puede modificarse");
        }
        if (a.getEstado().equals("Cancelada")) {
            throw new Exception("La atención está cancelada y no puede modificarse");
        }
        return a;
    }

    public void guardarAtencion(int numeroCita, String diagnostico, String observaciones, String tratamiento) throws Exception {
        AtencionVeterinaria a = atencionEditable(numeroCita);
        obligatorio(diagnostico, "Diagnóstico");
        a.setDiagnostico(diagnostico.trim());
        a.setObservaciones(observaciones.trim());
        a.setTratamiento(tratamiento.trim());
    }

    public void agregarMedicamentoAtencion(int numeroCita, String codMedicamento, String cantidad) throws Exception {
        AtencionVeterinaria a = atencionEditable(numeroCita);
        Medicamento m = codMedicamento == null ? null : buscarMedicamento(codMedicamento);
        if (m == null) {
            throw new Exception("Debe seleccionar un medicamento");
        }
        int c = leerEntero(cantidad, "La cantidad");
        if (c <= 0) {
            throw new Exception("La cantidad debe ser mayor que cero");
        }
        if (m.estaVencido()) {
            throw new Exception("El medicamento " + m.getNombre() + " está vencido (" + m.getVencimiento() + ") y no puede usarse");
        }
        if (a.cantidadDe(m) + c > m.getStock()) {
            throw new Exception("Stock insuficiente de " + m.getNombre() + ". Disponible: " + m.getStock());
        }
        a.agregarMedicamento(m, c);
    }

    public Comprobante finalizarAtencion(int numeroCita, boolean factura, String ruc, String razonSocial) throws Exception {
        AtencionVeterinaria a = atencionEditable(numeroCita);
        if (a.getDiagnostico().isEmpty()) {
            throw new Exception("Debe registrar el diagnóstico antes de finalizar");
        }
        if (a.getTratamiento().isEmpty()) {
            throw new Exception("Debe registrar el tratamiento antes de finalizar");
        }
        if (factura) {
            obligatorio(ruc, "RUC");
            if (!ruc.trim().matches("\\d{11}")) {
                throw new Exception("El RUC debe tener 11 dígitos");
            }
            obligatorio(razonSocial, "Razón social");
        }
        for (int i = 0; i < a.getNMedicamentos(); i++) {
            Medicamento m = a.getMedicamento(i);
            if (m.estaVencido()) {
                throw new Exception("El medicamento " + m.getNombre() + " está vencido");
            }
            if (a.getCantidad(i) > m.getStock()) {
                throw new Exception("Stock insuficiente de " + m.getNombre() + ". Disponible: " + m.getStock());
            }
        }
        Cliente cliente = buscarCliente(a.getCita().getMascota().getDniCliente());
        Comprobante comp;
        if (factura) {
            comp = new Factura(String.format("F001-%06d", correlativoFactura++), a, cliente, ruc.trim(), razonSocial.trim());
        } else {
            comp = new Boleta(String.format("B001-%06d", correlativoBoleta++), a, cliente);
        }
        for (int i = 0; i < a.getNMedicamentos(); i++) {
            Medicamento m = a.getMedicamento(i);
            m.setStock(m.getStock() - a.getCantidad(i));
        }
        a.cambiarEstado("Finalizada");
        comprobantes[nComprobantes++] = comp;
        cliente.sumarAtencion();
        if (cliente.getAtencionesFinalizadas() >= 5 && !(cliente instanceof ClienteFrecuente)) {
            for (int i = 0; i < nClientes; i++) {
                if (clientes[i] == cliente) {
                    clientes[i] = new ClienteFrecuente(cliente);
                }
            }
        }
        return comp;
    }

    public void cancelarCita(int numeroCita) throws Exception {
        Cita c = buscarCita(numeroCita);
        if (c == null) {
            throw new Exception("No existe la cita N° " + numeroCita);
        }
        if (c.getEstado().equals("Finalizada")) {
            throw new Exception("Una atención finalizada no puede modificarse");
        }
        if (c.getEstado().equals("Cancelada")) {
            throw new Exception("La cita ya está cancelada");
        }
        AtencionVeterinaria a = buscarAtencion(numeroCita);
        if (a != null) {
            a.cambiarEstado("Cancelada");
        } else {
            c.setEstado("Cancelada");
        }
    }
}
