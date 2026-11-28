(function () {
    "use strict";

    function normalizar(texto) {
        return (texto || "")
            .normalize("NFD")
            .replace(/[\u0300-\u036f]/g, "")
            .toLowerCase()
            .trim();
    }

    document.addEventListener("DOMContentLoaded", function () {
        const main = document.querySelector("main");
        const grade = main?.querySelector(".menu-grid");
        if (!grade || main.querySelector("#busca-modulos")) return;

        const modulos = Array.from(grade.querySelectorAll(".menu-card"));
        if (!modulos.length) return;

        const estilo = document.createElement("style");
        estilo.textContent = ".find-modules-empty{grid-column:1/-1;padding:34px;text-align:center;color:#64748b;background:#fff;border:1px solid #e2e8f0;border-radius:10px}";
        document.head.appendChild(estilo);

        const area = document.createElement("section");
        area.className = "find-search";
        area.setAttribute("role", "search");
        area.innerHTML = '<span class="find-search-icon" aria-hidden="true">⌕</span><label class="sr-only" for="busca-modulos">Pesquisar módulos do sistema</label><input id="busca-modulos" class="find-search-field" type="search" placeholder="Pesquisar módulos..." autocomplete="off"><span class="find-search-status" aria-live="polite"></span>';
        grade.parentElement.insertBefore(area, grade);

        const input = area.querySelector("input");
        const status = area.querySelector(".find-search-status");

        function filtrar() {
            const termo = normalizar(input.value);
            let encontrados = 0;

            modulos.forEach(modulo => {
                const visivel = !termo || normalizar(modulo.textContent).includes(termo);
                modulo.hidden = !visivel;
                modulo.style.display = visivel ? "" : "none";
                if (visivel) encontrados++;
            });

            status.textContent = `${encontrados} de ${modulos.length} módulo(s)`;
            let mensagem = grade.querySelector(".find-modules-empty");

            if (termo && encontrados === 0) {
                if (!mensagem) {
                    mensagem = document.createElement("p");
                    mensagem.className = "find-modules-empty";
                    mensagem.textContent = "Nenhum módulo encontrado para esta busca.";
                    grade.appendChild(mensagem);
                }
            } else {
                mensagem?.remove();
            }
        }

        input.addEventListener("input", filtrar);
        filtrar();
    });
})();
