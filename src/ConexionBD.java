public class ConexionBD {
    //Atributo privado estático privado para guardar la única instancia
    private static ConexionBD instanciaUnica;
    //Constructor privado para evitar que usen 'new ConexionBD' afuera
    private ConexionBD(){
        System.out.println("¡Conexión física a la base de datos abierta!");
    }
    //Metodo estático público
    public static ConexionBD getConexion(){
        //Si la instancia es nula nadie la creó todavía
        if(instanciaUnica == null){
            //Se crea por primera vez
            instanciaUnica = new ConexionBD();
        }
        //Devolvemos la instancia que se creó recientemente o que ya estaba creada antes
        return instanciaUnica;
    }
    //Metodo de operacion genérica para consultar
    public void consultar(String query){
        System.out.println("Ejecutando consulta SQL: "+query);
    }
    //Metodo de operación genérica para actualizar
    public void actualizar(String sentenciaSQL){
        System.out.println("Ejecutando actulaización SQL: "+sentenciaSQL);
    }
}
