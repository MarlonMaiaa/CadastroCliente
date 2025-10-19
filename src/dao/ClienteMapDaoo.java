package dao;

import usuarios.com.Cliente;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClienteMapDaoo implements IclienteDao{

    private Map<Long, Cliente> map;

    public  ClienteMapDaoo (){

        this.map = new HashMap<>();
    }

    @Override
    public boolean cadastra(Cliente cliente) {

        if (this.map.containsKey(cliente.getCpf())){
            return false;}

        this.map.put(cliente.getCpf(), cliente);
        return true;
    }

    @Override
    public void excluir(Long cpf) {
        Cliente clientecadastrador = this.map.get(cpf);

        if (clientecadastrador != null){
            this.map.remove(clientecadastrador.getCpf(),clientecadastrador);
        }

    }

    @Override
    public void alterar(Cliente cliente) {

        Cliente clientecadastrador = this.map.get(cliente.getCpf());
        if (clientecadastrador != null){
            clientecadastrador.setNome(cliente.getNome());
            clientecadastrador.setNome(cliente.getCidade());
            clientecadastrador.setNome(cliente.getEstado());
            clientecadastrador.setNome(cliente.getEndereco());
            clientecadastrador.setNome(String.valueOf(cliente.getTel()));


        }

    }

    @Override
    public Cliente consultar(Long cpf) {

        return this.map.get(cpf);
    }

    @Override
    public Collection<Cliente> buscarTodos() {
        return this.map.values();
    }
}
