package abraao.sistema_de_gerenciamento_de_tarefas_kanban.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "<h1>Bem-vindo à API do Sistema Kanban!</h1>" +
               "<p>O Backend retorna dados (JSON) para que um Frontend ou Aplicativo Mobile transforme isso em algo visual e bonito.</p>" +
               "<h2>Painel de Controle Front-end Embutido (Swagger)</h2>" +
               "<p>Para que você consiga visualizar, interagir e focar em testar seus endpoints de forma bonita e amigável sem precisar de um aplicativo frontend agora, acesse a documentação do Swagger UI:</p>" +
               "<a href=\"/swagger-ui.html\" style=\"padding:10px; background:#49cc90; color:white; text-decoration:none; font-weight:bold; border-radius:5px;\">Acessar a API Kanban (Swagger)</a>" +
               "<br><br><br>" +
               "<p>Acesse <a href=\"/h2-console\">/h2-console</a> para ver o banco de dados diretamente.</p>";
    }
}
