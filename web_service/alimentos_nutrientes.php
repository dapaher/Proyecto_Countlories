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
	if (!isset($datos_recibidos->id_alimento) || $datos_recibidos->id_alimento==null || !isset($datos_recibidos->id_nutriente) || $datos_recibidos->id_nutriente==null|| !isset($datos_recibidos->valor) || $datos_recibidos->valor==null) {
			die_por_fallo_en_sintaxis_peticion();
	}
	
	$consulta_insert = "INSERT INTO `alimentos_nutrientes` (`id_alimento`, `id_nutriente`, `valor`) 
				VALUES ('$datos_recibidos->id_alimento', '$datos_recibidos->id_nutriente', $valor);";
	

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
	if (!isset($datos_recibidos->id_alimento) || $datos_recibidos->id_alimento==null || !isset($datos_recibidos->id_nutriente) || $datos_recibidos->id_nutriente==null|| !isset($datos_recibidos->valor) || $datos_recibidos->valor==null) {
		die_por_fallo_en_sintaxis_peticion();
	}
	
	$consulta_update ="UPDATE `alimentos_nutrientes` SET `valor` = '$datos_recibidos->valor' WHERE `id_alimento` = '$datos_recibidos->id_alimento' AND `id_nutriente` = '$datos_recibidos->id_nutriente'";
	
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
	
	if (count($_GET)==2 && isset($id_alimento) &&  $id_alimento!=null && isset($id_nutriente) &&  $id_nutriente!=null ) {
		$consulta_delete ="DELETE FROM `alimentos_nutrientes` WHERE `id_alimento` = '$id_alimento' AND `id_nutriente` = '$id_nutriente'";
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
			// Búsqueda por id_nutriente. Dato enviado en el URL (método GET).
	elseif (count($_GET)==1 && isset($id_nutriente) && $id_nutriente!=null) {
		$where= " WHERE id_nutriente ='$id_nutriente' ";
	   }
			// Búsqueda por id_alimento y id_nutriente. Dato enviados en el URL.
	elseif (count($_GET)==2 && isset($id_alimento) &&  $id_alimento!=null && isset($id_nutriente) && $id_nutriente!=null) {
	 $where = " WHERE id_alimento='$id_alimento' AND id_nutriente='$id_nutriente'";
	}
	else {
		die_por_fallo_en_sintaxis_peticion();
	}

	$consulta = "SELECT * FROM `alimentos_nutrientes` $where order by id_alimento, id_nutriente"; 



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
