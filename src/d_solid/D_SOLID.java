/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package d_solid;

import java.util.Scanner;

/**
 *
 * @author 59399
 */
public class D_SOLID {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
        Docente docente = new Docente ();
        Administrativo administrativo = new Administrativo();
        int op;
        do {
            System.out.println("***MENU DE OPCIONES");
            System.out.println("1. Ingresar Docente ");
            System.out.println("2. Ingresar Administrativo");
            System.out.println("3. Guardar docente en la BD");
            System.out.println("4. Guardar Administrativo");
            System.out.println("5. Mostrar Datos");
            
            System.out.println("6. Salir");
            op = sc.nextInt();
            sc.nextLine();
            switch (op) {
                case 1:
                    System.out.println("Ingrese datos del docente");
                    System.out.println("Ingrese nombre");
                    docente.setNombre(sc.nextLine());
                    System.out.println("Ingrese el departamento");
                    docente.setDepartamento(sc.nextLine());
                    break;
                case 2: 
                    System.out.println("Ingrese datos del administrativo");
                    System.out.println("Ingrese nombre");
                    administrativo.setNombre(sc.nextLine());
                    System.out.println("Ingrese el departamento");
                    administrativo.setDepartamento(sc.nextLine());break;
                case 3:
                    IGuardarBD guardar = new GuardarMySQL();
                    EmpleadoService servicio = new EmpleadoService(guardar);
                    servicio.procesarEmpleado(docente);
                    break;
                case 4:
                    docente.mostrarDatos();break;
                case 5:
                    administrativo.mostrarDatos();
                    break;
                case 6: break;
                default:
                    throw new AssertionError();
            }
        } while (op!=6);
    }
    
}
