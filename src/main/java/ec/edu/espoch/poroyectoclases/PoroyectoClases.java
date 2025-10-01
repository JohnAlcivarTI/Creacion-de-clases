package ec.edu.espoch.poroyectoclases;
public class PoroyectoClases 
{
    public static void main(String[] args) 
    {
        Estudiantes estudianteUno = new Estudiantes();
        estudianteUno.nombres = "johan";
        estudianteUno.identificacion = 2243542;
        estudianteUno.promedioNotas = 10;
        
        System.out.println("nombre"+" "+estudianteUno.nombres);
        System.out.println("identificacion"+" "+estudianteUno.identificacion);
        System.out.println("promedio"+" "+estudianteUno.promedioNotas);
    }
}
