<%@ page import='model.Livro' %>
<%
Livro l = (Livro) request.getAttribute("livro");
%>
<html><head><meta charset="UTF-8"><title>Editar</title></head><body>
<h2>Editar Livro</h2>
<form method="get" action="livros">
<input type="hidden" name="acao" value="atualizar">
<input type="hidden" name="id" value="<%=l.getId()%>">
Título:<input name="titulo" value="<%=l.getTitulo()%>"><br>
Autor:<input name="autor" value="<%=l.getAutor()%>"><br>
Ano:<input name="ano" value="<%=l.getAno()%>"><br>
Gênero:<input name="genero" value="<%=l.getGenero()%>"><br>
Sinopse:<textarea name="sinopse"><%=l.getSinopse()%></textarea><br>
Imagem:<input name="imagem" value="<%=l.getImagem()%>"><br>
<button>Atualizar</button></form>
<p><a href="livros?acao=listar">Voltar</a></p>
</body></html>
