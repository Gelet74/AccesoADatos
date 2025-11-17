package Interfaz;

import java.util.List;

import dao.DaoRol;
import jdbc.ConexionJdbc;
import pojo.Rol;

public class ListarRoles {

    public static void main(String[] args) {
        ConexionJdbc conJdbc = null;

        // Inicializar correctamente las variables
        Integer id = null;
        String nombre = null;
        String desc = null;

        DaoRol daoRol = new DaoRol();

        try {
            // Conectar a la base de datos
            conJdbc = new ConexionJdbc("Configuracion/propiedadesInventario.txt");
            conJdbc.conectar();

            // Llamar al método que filtra roles
            List<Rol> result = daoRol.buscarRoles(id, nombre, desc);

            // Mostrar resultados
            for (Rol rol : result) {
                System.out.println(rol);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (conJdbc != null) {
                conJdbc.desconectar();
            }
        }
    }
}
