<?php
require_once __DIR__ . '/db_config.php';
$User = $_POST["User"];
$Imei = $_POST["Imei"];
$Level = "0";
$Rechte = "standard";
$con=mysqli_connect(DB_SERVER, DB_USER, DB_PASSWORD, DB_DATABASE);
// Check connection
if (mysqli_connect_errno())
{
$response["success"] = 0;
 $response["message"] = "Database Error!";
die(json_encode($response));
}
try{

mysqli_query($con,"INSERT INTO `users`(`user`, `imei`, `name`, `lvl`, `rechte`) VALUES ('$User','$Imei','$User','$Level','$Rechte')");
    // The historical points seed contained device identifiers and was removed.
$response["success"] = 1;
 $response["message"] = $User;
die(json_encode($response));
}
catch(Exception $e){
$response["success"] = 0;
 $response["message"] = "Cannot Add";
die(json_encode($response));
}
mysqli_close($con);

?>
