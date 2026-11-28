(function () {
    "use strict";

    function normalizar(texto) {
        return (texto || "")
            .normalize("NFD")
            .replace(/[\u0300-\u036f]/g, "")
            .toLowerCase()
            .trim();
    }

    function adicionarEstilos() {
        const style = document.createElement("style");
        style.textContent = `
            .sr-only{position:absolute!important;width:1px!important;height:1px!important;padding:0!important;margin:-1px!important;overflow:hidden!important;clip:rect(0,0,0,0)!important;white-space:nowrap!important;border:0!important}
            .find-breadcrumb{display:flex;align-items:center;gap:8px;margin:0 0 22px;color:#64748b;font-size:13px}
            .find-breadcrumb a{color:#183153;font-weight:650;text-decoration:none}.find-breadcrumb a:hover{text-decoration:underline}
            .find-search{display:flex;align-items:center;gap:12px;margin:0 0 20px;padding:16px 18px;background:#fff;border:1px solid #e2e8f0;border-radius:10px}
            .find-search-icon{color:#bc3444;font-size:18px}.find-search-field{flex:1;min-width:0;height:44px;padding:0 14px;border:1px solid #cbd5e1;border-radius:7px;font:inherit;color:#101f35;outline:none}
            .find-search-field:focus{border-color:#183153;box-shadow:0 0 0 3px rgba(24,49,83,.1)}.find-search-status{color:#64748b;font-size:12px;white-space:nowrap}
            .find-no-result{padding:34px!important;text-align:center;color:#64748b!important}
            .app-account{position:relative;color:#fff}.app-account-button{display:flex;align-items:center;gap:7px;border:0;background:transparent;color:#fff;font:inherit;font-weight:600;cursor:pointer;padding:8px;border-radius:7px}.app-account-button i,.app-account-button strong,.app-account-button span{color:#fff}.app-account-button:hover,.app-account-button:focus{background:rgba(255,255,255,.12);outline:none}
            .app-account-menu{position:absolute;z-index:1000;right:0;top:calc(100% + 8px);display:none;min-width:112px;padding:6px;background:#fff;border:1px solid #dbe2ea;border-radius:9px;box-shadow:0 14px 35px rgba(16,31,53,.2)}.app-account.open .app-account-menu{display:block}.app-logout{width:100%;padding:7px 11px;border:0;border-radius:6px;background:#bc3444;color:#fff;font:inherit;font-size:12px;font-weight:700;cursor:pointer}.app-logout:hover{background:#9f2938}
            .app-modal-overlay{position:fixed;z-index:9999;inset:0;display:flex;align-items:center;justify-content:center;padding:20px;background:rgba(8,20,36,.58)}.app-modal{width:min(430px,100%);padding:26px;background:#fff;border-radius:13px;box-shadow:0 24px 70px rgba(0,0,0,.28)}.app-modal h2{margin:0 0 10px;color:#183153;font-size:21px}.app-modal p{margin:0;color:#56657a;line-height:1.55;white-space:pre-line}.app-modal-actions{display:flex;justify-content:flex-end;gap:10px;margin-top:24px}.app-modal-button{min-width:95px;padding:10px 16px;border-radius:7px;border:1px solid #cbd5e1;background:#fff;color:#183153;font:inherit;font-weight:700;cursor:pointer}.app-modal-confirm{border-color:#bc3444;background:#bc3444;color:#fff}.app-modal-confirm:hover{background:#9f2938}
            @media(max-width:650px){.find-search{align-items:stretch;flex-direction:column}.find-search-status{white-space:normal}}
        `;
        document.head.appendChild(style);
    }

    function mostrarPopup(mensagem, opcoes = {}) {
        document.querySelector(".app-modal-overlay")?.remove();
        const overlay = document.createElement("div");
        overlay.className = "app-modal-overlay";
        overlay.setAttribute("role", "dialog");
        overlay.setAttribute("aria-modal", "true");
        const titulo = opcoes.titulo || (opcoes.confirmacao ? "Confirmar ação" : "Aviso");
        overlay.innerHTML = `<div class="app-modal"><h2></h2><p></p><div class="app-modal-actions"></div></div>`;
        overlay.querySelector("h2").textContent = titulo;
        overlay.querySelector("p").textContent = String(mensagem || "");
        const actions = overlay.querySelector(".app-modal-actions");
        const fechar = () => overlay.remove();
        if (opcoes.confirmacao) {
            const cancelar = document.createElement("button");
            cancelar.type = "button";
            cancelar.className = "app-modal-button";
            cancelar.textContent = "Cancelar";
            cancelar.addEventListener("click", fechar);
            actions.appendChild(cancelar);
        }
        const confirmar = document.createElement("button");
        confirmar.type = "button";
        confirmar.className = `app-modal-button ${opcoes.confirmacao ? "app-modal-confirm" : ""}`;
        confirmar.textContent = opcoes.confirmacao ? "Confirmar" : "OK";
        confirmar.addEventListener("click", () => {
            fechar();
            opcoes.aoConfirmar?.();
        });
        actions.appendChild(confirmar);
        overlay.addEventListener("click", evento => { if (evento.target === overlay && !opcoes.confirmacao) fechar(); });
        document.body.appendChild(overlay);
        confirmar.focus();
    }

    function configurarPopups() {
        window.alert = mensagem => mostrarPopup(mensagem);
        document.querySelectorAll('[onclick*="confirm("]').forEach(elemento => {
            const codigo = elemento.getAttribute("onclick") || "";
            const correspondencia = codigo.match(/confirm\(['\"]([\s\S]*?)['\"]\)/);
            const mensagem = correspondencia?.[1] || "Deseja realmente continuar?";
            elemento.removeAttribute("onclick");
            elemento.addEventListener("click", evento => {
                evento.preventDefault();
                mostrarPopup(mensagem, {
                    confirmacao: true,
                    aoConfirmar: () => {
                        if (elemento.tagName === "A") window.location.href = elemento.href;
                        else elemento.closest("form")?.requestSubmit();
                    }
                });
            });
        });
        const aviso = document.querySelector("[data-app-message]");
        if (aviso?.dataset.appMessage) {
            mostrarPopup(aviso.dataset.appMessage, { titulo: aviso.dataset.appType === "erro" ? "Não foi possível excluir" : "Sucesso" });
        }
    }

    function configurarConta() {
        const info = document.querySelector(".cabecalho-info");
        if (!info || info.closest(".app-account")) return;
        const conta = document.createElement("div");
        conta.className = "app-account";
        const botao = document.createElement("button");
        botao.type = "button";
        botao.className = "app-account-button";
        botao.setAttribute("aria-expanded", "false");
        botao.innerHTML = info.innerHTML + '<span aria-hidden="true">▾</span>';
        const menu = document.createElement("div");
        menu.className = "app-account-menu";
        menu.innerHTML = '<form action="/logout" method="post"><button class="app-logout" type="submit">Sair</button></form>';
        conta.append(botao, menu);
        info.replaceWith(conta);
        botao.addEventListener("click", () => {
            const aberto = conta.classList.toggle("open");
            botao.setAttribute("aria-expanded", String(aberto));
        });
        document.addEventListener("click", evento => {
            if (!conta.contains(evento.target)) {
                conta.classList.remove("open");
                botao.setAttribute("aria-expanded", "false");
            }
        });
    }

    function adicionarBreadcrumb(main) {
        if (window.location.pathname === "/home") return;
        if (!main || main.querySelector(".find-breadcrumb")) return;
        const titulo = document.querySelector("h1, .page-title h2")?.textContent?.trim() || "Página atual";
        const nav = document.createElement("nav");
        nav.className = "find-breadcrumb";
        nav.setAttribute("aria-label", "Navegação estrutural");
        nav.innerHTML = '<a href="/home">Início</a><span aria-hidden="true">/</span><span aria-current="page"></span>';
        nav.lastElementChild.textContent = titulo;
        main.insertBefore(nav, main.firstElementChild);
    }

    function adicionarPesquisa(main) {
        const tabela = main?.querySelector("table");
        if (!tabela || main.querySelector(".find-search")) return;
        const linhas = Array.from(tabela.querySelectorAll("tbody tr")).filter(linha =>
            !linha.querySelector("[colspan]") && !linha.classList.contains("empty-row")
        );
        if (!linhas.length) return;

        const area = document.createElement("section");
        area.className = "find-search";
        area.setAttribute("role", "search");
        area.innerHTML = '<span class="find-search-icon" aria-hidden="true">⌕</span><label class="sr-only" for="busca-listagem">Pesquisar nesta listagem</label><input id="busca-listagem" class="find-search-field" type="search" placeholder="Pesquisar por qualquer informação da tabela..." autocomplete="off"><span class="find-search-status" aria-live="polite"></span>';

        const card = tabela.closest(".list-table-card, .table-card") || tabela.parentElement;
        card.parentElement.insertBefore(area, card);
        const input = area.querySelector("input");
        const status = area.querySelector(".find-search-status");

        function filtrar() {
            const termo = normalizar(input.value);
            let encontrados = 0;
            linhas.forEach(linha => {
                const visivel = !termo || normalizar(linha.textContent).includes(termo);
                linha.hidden = !visivel;
                if (visivel) encontrados++;
            });
            status.textContent = `${encontrados} de ${linhas.length} registro(s)`;
            let vazia = tabela.querySelector(".find-no-result");
            if (termo && encontrados === 0) {
                if (!vazia) {
                    vazia = document.createElement("tr");
                    vazia.innerHTML = `<td class="find-no-result" colspan="${tabela.tHead?.rows[0]?.cells.length || 1}">Nenhum resultado encontrado para esta busca.</td>`;
                    tabela.tBodies[0].appendChild(vazia);
                }
            } else {
                vazia?.remove();
            }
        }

        input.addEventListener("input", filtrar);
        filtrar();
    }

    document.addEventListener("DOMContentLoaded", function () {
        adicionarEstilos();
        const main = document.querySelector("main");
        adicionarBreadcrumb(main);
        adicionarPesquisa(main);
        configurarPopups();
        configurarConta();
    });
})();
