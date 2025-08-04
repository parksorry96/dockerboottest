<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>메인화면</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/style.css"/>
</head>
<body>
    <h1>나의 boot화면</h1>


    <script>
        const server=new WebSocket("ws://localhost:9999/chatting");
        server.onopen=(data)=>{
            console.log(data);
        }
        server.onmessage=(data)=>{
            console.log(data);
        }
    </script>
</body>
</html>
