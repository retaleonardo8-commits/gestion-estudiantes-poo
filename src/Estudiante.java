/**
 * Clase Estudiante
 * 
 * Representa un estudiante en el sistema de gestión.
 * Contiene información personal y académica del estudiante.
 * 
 * Conceptos POO aplicados:
 * - Encapsulamiento: atributos privados con getters/setters
 * - Constructores: sobrecarga para diferentes formas de crear objetos
 * - Métodos: para operaciones específicas del estudiante
 * 
 * @author Leonardo
 * @version 1.0
 */

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Estudiante {
    // Atributos privados (encapsulamiento)
    private int id;
    private String nombre;
    private String apellido;
    private String correo;
    private LocalDate fechaNacimiento;
    private Carrera carrera;
    private double promedio;
    private List<Calificacion> calificaciones;
    
    /**
     * Constructor completo con todos los parámetros
     * 
     * @param id Identificador único del estudiante
     * @param nombre Nombre del estudiante
     * @param apellido Apellido del estudiante
     * @param correo Correo electrónico
     * @param fechaNacimiento Fecha de nacimiento
     * @param carrera Carrera asociada
     */
    public Estudiante(int id, String nombre, String apellido, String correo, 
                      LocalDate fechaNacimiento, Carrera carrera) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.fechaNacimiento = fechaNacimiento;
        this.carrera = carrera;
        this.promedio = 0.0;
        this.calificaciones = new ArrayList<>();
    }
    
    /**
     * Constructor simplificado
     * Útil cuando no se dispone de todos los datos inicialmente
     * 
     * @param id Identificador único
     * @param nombre Nombre del estudiante
     * @param apellido Apellido del estudiante
     */
    public Estudiante(int id, String nombre, String apellido) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = "";
        this.fechaNacimiento = null;
        this.carrera = null;
        this.promedio = 0.0;
        this.calificaciones = new ArrayList<>();
    }
    
    // Getters y Setters
    
    /**
     * Obtiene el ID del estudiante
     * @return ID del estudiante
     */
    public int getId() {
        return id;
    }
    
    /**
     * Obtiene el nombre completo del estudiante
     * @return Nombre completo (nombre + apellido)
     */
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    public String getCorreo() {
        return correo;
    }
    
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public Carrera getCarrera() {
        return carrera;
    }
    
    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
    }
    
    public double getPromedio() {
        return promedio;
    }
    
    public List<Calificacion> getCalificaciones() {
        return calificaciones;
    }
    
    // Métodos de negocio
    
    /**
     * Agrega una calificación al estudiante y recalcula el promedio
     * 
     * @param calificacion La calificación a agregar
     */
    public void agregarCalificacion(Calificacion calificacion) {
        this.calificaciones.add(calificacion);
        calcularPromedio();
    }
    
    /**
     * Calcula el promedio de todas las calificaciones
     * Actualiza el atributo promedio con el resultado
     */
    private void calcularPromedio() {
        if (calificaciones.isEmpty()) {
            this.promedio = 0.0;
            return;
        }
        
        double suma = 0;
        for (Calificacion cal : calificaciones) {
            suma += cal.getNota();
        }
        this.promedio = suma / calificaciones.size();
    }
    
    /**
     * Obtiene el estado académico del estudiante basado en el promedio
     * 
     * @return Estado académico: "Excelente", "Bueno", "Regular" o "Deficiente"
     */
    public String obtenerEstadoAcademico() {
        if (promedio >= 9.0) {
            return "Excelente";
        } else if (promedio >= 7.0) {
            return "Bueno";
        } else if (promedio >= 5.0) {
            return "Regular";
        } else {
            return "Deficiente";
        }
    }
    
    /**
     * Verifica si el estudiante está aprobado
     * Aprobado: promedio >= 6.0
     * 
     * @return true si está aprobado, false en caso contrario
     */
    public boolean estaAprobado() {
        return promedio >= 6.0;
    }
    
    /**
     * Retorna una representación en texto del estudiante
     * 
     * @return Información del estudiante formateada
     */
    @Override
    public String toString() {
        return "Estudiante{" +
                "id=" + id +
                ", nombre='" + getNombreCompleto() + '\'' +
                ", correo='" + correo + '\'' +
                ", carrera=" + (carrera != null ? carrera.getNombre() : "No asignada") +
                ", promedio=" + String.format("%.2f", promedio) +
                ", estado=" + obtenerEstadoAcademico() +
                '}';
    }
}