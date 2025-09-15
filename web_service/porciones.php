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
	if (!isset($datos_recibidos->id_unidades) || $datos_recibidos->id_unidades==null || !isset($datos_recibidos->nombre) || $datos_recibidos->nombre==null || !isset($datos_recibidos->cantidad) || $datos_recibidos->cantidad==null) {
			die_por_fallo_en_sintaxis_peticion();
	}
	
	$consulta_insert = "INSERT INTO `porciones` (`id_unidades`, `nombre`, `cantidad`) 
				VALUES ('$datos_recibidos->id_unidades', '$datos_recibidos->nombre', '$datos_recibidos->cantidad');";
	 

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
	if (!isset($datos_recibidos->id) || $datos_recibidos->id==null || !isset($datos_recibidos->id_unidades) || $datos_recibidos->id_unidades==null || !isset($datos_recibidos->nombre) || $datos_recibidos->nombre==null || !isset($datos_recibidos->cantidad) || $datos_recibidos->cantidad==null) {
		die_por_fallo_en_sintaxis_peticion();
	}

	$consulta_update ="UPDATE `porciones` SET `nombre` = '$datos_recibidos->nombre', `cantidad` = '$datos_recibidos->cantidad' WHERE `id` = '$datos_recibidos->id' AND `id_unidades` = '$datos_recibidos->id_unidades'";
	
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
	
	if (count($_GET)==2 && isset($id) &&  $id!=null && isset($id_unidades) &&  $id_unidades!=null) {
		$consulta_delete ="DELETE FROM `porciones` WHERE `id` = '$id' AND `id_unidades` = '$id_unidades'";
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
			// Búsqueda por id de porción. Dato enviado en el URL (método GET).
	elseif (count($_GET)==1 && isset($id) && $id!=null) {
	 $where= " WHERE id ='$id' ";
	}
			// Búsqueda por id de unidades. Dato enviado en el URL (método GET).
	elseif (count($_GET)==1 && isset($id_unidades) && $id_unidades!=null) {
		$where= " WHERE id_unidades ='$id_unidades' ";
	}
			// Búsqueda por nombre de porción. Dato enviado en el URL (método GET).
	elseif (count($_GET)==1 && isset($nombre) && $nombre!=null) {
		$where= " WHERE nombre ='$nombre' ";
	}
			// Búsqueda por nombre y localidad. Dato enviados en el URL.
	elseif (count($_GET)==2 && isset($id) &&  $id!=null && isset($id_unidades) && $id_unidades!=null) {
	 $where = " WHERE id='$id' AND id_unidades='$id_unidades'";
	}
	else {
		die_por_fallo_en_sintaxis_peticion();
	}

	$consulta = "SELECT * FROM `porciones` $where order by nombre"; 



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
