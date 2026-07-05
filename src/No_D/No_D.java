/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package No_D;

import java.util.Scanner;

/**
 *
 * @author 59399
 */
public class No_D {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        Empleado empleado = new Empleado();
        
        System.out.println("Ingrese el nombre");
        empleado.setNombre(sc.nextLine());
        System.out.println("Ingrese el departamento");
        empleado.setDepartamento(sc.nextLine());
        
        EmpleadoService servicio = new EmpleadoService();
        servicio.guardarEmpleado(empleado);
        
    }
    
}
