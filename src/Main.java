public class Main {
    public static void main(String[] args){
        //Pedimos la conexión
        ConexionBD BD1 = ConexionBD.getConexion();
        BD1.consultar("SELECT * FROM usuarios");
        //Pedimos la conexion de nuevo desde otro lado
        ConexionBD BD2 = ConexionBD.getConexion();
        BD2.actualizar("UPDATE usuarios SET activo = true");
        //Comparamos BD1 y BD2 para comprobar que ambos apuntan al mismo objeto en memoria
        System.out.println(BD1 == BD2);//Imprime: true (si se hubieran creado dos objetos distintos, daría false)
    }
}
