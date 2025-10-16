import java.util.Scanner;

import model.Usuario;
import repository.UsuarioRepository;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        UsuarioRepository usuarioRepository = new UsuarioRepository();

        /* Pedir datos al usuario */
        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese edad: ");
        Long edad = scanner.nextLong();

        /** Crear usuario nuevo */
        Usuario usuario = new Usuario(nombre, edad);

        /* Insertar usuario nuevo */
        usuarioRepository.insertarUsuario(usuario);

       
        System.out.println("Lista de usuarios:");
        for (Usuario u : usuarioRepository.listarUsuarios()) {
            System.out.println("Id: " + u.getId() +
                    ", Nombre: " + u.getNombre() +
                    ", Edad: " + u.getEdad());
        }

         System.out.println("Usuario especifico:");
         UsuarioRepository.listarUsuarioEspecifico(1);

        
         
         System.out.println("Eliminar usuario:");
         UsuarioRepository.EliminarUsuarios(1);



          System.out.println("===== MENU PRINCIPAL =====");
        do {
           
            System.out.println("1. Insertar usuario");
            System.out.println("2. Listar usuarios");
            System.out.println("3. Eliminar usuario");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
    case 1 -> usuarioRepository.insertarUsuario(usuario);
    case 2 -> usuarioRepository.listarUsuarios();
    case 3 ->   {
        System.out.print("Ingrese el ID del usuario a eliminar: ");
        int id = scanner.nextInt();
        usuarioRepository.EliminarUsuarios(id);
                }
    case 4 -> System.out.println("Estas saliendo del programa");
    default -> System.out.println("Opcion invalida...");           
             
            }
             scanner.close();
        }
    }
        }