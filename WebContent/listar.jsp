<%@ page import="model.Livro, java.util.*" %>
<html><head><meta charset="UTF-8"><title>Catálogo</title></head><body>
<h2>Catálogo de Livros</h2>
<form method="get" action="livros"><input type="hidden" name="acao" value="buscar"><input name="termo"><button>Buscar</button></form>
<p><a href="livros?acao=novo">Cadastrar novo livro</a></p>
<table border="1"><tr><th>Capa</th><th>Título</th><th>Autor</th><th>Ano</th><th>Gênero</th><th>Ações</th></tr>
<%
List<Livro> lista = (List<Livro>) request.getAttribute("listaLivros");
if (lista != null) {
    for (Livro l : lista) {
%>
<tr>
<td><img src="<%=l.getImagem()%>" width="80"/></td>
<td><%=l.getTitulo()%></td>
<td><%=l.getAutor()%></td>
<td><%=l.getAno()%></td>
<td><%=l.getGenero()%></td>
<td>
<a href="livros?acao=detalhes&id=<%=l.getId()%>">Detalhes</a> |
<a href="livros?acao=editar&id=<%=l.getId()%>">Editar</a> |
<a href="livros?acao=excluir&id=<%=l.getId()%>" onclick="return confirm('Confirmar exclusão?')">Excluir</a>
</td>
</tr>
<%
    }
}
%>
</table></body></html>
