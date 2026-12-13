<?php
require_once __DIR__ . '/db_config.php';
 
/*
 * Following code will get single user details
 * A user is identified by user id (imei)
 */
 
// array for JSON response
$response = array();
 
// include db connect class
require_once __DIR__ . '/db_connect.php';
 
// connecting to db
$db = new DB_CONNECT();
 
// check for post data
if (isset($_GET["Imei"])) {
    $imei = $_GET['Imei'];
 
    // get a user from users table
    $result = mysql_query("SELECT *FROM users WHERE imei = $imei");
 
    if (!empty($result)) {
        // check for empty result
        if (mysql_num_rows($result) > 0) {
 
            $result = mysql_fetch_array($result);
 
            $user = array();
            $user["id"] = $result["id"];
            $user["name"] = $result["name"];
            $user["imei"] = $result["imei"];
            $user["lvl"] = $result["lvl"];
            $user["rechte"] = $result["rechte"];
            // success
            $response["success"] = 1;
 
            // user node
            $response["user"] = array();
 
            array_push($response["user"], $user);
 
            // echoing JSON response
            echo json_encode($response);
             } 
    else {
        // no user found
        $response["success"] = 0;
        $response["message"] = "No user found";
 
        // echo no users JSON
        echo json_encode($response);
        }
    }}
	if (isset($_GET["rechte"])){
    if ($_GET["rechte"]==="admin") {
         $rechte = $_GET['rechte'];
 
        // get a user from users table
        //$result = mysql_query("SELECT *FROM users");

         //PDO is a extension which  defines a lightweight, consistent interface for accessing databases in PHP.  
        $db=new PDO("mysql:dbname=" . DB_DATABASE . ";host=" . DB_SERVER . ";charset=utf8mb4", DB_USER, DB_PASSWORD);  
        //here prepare the query for analyzing, prepared statements use less resources and thus run faster  
        $row=$db->prepare('select * from users');   

        $row->execute();//execute the query  
        //$json_data=array();//create the array   
        $json_data["user"] = array();
        foreach($row as $rec){//foreach loop  
            $json_array['id']=$rec['id'];    
            $json_array['imei']=$rec['imei'];  
            $json_array['lvl']=$rec['lvl'];  
            $json_array['user']=$rec['name'];
            $json_array['rechte']=$rec['rechte'];  
            $json_array['version']=$rec['version'];  
            //here pushing the values in to an array  
            $json_data["success"] = 1;
 
            // user node
            
    
            //array_push($response, $json_array);
            array_push( $json_data["user"], $json_array);  
            }  
  
        //built in PHP function to encode the data in to JSON format  
        echo json_encode($json_data);   
        /*
            $user["id"] = $row["id"];
            $user["name"] = $row["name"];
            $user["imei"] = $row["imei"];
            $user["lvl"] = $row["lvl"];
            $user["rechte"] = $row["rechte"];
            $user["version"] = $row["version"];
            // success
            $response["success"] = 1;
 
            // user node
            $response["user"] = array();
    
            array_push($response, $user);
            }
            // echoing JSON response
            echo json_encode($response);
            */
        
    } }
else {
    // required field is missing
    $response["success"] = 0;
    $response["message"] = "Required field(s) is missing";
 
    // echoing JSON response
    echo json_encode($response);
}

?>
