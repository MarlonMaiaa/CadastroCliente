import Funcoes.Funcoes;
import com.sun.jdi.Value;
import dao.ClienteMapDaoo;
import dao.IclienteDao;
import jdk.dynalink.beans.StaticClass;
import usuarios.com.Cliente;

import javax.swing.*;
import java.text.BreakIterator;

import static Funcoes.Funcoes.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static IclienteDao iclienteDao;

    Funcoes funcoes = new Funcoes();

    public static void main(String[] args) {

        boolean resp = true;

        iclienteDao = new ClienteMapDaoo();

        do {
            String opcao = JOptionPane.showInputDialog("1-cadastrar\n2-consultar\n" +
                    "3-excluir\n4-alterar\n5-Executar e sair");

            if (opcao.isBlank()
                    || !(opcao.equals("1") || opcao.equals("2") || opcao.equals("3")
                    || opcao.equals("4") || opcao.equals("5")))
            {
                JOptionPane.showMessageDialog(null, "Opção inválida");
                throw new IllegalArgumentException("Opção inválida");
            }

            else if  (opcao == null) {
                     JOptionPane.showMessageDialog(null, "Operação cancelada.");
            }

            else if (opcao.equalsIgnoreCase("5")){
                resp=false;
            }

            if (opcao.equals("1")){

                cadastrarCliente();
            }

            else if (opcao.equals("2")){
                consultarCliente();

            }

            if (opcao.equals("3")){
                excluirCliente();
            }

            else if (opcao.equals("4")){
                alterarCliente();

            }

        } while (resp==true);



        JOptionPane.showMessageDialog(null,"Operacao realizada com sucesso");

     }



    }

