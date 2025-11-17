package model;
import util.Conexao;
import java.sql.*;
import java.util.*;
public class LivroDAO {
    public void adicionar(Livro l){
        String sql = "INSERT INTO livro (titulo, autor, ano, genero, sinopse, imagem) VALUES (?,?,?,?,?,?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, l.getTitulo());
            stmt.setString(2, l.getAutor());
            stmt.setInt(3, l.getAno());
            stmt.setString(4, l.getGenero());
            stmt.setString(5, l.getSinopse());
            stmt.setString(6, l.getImagem());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<Livro> listar(){
        List<Livro> lista = new ArrayList<>();
        String sql = "SELECT * FROM livro ORDER BY titulo";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Livro(rs.getInt("id"), rs.getString("titulo"), rs.getString("autor"), rs.getInt("ano"), rs.getString("genero"), rs.getString("sinopse"), rs.getString("imagem")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    public Livro buscarPorId(int id){
        String sql = "SELECT * FROM livro WHERE id = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Livro(rs.getInt("id"), rs.getString("titulo"), rs.getString("autor"), rs.getInt("ano"), rs.getString("genero"), rs.getString("sinopse"), rs.getString("imagem"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public void atualizar(Livro l){
        String sql = "UPDATE livro SET titulo=?, autor=?, ano=?, genero=?, sinopse=?, imagem=? WHERE id=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, l.getTitulo());
            stmt.setString(2, l.getAutor());
            stmt.setInt(3, l.getAno());
            stmt.setString(4, l.getGenero());
            stmt.setString(5, l.getSinopse());
            stmt.setString(6, l.getImagem());
            stmt.setInt(7, l.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void excluir(int id){
        String sql = "DELETE FROM livro WHERE id = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<Livro> buscar(String termo){
        List<Livro> lista = new ArrayList<>();
        String sql = "SELECT * FROM livro WHERE titulo LIKE ? OR autor LIKE ? ORDER BY titulo";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            String filtro = "%" + termo + "%";
            stmt.setString(1, filtro);
            stmt.setString(2, filtro);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Livro(rs.getInt("id"), rs.getString("titulo"), rs.getString("autor"), rs.getInt("ano"), rs.getString("genero"), rs.getString("sinopse"), rs.getString("imagem")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
