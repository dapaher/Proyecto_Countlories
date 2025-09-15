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
	if (!isset($datos_recibidos->id_usuario) || $datos_recibidos->id_usuario==null || !isset($datos_recibidos->tipo) || $datos_recibidos->tipo==null || !isset($datos_recibidos->fecha) || $datos_recibidos->fecha==null) {
			die_por_fallo_en_sintaxis_peticion();
	}
	
	$consulta_insert = "INSERT INTO `comidas` (`id_usuario`,`tipo`, `fecha`) 
				VALUES ('$datos_recibidos->id_usuario','$datos_recibidos->tipo', '$datos_recibidos->fecha');";
	 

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
elseif ($_SERVER['REQUEST_METHOD'] === 'PUT'){  // UPDATE
	$texto_json = file_get_contents('php://input'); // Recibimos texto JSON.
	
	if (strlen($texto_json)==0) {
		die_por_fallo_en_sintaxis_peticion();
	}
	
	$datos_recibidos = json_decode($texto_json); // Convertimos en objetos
	$datos_recibidos = sanarDatos($conexion,$datos_recibidos);

	// Exigimos todos los datos
	if (!isset($datos_recibidos->id) || $datos_recibidos->id==null || !isset($datos_recibidos->id_usuario) || $datos_recibidos->id_usuario==null || !isset($datos_recibidos->tipo) || $datos_recibidos->tipo==null || !isset($datos_recibidos->fecha) || $datos_recibidos->fecha==null ) {
		die_por_fallo_en_sintaxis_peticion();
	}

	$consulta_update ="UPDATE `comidas` SET `tipo` = '$datos_recibidos->tipo', `fecha` = '$datos_recibidos->fecha' WHERE `id` = '$datos_recibidos->id' AND `id_usuario` = '$datos_recibidos->id_usuario'";
	
	$resultado_consulta = mysqli_query($conexion,$consulta_update);
	 
	if (!$resultado_consulta) {
		 die_por_fallo_en_consulta($consulta_update,$conexion);
	}
	
    // TODO HA IDO BIEN
	$respuesta[STATUS]=SUCCESS;
	$respuesta[DATA]=array("num_filas" => mysqli_affected_rows($conexion)); 

	header("Content-type: application/json");
	echo json_encode($respuesta);
}
elseif ($_SERVER['REQUEST_METHOD'] === 'DELETE'){  // DELETE
	$_GET = sanarDatos($conexion,$_GET);
	extract($_GET);
	
	if (count($_GET)==1 && isset($id) &&  $id!=null ) {
		$consulta_delete ="DELETE FROM `comidas` WHERE `id` = '$id'";
	}
	else {
		die_por_fallo_en_sintaxis_peticion();
	}
	
	$resultado_consulta = mysqli_query($conexion,$consulta_delete);
	 
	if (!$resultado_consulta) {
		 die_por_fallo_en_consulta($consulta_delete,$conexion);
	}
	
    // TODO HA IDO BIEN
	$respuesta[STATUS]=SUCCESS;
	$respuesta[DATA]= array("num_filas" => mysqli_affected_rows($conexion)); 

	header("Content-type: application/json");
	echo json_encode($respuesta);
}
elseif ($_SERVER['REQUEST_METHOD'] === 'GET'){ // SELECT
	$_GET = sanarDatos($conexion,$_GET);
	extract($_GET);
	if (count($_GET)==0) {
		$where=''; // Condición inicial inexistente, para devolver todos los departamentos en caso de no recibir ningún dato por GET
	}
			// Búsqueda por id de comida. Dato enviado en el URL (método GET).
	elseif (count($_GET)==1 && isset($id) && $id!=null) {
	 $where= " WHERE id ='$id' ";
	}
			// Búsqueda por id de comida. Dato enviado en el URL (método GET).
	elseif (count($_GET)==1 && isset($id_usuario) && $id_usuario!=null) {
	 $where= " WHERE id_usuario ='$id_usuario' ";
	}
			// Búsqueda por tipo de comida. Dato enviado en el URL (método GET).
	elseif (count($_GET)==1 && isset($tipo) && $tipo!=null) {
	 $where= " WHERE tipo ='$tipo' ";
	}
			// Búsqueda por fecha. Dato enviado en el URL (método GET).
	elseif (count($_GET)==1 && isset($fecha) && $fecha!=null) {
	 $where= " WHERE fecha ='$fecha' ";
	}
			// Búsqueda por tipo y fecha. Dato enviados en el URL.
	elseif (count($_GET)==2 && isset($tipo) &&  $tipo!=null && isset($fecha) && $fecha!=null) {
	 $where = " WHERE tipo='$tipo' and fecha='$fecha'";
	}
	// Búsqueda por id_usuario, tipo y fecha. Dato enviados en el URL.
	elseif (count($_GET)==3 && isset($id_usuario) &&  $id_usuario!=null && isset($tipo) &&  $tipo!=null && isset($fecha) && $fecha!=null) {
		$where = " WHERE id_usuario='$id_usuario' and tipo='$tipo' and fecha='$fecha'";
	}
	else {
		die_por_fallo_en_sintaxis_peticion();
	}

	$consulta = "SELECT * FROM `comidas` $where order by id,fecha,tipo"; 



	 $resultado_consulta = mysqli_query($conexion,$consulta);
	 

	 if (!$resultado_consulta) {
		 die_por_fallo_en_consulta($consulta,$conexion);
	 }
	 
	 $respuesta[STATUS]=SUCCESS;
	 if (mysqli_num_rows($resultado_consulta)>0) {
		 while ($fila = mysqli_fetch_array($resultado_consulta,MYSQLI_ASSOC)){
			 ajustaColumnasFormatoJSON($resultado_consulta,$fila);
			 $datos[] = $fila;
		 }
	
		 $respuesta[DATA]=$datos; 
	 }
	 else {
		 $respuesta[DATA]=SINDATOS; 
	 }
	 
	  header("Content-type: application/json");
	  echo json_encode($respuesta);
}

?>
