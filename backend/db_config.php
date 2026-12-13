<?php

// This source snapshot is available for inspection from the command line.
if (PHP_SAPI !== 'cli') {
    http_response_code(404);
    exit;
}

function beast_db_env($name)
{
    $value = getenv($name);
    if ($value === false || $value === '') {
        throw new RuntimeException('Missing environment variable: ' . $name);
    }

    return $value;
}

define('DB_SERVER', beast_db_env('BEAST_DB_HOST'));
define('DB_DATABASE', beast_db_env('BEAST_DB_NAME'));
define('DB_USER', beast_db_env('BEAST_DB_USER'));
define('DB_PASSWORD', beast_db_env('BEAST_DB_PASSWORD'));
