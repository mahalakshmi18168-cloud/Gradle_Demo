<?php
// File to store visitor count
$file = "counter.txt";

// Check if file exists
if (!file_exists($file)) {
    file_put_contents($file, 0);
}

// Read current count
$count = (int)file_get_contents($file);

// Increment count
$count++;

// Save updated count
file_put_contents($file, $count);
?>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Visitor Counter</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
<div class="container">
    <h1>Welcome to Our Website</h1>
    <h2>Number of Visitors:</h2>
    <p class="count"><?php echo $count; ?></p>
</div>
</body>
</html>
