package dao;

import usuarios.com.Cliente;

import java.util.Collection;
import java.util.Collections;

public interface IclienteDao {

    public boolean cadastra (Cliente cliente);

    public  void excluir (Long cpf );

    public void alterar (Cliente cliente);

    public Cliente consultar (Long cpf);

    public Collection<Cliente> buscarTodos();


}
