package vendas;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.Scanner;

import vendas.dao.CategoriaDAO;
import vendas.dao.ClienteDAO;
import vendas.dao.CompraDAO;
import vendas.dao.Conexao;
import vendas.dao.FornecedorDAO;
import vendas.dao.ProdutoDAO;
import vendas.dao.VendaDAO;
import vendas.model.CategoriaModel;
import vendas.model.ClienteModel;
import vendas.model.CompraModel;
import vendas.model.FornecedorModel;
import vendas.model.ProdutoModel;
import vendas.model.VendaModel;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Connection conn = null;

        try {
            conn = Conexao.getConnection();

            int op;

            do {
                System.out.println("\n===== MENU =====");
                System.out.println("\n1-Cliente \n2-Categoria \n3-Compra \n4-Venda \n5-Produto \n6-Fornecedor \n7-Sair");
                System.out.println("\n================");

                op = sc.nextInt();

                switch (op) {
                    case 1: menuCliente(sc, conn); break;
                    case 2: menuCategoria(sc, conn); break;
                    case 3: menuCompra(sc, conn); break;
                    case 4: menuVenda(sc, conn); break;
                    case 5: menuProduto(sc, conn); break;
                    case 6: menuFornecedor(sc, conn); break;
                }

            } while (op != 7);

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            Conexao.fecharConexao();
            sc.close();
        }
    }

    // ================= CLIENTE =================
    static void menuCliente(Scanner sc, Connection conn) {
        ClienteDAO dao = new ClienteDAO();
        int op;

        do {
            System.out.println("\nCLIENTE: \n1-Salvar \n2-Alterar \n3-Excluir \n4-Pesquisar \n5-Sair\n");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Nome: "); String nome = sc.nextLine();
                    System.out.print("CPF: "); String cpf = sc.nextLine();
                    System.out.print("RG: "); String rg = sc.nextLine();
                    System.out.print("Endereço: "); String end = sc.nextLine();
                    System.out.print("Telefone: "); String tel = sc.nextLine();

                    dao.salvar(new ClienteModel(id, nome, cpf, rg, end, tel), conn);
                    break;

                case 2:
                    System.out.print("ID: "); id = sc.nextInt(); sc.nextLine();
                    System.out.print("Novo nome: "); nome = sc.nextLine();
                    System.out.print("CPF: "); cpf = sc.nextLine();
                    System.out.print("RG: "); rg = sc.nextLine();
                    System.out.print("Endereço: "); end = sc.nextLine();
                    System.out.print("Telefone: "); tel = sc.nextLine();

                    dao.alterar(new ClienteModel(id, nome, cpf, rg, end, tel), conn);
                    break;

                case 3:
                    System.out.print("ID: ");
                    dao.excluir(sc.nextInt(), conn);
                    break;

                case 4:
                    System.out.print("ID: ");
                    System.out.println(dao.pesquisar(sc.nextInt(), conn));
                    break;
            }
        } while (op != 5);
    }

    // ================= CATEGORIA =================
    static void menuCategoria(Scanner sc, Connection conn) {
        CategoriaDAO dao = new CategoriaDAO();
        int op;

        do {
            System.out.println("\nCATEGORIA: \n1-Salvar \n2-Alterar \n3-Excluir \n4-Pesquisar \n5-Sair\n");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Nome: "); String nome = sc.nextLine();
                    dao.salvar(new CategoriaModel(id, nome), conn);
                    break;

                case 2:
                    System.out.print("ID: "); id = sc.nextInt(); sc.nextLine();
                    System.out.print("Nome: "); nome = sc.nextLine();
                    dao.alterar(new CategoriaModel(id, nome), conn);
                    break;

                case 3:
                    System.out.print("ID: ");
                    dao.excluir(sc.nextInt(), conn);
                    break;

                case 4:
                    System.out.print("ID: ");
                    System.out.println(dao.pesquisar(sc.nextInt(), conn));
                    break;
            }
        } while (op != 5);
    }

    // ================= FORNECEDOR =================
    static void menuFornecedor(Scanner sc, Connection conn) {
        FornecedorDAO dao = new FornecedorDAO();
        int op;

        do {
            System.out.println("\nFORNECEDOR: \n1-Salvar \n2-Alterar \n3-Excluir \n4-Pesquisar \n5-Sair\n");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Nome fantasia: "); String nf = sc.nextLine();
                    System.out.print("Razão social: "); String rs = sc.nextLine();
                    System.out.print("CNPJ: "); String cnpj = sc.nextLine();

                    dao.salvar(new FornecedorModel(id, nf, rs, cnpj), conn);
                    break;

                case 2:
                    System.out.print("ID: "); id = sc.nextInt(); sc.nextLine();
                    System.out.print("Nome fantasia: "); nf = sc.nextLine();
                    System.out.print("Razão social: "); rs = sc.nextLine();
                    System.out.print("CNPJ: "); cnpj = sc.nextLine();

                    dao.alterar(new FornecedorModel(id, nf, rs, cnpj), conn);
                    break;

                case 3:
                    System.out.print("ID: ");
                    dao.excluir(sc.nextInt(), conn);
                    break;

                case 4:
                    System.out.print("ID: ");
                    System.out.println(dao.pesquisar(sc.nextInt(), conn));
                    break;
            }
        } while (op != 5);
    }

    // ================= PRODUTO =================
    static void menuProduto(Scanner sc, Connection conn) {
        ProdutoDAO dao = new ProdutoDAO();
        int op;

        do {
            System.out.println("\nPRODUTO: \n1-Salvar \n2-Alterar \n3-Excluir \n4-Pesquisar \n5-Sair\n");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Nome: "); String nome = sc.nextLine();
                    System.out.print("Preço médio: "); double preco = sc.nextDouble();
                    System.out.print("Estoque: "); double est = sc.nextDouble();
                    System.out.print("Ult compra: "); double uc = sc.nextDouble();
                    System.out.print("Ult venda: "); double uv = sc.nextDouble();
                    System.out.print("Categoria ID: "); int catId = sc.nextInt();

                    CategoriaModel cat = new CategoriaModel(catId, "");
                    dao.salvar(new ProdutoModel(id, nome, preco, est, uc, uv, cat, null), conn);
                    break;

                case 2:
                    System.out.println("Alterar igual salvar");
                    break;

                case 3:
                    System.out.print("ID: ");
                    dao.excluir(sc.nextInt(), conn);
                    break;

                case 4:
                    System.out.print("ID: ");
                    System.out.println(dao.pesquisar(sc.nextInt(), conn));
                    break;
            }
        } while (op != 5);
    }

    // ================= COMPRA =================
    static void menuCompra(Scanner sc, Connection conn) {
        CompraDAO dao = new CompraDAO();
        int op;

        do {
            System.out.println("\nCOMPRA: \n1-Salvar \n2-Alterar \n3-Excluir \n4-Pesquisar \n5-Sair\n");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    System.out.print("ID: "); int id = sc.nextInt();
                    System.out.print("Valor: "); double valor = sc.nextDouble();

                    dao.salvar(new CompraModel(id, new Date(), valor), conn);
                    break;

                case 2:
                    System.out.println("Alterar igual salvar");
                    break;

                case 3:
                    System.out.print("ID: ");
                    dao.excluir(sc.nextInt(), conn);
                    break;

                case 4:
                    System.out.print("ID: ");
                    System.out.println(dao.pesquisar(sc.nextInt(), conn));
                    break;
            }
        } while (op != 5);
    }

    // ================= VENDA =================
    static void menuVenda(Scanner sc, Connection conn) {
        VendaDAO dao = new VendaDAO();
        int op;

        do {
            System.out.println("\nVENDA: \n1-Salvar \n2-Alterar \n3-Excluir \n4-Pesquisar \n5-Sair\n");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    System.out.print("ID: "); int id = sc.nextInt();
                    System.out.print("Valor: "); double valor = sc.nextDouble();
                    System.out.print("Cliente ID: "); int cliId = sc.nextInt();

                    ClienteModel cliente = new ClienteModel(cliId, "", "", "", "", "");
                    dao.salvar(new VendaModel(id, new Date(), valor, null, cliente), conn);
                    break;

                case 2:
                    System.out.println("Alterar igual salvar");
                    break;

                case 3:
                    System.out.print("ID: ");
                    dao.excluir(sc.nextInt(), conn);
                    break;

                case 4:
                    System.out.print("ID: ");
                    System.out.println(dao.pesquisar(sc.nextInt(), conn));
                    break;
            }
        } while (op != 5);
    }
}