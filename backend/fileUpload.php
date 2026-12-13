<?php
require_once __DIR__ . '/db_config.php';
   if(isset($_FILES['uploadedfile'])){
      $errors= array();
      $file_name = $_FILES['uploadedfile']['name'];
      $file_size = $_FILES['uploadedfile']['size'];
      $file_tmp = $_FILES['uploadedfile']['tmp_name'];
      $file_type = $_FILES['uploadedfile']['type'];
      $file_ext=strtolower(end(explode('.',$_FILES['uploadedfile']['name'])));
      
      $expensions= array("php","html","jar");
      
      if(in_array($file_ext,$expensions)=== true){
         $errors[]="extension not allowed, please choose a JPEG or PNG file.";
      }
      
	$i = 2;
	while(file_exists('uploads/'.$actual_name))
	{           
    $actual_name = (string)$file_name."-".$i;
    $name = $actual_name;
    $i++;
	}
      
      if(empty($errors)==true) {
         move_uploaded_file($file_tmp,"uploads/".$name);
         echo "Success";
      }else{
         echo "fail";
      }
   }
?>

