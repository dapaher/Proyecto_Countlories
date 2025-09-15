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
	if (!isset($datos_recibidos->id_alimento) || $datos_recibidos->id_alimento==null || !isset($datos_recibidos->id_comida) || $datos_recibidos->id_comida==null || !isset($datos_recibidos->id_porcion) || $datos_recibidos->id_porcion==null|| !isset($datos_recibidos->cantidad) || $datos_recibidos->cantidad==null) {
			die_por_fallo_en_sintaxis_peticion();
	}
	
	$consulta_insert = "INSERT INTO `comida_alimento_porcion` (`id_alimento`, `id_comida`, `id_porcion`,`cantidad`) 
				VALUES ('$datos_recibidos->id_alimento', '$datos_recibidos->id_comida', '$datos_recibidos->id_porcion', '$datos_recibidos->cantidad');";
	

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

	// Exigimos todos los datos y admitimos nulos para los opcionales
	if (!isset($datos_recibidos->id_alimento) || $datos_recibidos->id_alimento==null || !isset($datos_recibidos->id_comida) || $datos_recibidos->id_comida==null || !isset($datos_recibidos->id_porcion) || $datos_recibidos->id_porcion==null || !isset($datos_recibidos->cantidad) || $datos_recibidos->cantidad==null) {
		die_por_fallo_en_sintaxis_peticion();
	}
	
	$consulta_update ="UPDATE `comida_alimento_porcion` SET `cantidad` = '$datos_recibidos->cantidad' WHERE `id_alimento` = '$datos_recibidos->id_alimento' AND `id_comida` = '$datos_recibidos->id_comida' AND `id_porcion` = '$datos_recibidos->id_porcion'";
	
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
	
	if (count($_GET)==4 && isset($id_alimento) &&  $id_alimento!=null && isset($id_comida) &&  $id_comida!=null && isset($id_porcion) &&  $id_porcion!=null && isset($cantidad) &&  $cantidad!=null ) {
		$consulta_delete ="DELETE FROM `comida_alimento_porcion` WHERE `id_alimento` = '$id_alimento' AND `id_comida` = '$id_comida' AND `id_porcion` = '$id_porcion' AND `cantidad` = '$cantidad'";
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
			// Búsqueda por id_alimento. Dato enviado en el URL (método GET).
	elseif (count($_GET)==1 && isset($id_alimento) && $id_alimento!=null) {
	 $where= " WHERE id_alimento ='$id_alimento' ";
	}
			// Búsqueda por id_comida. Dato enviado en el URL (método GET).
	elseif (count($_GET)==1 && isset($id_comida) && $id_comida!=null) {
		$where= " WHERE id_comida ='$id_comida' ";
	}
			// Búsqueda por id_porcion. Dato enviado en el URL (método GET).
	elseif (count($_GET)==1 && isset($id_porcion) && $id_porcion!=null) {
		$where= " WHERE id_porcion ='$id_porcion' ";
	}
			// Búsqueda por id_alimento, id_comida e id_porcion. Dato enviados en el URL.
	elseif (count($_GET)==3 && isset($id_alimento) &&  $id_alimento!=null && isset($id_comida) && $id_comida!=null && isset($id_porcion) && $id_porcion!=null) {
	 $where = " WHERE id_alimento='$id_alimento' AND id_comida='$id_comida' AND id_porcion='$id_porcion'";
	}
	else {
		die_por_fallo_en_sintaxis_peticion();
	}

	$consulta = "SELECT * FROM `comida_alimento_porcion` $where order by id_alimento, id_comida, id_porcion"; 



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
