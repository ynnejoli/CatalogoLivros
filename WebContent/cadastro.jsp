<html><head><meta charset="UTF-8"><title>Cadastrar</title></head><body>
<h2>Cadastrar Livro</h2>
<form method="get" action="livros">
<input type="hidden" name="acao" value="inserir">
Título:<input name="titulo"><br>
Autor:<input name="autor"><br>
Ano:<input name="ano"><br>
Gênero:<input name="genero"><br>
Sinopse:<textarea name="sinopse"></textarea><br>
Imagem (ex: imagens/habitos-atomicos.jpg):<input name="imagem"><br>
<button>Salvar</button></form>
<p><a href="livros?acao=listar">Voltar</a></p>
</body></html>
