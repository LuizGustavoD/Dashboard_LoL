package dashboard.Dashboard.controller;

import dashboard.Dashboard.models.Play;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @GetMapping
    public Play getDashboardData() {
        // Importar a classe Service e chamar o metodo que retorna os dados do gráfico
        return new Play();
    }
}
