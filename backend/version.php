<?php
require_once __DIR__ . '/db_config.php';
$Imei = $_POST["Imei"];
$Vers = $_POST["Vers"];

$con=mysqli_connect(DB_SERVER, DB_USER, DB_PASSWORD, DB_DATABASE);
// Check connection
if (mysqli_connect_errno())
{
$response["success"] = 0;
 $response["message"] = "Database Error!";
die(json_encode($response));
}
try{

mysqli_query($con,"UPDATE `users` SET `version`= '$Vers' WHERE `imei`='$Imei'");
$response["success"] = 1;
 $response["message"] = "Nice done!";
die(json_encode($response));
}
catch(Exception $e){
$response["success"] = 0;
 $response["message"] = "Cannot Add";
die(json_encode($response));
}
mysqli_close($con);

?>
