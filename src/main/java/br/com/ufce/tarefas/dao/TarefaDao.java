package br.com.ufce.tarefas.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.com.ufce.tarefas.modelo.Tarefa;
import br.com.ufce.tarefas.utils.ConnectionFactory;

public class TarefaDao {
	private Connection connection;
	
	public TarefaDao() {
		this.connection = new ConnectionFactory().getConnection();
	}
	
	public void adicionaTarefa(Tarefa tarefa) {
	    String sql = "insert into tarefa (descricao, finalizado, dataFinalizacao) values (?, ?, ?)";
	    
	    try {
	        PreparedStatement stmt = connection.prepareStatement(sql);
	        stmt.setString(1, tarefa.getDescricao());
	        stmt.setBoolean(2, tarefa.isFinalizado()); // Corrigido para setBoolean
	        stmt.setDate(3, tarefa.getDataFinalizacao() != null ? 
	            new Date(tarefa.getDataFinalizacao().getTimeInMillis()) : null); // Verifica null
	        stmt.execute();
	        stmt.close();
	    } catch (SQLException e) {
	        throw new RuntimeException(e);
	    }
	}
}
