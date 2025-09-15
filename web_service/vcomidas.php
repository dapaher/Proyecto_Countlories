<?php 
require("conexion.php");

$_GET = sanarDatos($conexion,$_GET);
extract($_GET);
//Como solo vamos a usar la vista teniendo en cuenta el id_comida ponemos solo esta opción
if (count($_GET)==1 && isset($id_comida) && $id_comida!=null) {
	$where= " WHERE id_comida ='$id_comida' ";
}

else {
	die_por_fallo_en_sintaxis_peticion();
}

$consulta = "SELECT * FROM `vcomidas` $where order by nombre"; 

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


?>
