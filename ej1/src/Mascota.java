public class Mascota {
public String nombre;
public String especie;
public int edad;
public Mascota(String nombre, String especie, int  edad){
    this.nombre=nombre;
    this.especie= especie;
    this.edad= edad;
    
}
public void mostrarInfo(){
    System.out.println("Nombre: " + this.nombre + " Especie: " + this.especie + " Edad: " + this.edad);
}
}
