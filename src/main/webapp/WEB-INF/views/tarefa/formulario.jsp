<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Nova Tarefa</title>
</head>
<body>
    <form action="/fj21-tarefas/adicionaTarefa" method="post">
        <label for="descricao">Descrição:</label>
        <input type="text" name="descricao" id="descricao" required />
        <input type="submit" value="Adicionar" />
    </form>
</body>
</html>