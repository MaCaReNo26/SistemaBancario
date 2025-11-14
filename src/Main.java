import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Cliente> listaClientes = new ArrayList<>();
        Cajero cajero = new Cajero("alex", "1751616978", "Quito", "0979204047", "cajero", "111");
        BalconServicios balcon = new BalconServicios("alex", "1751616978", "Quito", "0956368452", "balcon", "222");
        JefeAgencia jefe = new JefeAgencia("amy", "1751487632", "Quito", "0945638596", "jefe", "333");
        int opcion;
        do {
            System.out.println("\n---------------|| MENU PRINCIPAL ||---------------");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Ingresar como cliente");
            System.out.println("3. Ingresar como empleado");
            System.out.println("0. Salir");
            System.out.print("Ingrese su opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1: // Registrar cliente
                    balcon.registrarCliente(listaClientes);
                    break;
                case 2: // Ingresar como cliente
                    System.out.print("Ingrese su cedula: ");
                    String ced = sc.nextLine();
                    Cliente c = buscarCliente(listaClientes, ced);
                    if (c == null) {
                        System.out.println("Cliente no encontrado");
                        break;
                    }
                    menuCliente(c);
                    break;
                case 3:
                    menuEmpleado(cajero, balcon, jefe, listaClientes);
                    break;
                case 0:
                    System.out.println("GRACIAS POR USAR NUESTRO SISTEMA :D");
                    break;
                default:
                    System.out.println("ERROR >:|");
            }
        } while (opcion != 0);
    }

    static Cliente buscarCliente(ArrayList<Cliente> lista, String cedula) {
        for (Cliente c : lista) {
            if (c.cedula.equals(cedula)) {
                return c;
            }
        }
        return null;
    }

    static void menuCliente(Cliente c) {
        Scanner sc = new Scanner(System.in);
        int op;
        do {

            System.out.println("\n---------------|| MENU CLIENTE ||---------------");
            System.out.println("1. Abrir cuenta");
            System.out.println("2. Ver saldo");
            System.out.println("3. Solicitar préstamo");
            System.out.println("0. Salir");
            System.out.print("Ingrese su opcion: ");
            op = sc.nextInt();
            switch (op) {
                case 1:
                    c.abrirCuenta();
                    break;
                case 2:
                    c.verSaldo();
                    break;
                case 3:
                    System.out.print("Monto: ");
                    double monto = sc.nextDouble();
                    c.solicitarPrestamo(monto);
                    break;
            }
        } while (op != 0);
    }

    static void menuEmpleado(Cajero cajero, BalconServicios balcon, JefeAgencia jefe, ArrayList<Cliente> lista) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n---------------|| MENU ||---------------");
        System.out.println("1. Cajero");
        System.out.println("2. Balcon de servicios");
        System.out.println("3. Jefe de agencia");
        System.out.print("Ingrese su opcion: ");
        int tipo = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese usuario: ");
        String u = sc.nextLine();
        System.out.print("Ingrese PIN: ");
        String pin = sc.nextLine();
        boolean valido = false;
        if (tipo == 1) {
            valido = cajero.autenticarEmpleado(u, pin);
        } else if (tipo == 2) {
            valido = balcon.autenticarEmpleado(u, pin);
        } else if (tipo == 3) {
            valido = jefe.autenticarEmpleado(u, pin);
        }
        if (!valido) {
            System.out.println("Credenciales incorrectas.");
            return;
        }
        switch (tipo) {
            case 1: // CAJERO
                cajero.mostrarRol();
                System.out.println("---------------|| CAJERO ||---------------");
                System.out.print("Cedula del cliente: ");
                String ced1 = sc.nextLine();
                Cliente cli1 = buscarCliente(lista, ced1);
                if (cli1 == null) {
                    System.out.println("No existe cliente.");
                    return;
                }
                System.out.println("1. Deposito");
                System.out.println("2. Retiro");
                System.out.print("Ingrese su opcion: ");
                int opC = sc.nextInt();
                System.out.print("Monto: ");
                double montoC = sc.nextDouble();
                if (opC == 1) cajero.depositar(cli1, montoC);
                else cajero.retirar(cli1, montoC);
                break;
            case 2:
                balcon.mostrarRol();
                System.out.println("---------------|| BALCON DE SERVICIOS ||---------------");
                System.out.println("1. Registrar cliente");
                System.out.println("2. Modificar datos");
                int opB = sc.nextInt();
                sc.nextLine();
                if (opB == 1) balcon.registrarCliente(lista);
                else {
                    System.out.print("Cedula del cliente: ");
                    String ced2 = sc.nextLine();
                    Cliente cli2 = buscarCliente(lista, ced2);

                    if (cli2 == null) {
                        System.out.println("No existe cliente.");
                        return;
                    }

                    balcon.modificarDatosCliente(cli2);
                }
                break;
            case 3:
                jefe.mostrarRol();
                System.out.println("---------------|| MENU JEFE ||---------------");
                System.out.println("1. Aprobar prestamo");
                System.out.println("2. Generar reporte");
                System.out.print("Ingrese su opcion: ");
                int opJ = sc.nextInt();
                if (opJ == 1) {
                    System.out.print("Monto: ");
                    double montoJ = sc.nextDouble();
                    if (jefe.aprobarPrestamo(montoJ)) {
                        System.out.println("Prestamo aprobado.");
                    } else {
                        System.out.println("Prestamo rechazado.");
                    }
                } else {
                    jefe.generarReporte(lista);
                }
                break;
        }
    }
}