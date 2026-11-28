package com.novosiga.novosiga.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.novosiga.novosiga.entity.Aluno;
import com.novosiga.novosiga.entity.Pedido;
import com.novosiga.novosiga.entity.Produto;
import com.novosiga.novosiga.service.AlunoService;
import com.novosiga.novosiga.service.PedidoService;
import com.novosiga.novosiga.service.ProdutoService;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private AlunoService alunoService;

    @Autowired
    private ProdutoService produtoService;

    // Endpoint responsável por salvar (JSON pelo fetch)
    @PostMapping
    @ResponseBody
    public Pedido salvarPedido(@RequestBody Pedido pedido) {
        return pedidoService.salvarPedido(pedido);
    }

    // Listar os pedidos já finalizados
    @GetMapping("/listar")
    public String listarPedidos(Model model) {
        model.addAttribute("pedidos", pedidoService.listarTodos());
        return "pedido/listarPedidos";
    }

    // Excluir um pedido e seus itens associados
    @GetMapping("/excluir/{id}")
    public String excluirPedido(
            @PathVariable Integer id,
            RedirectAttributes redirectAttributes) {
        try {
            pedidoService.excluirPorId(id);
            redirectAttributes.addFlashAttribute(
                    "mensagem", "Pedido excluído com sucesso.");
            redirectAttributes.addFlashAttribute("tipoMensagem", "sucesso");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(
                    "mensagem", "Não foi possível excluir o pedido.");
            redirectAttributes.addFlashAttribute("tipoMensagem", "erro");
        }
        return "redirect:/pedidos/listar";
    }

    // abrir a tela de cadastro
    @GetMapping({"/criar", "/carrinho"})
    public String criarForm(Model model) {
        //objeto vazio
        model.addAttribute("pedido", new Pedido());
        //alunos
        List<Aluno> alunos = alunoService.findAll();
        model.addAttribute("alunos", alunos);
        //produtos
        List<Produto> produtos = produtoService.findAll();
        model.addAttribute("produtos", produtos);

        return "pedido/formularioPedido";
    }
    

}
