package Funcoes;

import dao.IclienteDao;
import usuarios.com.Cliente;

import javax.swing.*;


public class Funcoes {

    private static IclienteDao iclienteDao;



    public static void cadastrarCliente() {
        String dados = JOptionPane.showInputDialog(null,
                "Digite os dados do cliente separados por vírgula, conforme exemplo: " +
                        "Nome,Cpf,Telefone,Endereco,Cidade,Estado",
                "Cadastro", JOptionPane.INFORMATION_MESSAGE);

        if (dados != null && !dados.isBlank()) {
            String[] dadosSeparados = dados.split(",");
            if (dadosSeparados.length == 6) {
                try {
                    String nome = dadosSeparados[0].trim();
                    Long cpf = Long.valueOf(dadosSeparados[1].trim());
                    Long tel = Long.valueOf(dadosSeparados[2].trim());
                    String endereco = dadosSeparados[3].trim();
                    String cidade = dadosSeparados[4].trim();
                    String estado = dadosSeparados[5].trim();

                    Cliente cliente = new Cliente(nome,cpf,tel,endereco,cidade,estado);

                    boolean cadastrado = iclienteDao.cadastra(cliente);
                    if (cadastrado) {
                        JOptionPane.showMessageDialog
                                (null, "Cliente cadastrado com sucesso!");
                    } else {
                        JOptionPane.showMessageDialog
                                (null, "Cliente já cadastrado!");
                    }

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog
                            (null, "CPF ou Telefone inválido! Apenas números.");
                }
            } else {
                JOptionPane.showMessageDialog
                        (null, "Digite todos os 6 campos separados por vírgula.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Operação cancelada.");
        }

    }

    public static void consultarCliente() {
        // Pergunta o CPF ao usuário
        String cpfTexto = JOptionPane.showInputDialog(null,
                "Digite o CPF do cliente para consultar:",
                "Consulta", JOptionPane.INFORMATION_MESSAGE);

        if (cpfTexto != null && !cpfTexto.isBlank()) {
            try {
                //  Converte o CPF para Long
                Long cpf = Long.valueOf(cpfTexto.trim());

                //  Consulta no DAO
                Cliente cliente = iclienteDao.consultar(cpf);

                // Verifica se o cliente existe
                if (cliente != null) {
                    String mensagem = "Cliente encontrado:\n" +
                            "Nome: " + cliente.getNome() + "\n" +
                            "CPF: " + cliente.getCpf() + "\n" +
                            "Telefone: " + cliente.getTel() + "\n" +
                            "Endereço: " + cliente.getEndereco() + "\n" +
                            "Cidade: " + cliente.getCidade() + "\n" +
                            "Estado: " + cliente.getEstado();
                    JOptionPane.showMessageDialog(null, mensagem);
                } else {
                    JOptionPane.showMessageDialog(null, "Cliente não encontrado!");
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "CPF inválido! Digite apenas números.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Operação cancelada.");
        }
    }
   public static void excluirCliente (){

        String cpfTexto = JOptionPane.showInputDialog(null,
                "Digite o CPF do cliente para excluir:",
                "Consulta", JOptionPane.INFORMATION_MESSAGE);
        if (cpfTexto != null &&  ! cpfTexto.isBlank()){

            try {
                long cpf = Long.valueOf(cpfTexto.trim());

                iclienteDao.excluir(cpf);

                JOptionPane.showMessageDialog(null,"CPF excluido com sucesso");

            }catch (NumberFormatException e){
                JOptionPane.showMessageDialog(null,"CPF invalido ! digite apenas numeros");

            }catch (Exception e){
                JOptionPane.showMessageDialog(null,"Erro ao exluir cliente "+ e.getMessage());
            }

        }
    }

    public static void alterarCliente (){


        // Solicita ao usuario o cpf do cliente que deseja alterar

        String cpfTexto = JOptionPane.showInputDialog
                (null,"Digite o cpf que deseja alterar","Alterar Cliente",
                        JOptionPane.INFORMATION_MESSAGE);

        // Se o usuário cancelar ou deixar o campo vazio, encerra o métod

        if (cpfTexto.equals(null) || cpfTexto.trim().isEmpty()){

            JOptionPane.showMessageDialog(null, "Operação cancelada ou CPF incorreto.");
            return;
        }
        try {
            // convertendo o input de string para long
            Long cpf = Long.valueOf(cpfTexto.trim());
            // usa interface para consultar se o cliente existe
            Cliente clienteExitente = iclienteDao.consultar(cpf);

            // se o cliente nao for encontrado, avisa o usuario e encerra
            if (clienteExitente == null ){
                JOptionPane.showMessageDialog(null, "Cliente não encontrado!");

                return;
            }
            // Solicita novos dados (mostrando os valores atuais como padrão)
            String novoNome = JOptionPane.showInputDialog
                    (null,"Novo nome",clienteExitente.getNome());

            String novaCidade = JOptionPane.showInputDialog
                    (null,"Nova cidade",clienteExitente.getCidade());

            String novoEstado = JOptionPane.showInputDialog
                    (null,"Novo estado",clienteExitente.getEstado());

            String novoEndereco = JOptionPane.showInputDialog
                    (null,"Novo endereco",clienteExitente.getEndereco());

            String novoTelefoneTexto = JOptionPane.showInputDialog
                    (null,"Novo telefone",clienteExitente.getTel());

            Long novoTelefone = null;

            if (novoTelefone !=null && !novoTelefoneTexto.trim().isEmpty()){

                try {
                    novoTelefone = Long.valueOf(novoTelefoneTexto.trim());
                }catch (NumberFormatException e){
                    JOptionPane.showMessageDialog(null,"Telefone invalido.Mantendo");
                    novoTelefone = clienteExitente.getTel();
                }
            }
            // Cria um novo objeto Cliente com as informações atualizadas

            Cliente clienteAtualizado = new Cliente(

                    (novoNome == null || novoNome.trim().isEmpty()) ? clienteExitente.getNome() : novoNome.trim(),
                    clienteExitente.getCpf(),
                    novoTelefone,
                    (novoEndereco == null || novoEndereco.trim().isEmpty()) ? clienteExitente.getEndereco() : novoEndereco.trim(),
                    (novaCidade == null || novaCidade.trim().isEmpty()) ? clienteExitente.getCidade() : novaCidade.trim(),
                    (novoEstado == null || novoEstado.trim().isEmpty()) ? clienteExitente.getEstado() : novoEstado.trim()
            );

            // Chama o DAO para alterar
            iclienteDao.alterar(clienteAtualizado);


        } catch (NumberFormatException e){
            JOptionPane.showInputDialog(null,"CPF invalido. Digite apenas numeros");
        }



    }
}
