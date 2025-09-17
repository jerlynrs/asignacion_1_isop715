<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Desglose de Monto</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #74ebd5 0%, #ACB6E5 100%);
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }
        .container {
            background: white;
            padding: 25px;
            border-radius: 15px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.2);
            text-align: center;
            width: 350px;
        }
        h1 {
            color: #333;
        }
        input[type="number"] {
            padding: 10px;
            width: 80%;
            border: 2px solid #4e8cff;
            border-radius: 10px;
            margin-bottom: 15px;
        }
        button {
            padding: 10px 20px;
            background: #4e8cff;
            color: white;
            border: none;
            border-radius: 10px;
            cursor: pointer;
            transition: 0.3s;
        }
        button:hover {
            background: #366ed8;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>Desglose de Monto</h1>
    <h3>JERLYN RODRIGUEZ - A00113235</h3>
    <form action="desglose" method="post">
        <input type="number" name="monto" required>
        <button type="submit">Desglosar</button>
    </form>

</div>
</body>
</html>
