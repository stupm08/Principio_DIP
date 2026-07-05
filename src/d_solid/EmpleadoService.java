/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package d_solid;

/**
 *
 * @author 59399
 */
public class EmpleadoService {
    private IGuardarBD guardar;

    public EmpleadoService(IGuardarBD guardar) {
        this.guardar = guardar;
    }
    public void procesarEmpleado(Empleado empleado){
        guardar.guardar(empleado);
    }
}
