package com.novosiga.novosiga.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.novosiga.novosiga.entity.Produto;
import com.novosiga.novosiga.service.ProdutoService;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    // Injeção de dependência da service de produtos
    @Autowired
    private ProdutoService produtoService;

    // Método para salvar um produto
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Produto produto,
            @RequestParam("imagem") MultipartFile imagem) {

        try {
            if (!imagem.isEmpty()) {
                produto.setImagemProduto(imagem.getBytes());
                produto.setTipoImagem(imagem.getContentType());
            } else if (produto.getIdProduto() != null) {
                Produto produtoExistente = produtoService.findById(produto.getIdProduto());

                if (produtoExistente != null) {
                    produto.setImagemProduto(produtoExistente.getImagemProduto());
                    produto.setTipoImagem(produtoExistente.getTipoImagem());
                }
            }

            produtoService.save(produto);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/produtos/listar";
    }

    // Método para listar todos os produtos
    @GetMapping("/listar")
    public String listar(Model model) {

        List<Produto> produtos = produtoService.findAll();

        model.addAttribute("produtos", produtos);

        return "produto/listarProdutos";
    }

    // Método para abrir o formulário para cadastro do produto
    @GetMapping("/criar")
    public String criarForm(Model model) {

        model.addAttribute("produto", new Produto());

        return "produto/formularioProduto";
    }

    // Método para abrir o formulário com os dados do produto
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {

        Produto produto = produtoService.findById(id);

        if (produto == null) {
            return "redirect:/produtos/listar";
        }

        model.addAttribute("produto", produto);

        return "produto/formularioProduto";
    }

    // Método para excluir um produto pelo ID
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            produtoService.deleteById(id);
            redirectAttributes.addFlashAttribute("mensagem", "Produto excluído com sucesso.");
            redirectAttributes.addFlashAttribute("tipoMensagem", "sucesso");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagem", "Não foi possível excluir o produto porque ele está vinculado a um pedido.");
            redirectAttributes.addFlashAttribute("tipoMensagem", "erro");
        }

        return "redirect:/produtos/listar";
    }

    // Método para buscar a imagem do produto pelo ID
    @GetMapping("/imagem/{id}")
    public ResponseEntity<byte[]> imagem(@PathVariable Integer id) {

        Produto produto = produtoService.findById(id);

        if (produto == null || produto.getImagemProduto() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(produto.getTipoImagem()))
                .body(produto.getImagemProduto());
    }

}
