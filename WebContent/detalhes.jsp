<%@ page import='model.Livro' %>
<%
Livro l = (Livro) request.getAttribute("livro");
%>
<html><head><meta charset="UTF-8"><title>Detalhes</title></head><body>
<h2><%=l.getTitulo()%></h2>
<img src="<%=l.getImagem()%>" width="200"><br>
Autor: <%=l.getAutor()%><br>
Ano: <%=l.getAno()%><br>
Gênero: <%=l.getGenero()%><br>
Sinopse: <%=l.getSinopse()%><br>
<p><a href="livros?acao=listar">Voltar</a></p>
</body></html>
