import java.util.Scanner; 
public class Contraseña{
    public static void main (String[] args){
    Scanner ingreso = new Scanner(System.in); 
    boolean bandera = false; 
    String usuario = "Opium"; 
    String password = "1234"; 

    System.out.println("Ingresa tu usuario: ");
    usuario = ingreso.nextLine();  
    System.out.println("Ingresa tu contraseña: ");
    password = ingreso.nextLine();

    if(usuario.equals("Opium") && password.equals("1234")){
        bandera = true; 

        if(bandera = true){
            System.out.println("Acceso permitido"); 
        }else{
            System.out.println("Acesso denegado");
        }
    }
    }
}