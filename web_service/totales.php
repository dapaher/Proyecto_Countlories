<?php 
require("conexion.php");

$_GET = sanarDatos($conexion,$_GET);
extract($_GET);
if (count($_GET)==2 && isset($id_usuario) && $id_usuario!=null && isset($fecha) && $fecha!=null) {
	$filtro= "SELECT id FROM `comidas` WHERE id_usuario=$id_usuario and fecha='$fecha'";
}

else {
	die_por_fallo_en_sintaxis_peticion();
}

$consulta = "SELECT id_comida, sum(valor_calculado) as valor_calculado, id_nutriente FROM `vnutrientescomida` where id_comida in ($filtro) group by id_nutriente order by id_nutriente;";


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
