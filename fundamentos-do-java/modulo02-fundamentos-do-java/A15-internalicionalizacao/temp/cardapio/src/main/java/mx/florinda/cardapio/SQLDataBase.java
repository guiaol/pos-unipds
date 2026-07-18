package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SQLDataBase implements Database {

    @Override
    public List<ItemCardapio> listaDeItensCardapio() {
        List<ItemCardapio> itens = new ArrayList<>();

        String sql = "SELECT id, nome, descricao, categoria, preco, preco_promocional FROM item_cardapio ic";

        try(Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cardapio", "root", "senha123");
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();) {

            while(rs.next()) {
                long id = rs.getLong("id");
                String nome = rs.getString("nome");
                String descricao = rs.getString("descricao");
                String categoriaStr = rs.getString("categoria");
                BigDecimal preco = rs.getBigDecimal("preco");
                BigDecimal precoPromocional = rs.getBigDecimal("preco_promocional");

                ItemCardapio.CategoriaCardapio categoria = ItemCardapio.CategoriaCardapio.valueOf(categoriaStr);
                var itemCardapio = new ItemCardapio(id, nome, descricao, categoria, preco, precoPromocional);

                itens.add(itemCardapio);
            }

            return itens;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int totalItensCardapio() {
        String sql = "SELECT count(*) from item_cardapio";

        try(Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cardapio", "root", "senha123");
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();) {

            int total = 0;
            if(rs.next()) {
                total = rs.getInt(1);
            }
            return total;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void adicionarItemCardapio(ItemCardapio itemCardapio) {
        String sql = "INSERT INTO item_cardapio (id, nome, descricao, categoria, preco, preco_promocional) " +
                "values(?, ?, ?, ?, ?, ?)";

        try(Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cardapio", "root", "senha123");
            PreparedStatement ps = connection.prepareStatement(sql);) {

            ps.setLong(1, itemCardapio.id());
            ps.setString(2, itemCardapio.nome());
            ps.setString(3, itemCardapio.descricao());
            ps.setString(4, itemCardapio.categoria().name());
            ps.setBigDecimal(5, itemCardapio.preco());
            ps.setBigDecimal(6, itemCardapio.precocomDesconto());

            ps.execute();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }



    }

    /**
     * DESAFIO !!!!!
     *
     * - GET /itens-cardapio/{id} - Detalha os dados de um item do cardapio
     * - DELETE /itens-cardapio/{id} - Remove um item do cardapio
     * - PATCH /itens-cardapio/{id} - Altera o preco de um item do cardapio enviando o novo preco no corpo da requisicao
     */
    @Override
    public Optional<ItemCardapio> itemCardapioPorId(long itemId) {
        String sql = "SELECT id, nome, descricao, categoria, preco, preco_promocional FROM item_cardapio ic WHERE id = ?";

        try(Connection connection = ConnectionFactory.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, itemId);

            try(ResultSet rs = ps.executeQuery();) {
                while(rs.next()) {
                    long id = rs.getLong("id");
                    String nome = rs.getString("nome");
                    String descricao = rs.getString("descricao");
                    String categoriaStr = rs.getString("categoria");
                    BigDecimal preco = rs.getBigDecimal("preco");
                    BigDecimal precoPromocional = rs.getBigDecimal("preco_promocional");

                    ItemCardapio.CategoriaCardapio categoria = ItemCardapio.CategoriaCardapio.valueOf(categoriaStr);
                    return Optional.of(new ItemCardapio(id, nome, descricao, categoria, preco, precoPromocional));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return Optional.empty();
    }

    @Override
    public boolean removerItemCardapio(Long idParaRemover) {
        String sql = "DELETE FROM item_cardapio ic WHERE id = ?";

        try(Connection connection = ConnectionFactory.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, idParaRemover);

            int rowsDeleted = ps.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean alterarPrecoItemCardapio(Long itemId, BigDecimal novoPreco) {
        String sql = "UPDATE item_cardapio set preco = ? where id = ?";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setBigDecimal(1, novoPreco);
            ps.setLong(2, itemId);

            int rowsUpdated = ps.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
