package br.com.ufce.tarefas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.ufce.tarefas.dao.TarefaDao;
import br.com.ufce.tarefas.modelo.Tarefa;

@Controller
public class TarefasController {
	private TarefaDao dao;
	
	public TarefasController() {
		this.dao = new TarefaDao();
	}
	
	@RequestMapping("novaTarefa")
	public String form() {
		return "/tarefa/formulario";
	}
	
	@RequestMapping("adicionaTarefa")
	public String adiciona(Tarefa tarefa) {
		TarefaDao dao = new TarefaDao();
		dao.adicionaTarefa(tarefa);
		return "/tarefa/adicionada";
	}
}
