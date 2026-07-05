/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package No_D;

/**
 *
 * @author 59399
 */
public class GuardarMongo {
    public void guardar(Empleado empleado){
        System.out.println("Empleado"+ empleado.getNombre());
        System.out.println("Departamento" + empleado.getDepartamento());
        System.out.println("Guardado correctamente en Mongo!!");
    }
}
