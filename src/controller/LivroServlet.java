package controller;
import model.Livro;
import model.LivroDAO;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
@WebServlet("/livros")
public class LivroServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private LivroDAO dao;
    @Override
    public void init() {
        dao = new LivroDAO();
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String acao = request.getParameter("acao");
        if (acao == null) acao = "listar";
        switch (acao) {
            case "novo":
                request.getRequestDispatcher("cadastro.jsp").forward(request, response);
                break;
            case "inserir":
                inserir(request, response);
                break;
            case "editar":
                mostrarFormularioEdicao(request, response);
                break;
            case "atualizar":
                atualizar(request, response);
                break;
            case "excluir":
                excluir(request, response);
                break;
            case "detalhes":
                mostrarDetalhes(request, response);
                break;
            case "buscar":
                buscar(request, response);
                break;
            default:
                listar(request, response);
                break;
        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
    private void listar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Livro> lista = dao.listar();
        request.setAttribute("listaLivros", lista);
        request.getRequestDispatcher("listar.jsp").forward(request, response);
    }
    private void inserir(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Livro l = new Livro();
        l.setTitulo(request.getParameter("titulo"));
        l.setAutor(request.getParameter("autor"));
        l.setAno(parseIntSafe(request.getParameter("ano")));
        l.setGenero(request.getParameter("genero"));
        l.setSinopse(request.getParameter("sinopse"));
        l.setImagem(request.getParameter("imagem"));
        dao.adicionar(l);
        response.sendRedirect("livros?acao=listar");
    }
    private void mostrarFormularioEdicao(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = parseIntSafe(request.getParameter("id"));
        Livro livro = dao.buscarPorId(id);
        request.setAttribute("livro", livro);
        request.getRequestDispatcher("editar.jsp").forward(request, response);
    }
    private void atualizar(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Livro l = new Livro();
        l.setId(parseIntSafe(request.getParameter("id")));
        l.setTitulo(request.getParameter("titulo"));
        l.setAutor(request.getParameter("autor"));
        l.setAno(parseIntSafe(request.getParameter("ano")));
        l.setGenero(request.getParameter("genero"));
        l.setSinopse(request.getParameter("sinopse"));
        l.setImagem(request.getParameter("imagem"));
        dao.atualizar(l);
        response.sendRedirect("livros?acao=listar");
    }
    private void excluir(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = parseIntSafe(request.getParameter("id"));
        dao.excluir(id);
        response.sendRedirect("livros?acao=listar");
    }
    private void mostrarDetalhes(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = parseIntSafe(request.getParameter("id"));
        Livro livro = dao.buscarPorId(id);
        request.setAttribute("livro", livro);
        request.getRequestDispatcher("detalhes.jsp").forward(request, response);
    }
    private void buscar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String termo = request.getParameter("termo");
        List<Livro> resultado = dao.buscar(termo == null ? "" : termo);
        request.setAttribute("listaLivros", resultado);
        request.getRequestDispatcher("listar.jsp").forward(request, response);
    }
    private int parseIntSafe(String s) {
        try { return Integer.parseInt(s); } catch (Exception e) { return 0; }
    }
}
