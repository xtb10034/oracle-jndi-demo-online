<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Name Display</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .name-display {
            padding: 20px;
            background: #f0f0f0;
            border-radius: 5px;
            font-size: 1.2em;
            color: #0066cc;
        }
    </style>
</head>
<body>
    <h1>Name Retrieved from Oracle Database:</h1>
    <div class="name-display">
        ${name}
    </div>
    <a href="getName">查询</a>
</body>
</html>