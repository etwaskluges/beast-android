<?php
require_once __DIR__ . '/db_config.php';
  
/* 
 * Following code will get single product details 
 * A product is identified by product id (pid) 
 */ 
  
// array for JSON response 
$response = array(); 
  
// include db connect class 
require_once __DIR__ . '/db_connect.php'; 
  
// connecting to db 
$db = new DB_CONNECT(); 
//id lvl  
// check for post data 
if (isset($_GET["id"])&&isset($_GET["lvl"])) { 
    $id = $_GET['id']; 
    $lvl = $_GET['lvl'];
  
    // get a product from products table 
    $result = mysql_query("UPDATE `users` SET `lvl`= '$lvl' WHERE `id`='$id'"); 
    
  
    if (!empty($result)) { 
        
            // Success Maybe
            $response["success"] = 1; 
            $response["message"] = "Maybe"; 
  
            // echo no users JSON 
            echo json_encode($response); 
        } else { 
        // no product found 
        $response["success"] = 0; 
        $response["message"] = "No product found"; 
  
        // echo no users JSON 
        echo json_encode($response); 
    }
    } else { 
    // required field is missing 
    $response["success"] = 0; 
    $response["message"] = "Required field(s) is missing"; 
  
    // echoing JSON response 
    echo json_encode($response); 
} 
?>
