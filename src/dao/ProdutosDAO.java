package dao;

import dto.ProdutosDTO;
import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;

public class ProdutosDAO {

    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();

    public void cadastrarProduto(ProdutosDTO produto) {

        if (produto.getNome() == null || produto.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto não pode estar vazio!");
        }

        if (produto.getValor() == null || produto.getValor() <= 0) {
            throw new IllegalArgumentException("O valor do produto precisa ser maior que zero!");
        }

        if (produto.getStatus() == null || produto.getStatus().isEmpty()) {
            throw new IllegalArgumentException("O status do produto não pode estar vazio!");
        }

        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        conn = new conectaDAO().connectDB();

        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, produto.getNome().trim());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());
            prep.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Erro ao conectar: " + ex.getMessage());
            throw new RuntimeException("Ocorreu um Erro ao cadastrar o produto no banco de dados!", ex);
        } finally {
            try {
                if (prep != null) {
                    prep.close();
                }
            } catch (SQLException ex) {
                System.out.println("Erro ao fechar PreparedStatement: " + ex.getMessage());
            }

            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                System.out.println("Erro ao fechar conexão: " + ex.getMessage());
            }
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {
        ArrayList<ProdutosDTO> listagem = new ArrayList<>();

        String sql = "SELECT id, nome, valor, status FROM produtos";
        conn = new conectaDAO().connectDB();

        try {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados!");
            }

            prep = conn.prepareStatement(sql);
            resultset = prep.executeQuery();

            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                listagem.add(produto);
            }

        } catch (SQLException ex) {
            System.out.println("Erro ao listar produtos: " + ex.getMessage());
            throw new RuntimeException("Erro ao consultar produtos no banco de dados!", ex);

        } finally {

            try {
                if (resultset != null) {
                    resultset.close();
                }
            } catch (SQLException ex) {
                System.out.println("Erro ao fechar ResultSet: " + ex.getMessage());
            }

            try {
                if (prep != null) {
                    prep.close();
                }
            } catch (SQLException ex) {
                System.out.println("Erro ao fechar PreparedStatement: " + ex.getMessage());
            }

            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                System.out.println("Erro ao fechar conexão: " + ex.getMessage());
            }
        }
        return listagem;
    }

    public void venderProduto(int id) {

        String sql = "UPDATE produtos SET status = ? WHERE id = ?";

        conn = new conectaDAO().connectDB();

        try {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados!");
            }
            prep = conn.prepareStatement(sql);
            prep.setString(1, "Vendido");
            prep.setInt(2, id);
            prep.executeUpdate();

        } catch (SQLException ex) {
            System.out.println("Erro ao vender produto: " + ex.getMessage());
            throw new RuntimeException("Erro ao realizar venda do produto!", ex);

        } finally {

            try {
                if (prep != null) {
                    prep.close();
                }
            } catch (SQLException ex) {
                System.out.println("Erro ao fechar PreparedStatement: " + ex.getMessage());
            }

            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                System.out.println("Erro ao fechar conexão: " + ex.getMessage());
            }
        }
    }

    public ArrayList<ProdutosDTO> listarProdutosVendidos() {
        ArrayList<ProdutosDTO> listagem = new ArrayList<>();
        String sql = "SELECT id, nome, valor, status FROM produtos WHERE status = ?";
        conn = new conectaDAO().connectDB();

        try {
            if (conn == null) {
                throw new SQLException("Não foi possível conectar ao banco de dados!");
            }

            prep = conn.prepareStatement(sql);
            prep.setString(1, "Vendido");
            resultset = prep.executeQuery();

            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                listagem.add(produto);
            }

        } catch (SQLException ex) {
            System.out.println("Ocorreu um Erro ao listar produtos vendidos: " + ex.getMessage());
            throw new RuntimeException("Ocorreu um Erro ao consultar produtos vendidos no banco de dados!", ex);

        } finally {
            try {
                if (resultset != null) {
                    resultset.close();
                }
                if (prep != null) {
                    prep.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                System.out.println("Erro ao fechar conexão: " + ex.getMessage());
            }
        }
        return listagem;
    }

}
