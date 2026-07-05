/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package d_solid;

/**
 *
 * @author 59399
 */
public class Administrativo extends Empleado{

    @Override
    public void mostrarDatos() {
       System.out.println("***REPORTE DOCENTE***");
       System.out.println("Nombre: "+ nombre);
       System.out.println("Departamento: " + departamento);
    }
    
}
