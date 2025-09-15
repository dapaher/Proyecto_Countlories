package com.example.navigationdrawer.webservice;


public class WebService {
    public static final String PROTOCOLO = "https://";
    public static final String CARPETA ="/web_service";
    public static final String SERVIDOR = "127.0.0.1"; // Le tengo puesto localhost porque la URL donde estaba ya no existe
    public static final String URL_Usuarios =PROTOCOLO + SERVIDOR + CARPETA + "/usuarios.php";
    public static final String URL_Alimentos =  PROTOCOLO + SERVIDOR +  CARPETA + "/alimentos.php";
    public static final String URL_Comidas =  PROTOCOLO + SERVIDOR +  CARPETA + "/comidas.php";
    public static final String URL_Porciones =  PROTOCOLO + SERVIDOR +  CARPETA + "/porciones.php";
    public static final String URL_Comida_Alimento_Porcion =  PROTOCOLO + SERVIDOR +  CARPETA + "/comida_alimento_porcion.php";
    public static final String URL_Vcomidas =  PROTOCOLO + SERVIDOR +  CARPETA + "/vcomidas.php";
    public static final String URL_Vnutrientes_Comida =  PROTOCOLO + SERVIDOR +  CARPETA + "/vnutrientescomida.php";
    public static final String URL_Totales = PROTOCOLO + SERVIDOR +  CARPETA + "/totales.php";

    public final static class JSON {
        // Constantes para mensajes json. Formato: https://github.com/omniti-labs/jsend
        public final static String STATUS = "status"; // Puede ser: ERROR, FAIL, SUCCESS
        public final static String ERROR = "error"; // Error grave al intentar procesar la petición.
        public final static String MESSAGE = "message"; // Mensaje de error.
        public final static String CODE = "code"; // Código de error (opcional).
        public final static int ERROR_EN_SINTAXIS_PETICION = 400;

        public final static String FAIL = "fail"; // No se ha podido satisfacer la petición, mensaje en DATA.
        public final static String SUCCESS = "success"; // Todo OK
        public final static String DATA = "data"; // Se envían datos de respuesta con FAIL Y SUCCESS.
        public final static String SINDATOS = null;

    }
}
