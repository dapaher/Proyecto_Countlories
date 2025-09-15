<?php 
require("conexion.php");
if ($_SERVER['REQUEST_METHOD'] === 'POST'){ // INSERT
	$texto_json = file_get_contents('php://input'); // Recibimos texto JSON.
	
	if (strlen($texto_json)==0) {
		die_por_fallo_en_sintaxis_peticion();
	}
	
	$datos_recibidos = json_decode($texto_json); // Convertimos en objetos
	$datos_recibidos = sanarDatos($conexion,$datos_recibidos);
	
	// Datos obligatorios
	if (!isset($datos_recibidos->email) || $datos_recibidos->email==null || !isset($datos_recibidos->clave) || $datos_recibidos->clave==null || !isset($datos_recibidos->nombre) || $datos_recibidos->nombre==null) {
			die_por_fallo_en_sintaxis_peticion();
	}
	
	$consulta_insert = "INSERT INTO `usuarios` (`email`,`clave`,`nombre`) 
				VALUES ('$datos_recibidos->email','$datos_recibidos->clave','$datos_recibidos->nombre');";
	 

	$resultado_consulta = mysqli_query($conexion,$consulta_insert);
	 
	if (!$resultado_consulta) {
		 die_por_fallo_en_consulta($consulta_insert,$conexion);
	}
	
    // TODO HA IDO BIEN
	$respuesta[STATUS]=SUCCESS;
	$id_generado = mysqli_insert_id($conexion); // Para el caso de columnas AUTO_INCREMENT
	if ($id_generado>0) {
		$respuesta[DATA]=array("autoincrement" => $id_generado);
	}
	else {
		$respuesta[DATA]=array("num_filas" => mysqli_affected_rows($conexion)); 
	}
	header("Content-type: application/json");
	echo json_encode($respuesta);
	
}
elseif ($_SERVER['REQUEST_METHOD'] === 'GET'){ // SELECT
	$_GET = sanarDatos($conexion,$_GET);
	extract($_GET);

	if (count($_GET)==2 && isset($email) && $email!=null && isset($clave) && $clave!=null ) { // clave encriptada según md5
	$where=" WHERE EMAIL='$email' AND CLAVE='$clave'";
	}
	else {
		die_por_fallo_en_sintaxis_peticion();
	}

	$consulta = "SELECT * FROM `usuarios` $where"; 

	$resultado_consulta = mysqli_query($conexion,$consulta);


	if (!$resultado_consulta) {
		die_por_fallo_en_consulta($consulta,$conexion);
	}
	
	$respuesta[STATUS]=SUCCESS;
	if (mysqli_num_rows($resultado_consulta)==1) {
		$fila = mysqli_fetch_array($resultado_consulta,MYSQLI_ASSOC);
		ajustaColumnasFormatoJSON($resultado_consulta,$fila);
		$respuesta[DATA]=$fila;
		json_encode($respuesta); 
	}
	else {
		$respuesta[DATA]=SINDATOS; 
	}
	header("Content-type: application/json");
	echo json_encode($respuesta);
}
?>