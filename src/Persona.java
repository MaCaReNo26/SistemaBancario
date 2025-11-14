
import java.util.ArrayList;
import java.util.Scanner;

abstract class Persona {
    protected String nombre;
    protected String cedula;
    protected String direccion;
    protected String telefono;

    public Persona(String nombre, String cedula, String direccion, String telefono) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public void actualizarDatos(String direccion, String telefono) {
        this.direccion = direccion;
        this.telefono = telefono;
        System.out.println("Datos actualizados correctamente");
    }

    public abstract void mostrarRol();
}

class Cuenta {
    private double saldo = 0;
    public double getSaldo() {
        return saldo;
    }
    public void depositar(double monto) {
        saldo += monto;
    }
    public boolean retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            return true;
        }
        return false;
    }
}

class Cliente extends Persona {
    private Cuenta cuenta;
    public Cliente(String nombre, String cedula, String direccion, String telefono) {
        super(nombre, cedula, direccion, telefono);
    }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: Cliente");
    }

    public void abrirCuenta() {
        if (cuenta != null) {
            System.out.println("Ya tiene una cuenta abierta.");
            return;
        }
        cuenta = new Cuenta();
        System.out.println("Cuenta de ahorros creada correctamente.");
    }

    public Cuenta getCuenta() {
        return cuenta;
    }

    public void verSaldo() {
        if (cuenta == null) {
            System.out.println("No tiene cuenta.");
            return;
        }
        System.out.println("Saldo actual: $" + cuenta.getSaldo());
    }

    public void solicitarPrestamo(double monto) {
        System.out.println("Solicitud de prestamo por $" + monto + " enviada");
    }
}

class Empleado extends Persona {
    protected String usuario;
    protected String clave;

    public Empleado(String nombre, String cedula, String direccion, String telefono, String usuario, String clave) {
        super(nombre, cedula, direccion, telefono);
        this.usuario = usuario;
        this.clave = clave;
    }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: Empleado");
    }

    public boolean autenticarEmpleado(String usuario, String clave) {
        return this.usuario.equals(usuario) && this.clave.equals(clave);
    }

    public void modificarDatosCliente(Cliente cliente) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nueva direccion: ");
        String d = sc.nextLine();
        System.out.println("Nuevo telefono: ");
        String t = sc.nextLine();
        cliente.actualizarDatos(d, t);
    }
}

class Cajero extends Empleado {
    public Cajero(String nombre, String cedula, String direccion, String telefono, String usuario, String clave) {
        super(nombre, cedula, direccion, telefono, usuario, clave);
    }

    public void depositar(Cliente cliente, double monto) {
        if (cliente.getCuenta() == null) {
            System.out.println("El cliente no tiene cuenta");
            return;
        }
        cliente.getCuenta().depositar(monto);
        System.out.println("Deposito realizado");
    }

    public void retirar(Cliente cliente, double monto) {
        if (cliente.getCuenta() == null) {
            System.out.println("El cliente no tiene cuenta");
            return;
        }
        if (cliente.getCuenta().retirar(monto)) {
            System.out.println("Retiro realizado");
        } else {
            System.out.println("Fondos insuficientes");
        }
    }
}

class BalconServicios extends Empleado {
    public BalconServicios(String nombre, String cedula, String direccion, String telefono, String usuario, String clave) {
        super(nombre, cedula, direccion, telefono, usuario, clave);
    }

    public Cliente registrarCliente(ArrayList<Cliente> lista) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nombre: ");
        String n = sc.nextLine();
        System.out.print("Cédula: ");
        String c = sc.nextLine();
        System.out.print("Direccion: ");
        String d = sc.nextLine();
        System.out.print("Telefono: ");
        String t = sc.nextLine();
        Cliente nuevo = new Cliente(n, c, d, t);
        lista.add(nuevo);
        System.out.println("Cliente registrado");
        return nuevo;
    }
}

class JefeAgencia extends Empleado {
    public JefeAgencia(String nombre, String cedula, String direccion, String telefono, String usuario, String clave) {
        super(nombre, cedula, direccion, telefono, usuario, clave);
    }

    public boolean aprobarPrestamo(double monto) {
        return monto < 5000;
    }

    public void generarReporte(ArrayList<Cliente> lista) {
        System.out.println("---------------|| REPORTE DE CLIENTES ||---------------");
        for (Cliente c : lista) {
            System.out.println(c.nombre + " - " + c.cedula);
        }
    }
}


