package infnet.edu.br.DR1TP1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class Dr1Tp1Controller {
    private final Dr1Tp1Service service;

    @Autowired
    public Dr1Tp1Controller(Dr1Tp1Service service) {
        this.service = service;
    }

    @RequestMapping(value = "/add", method = {RequestMethod.GET, RequestMethod.POST})
    public double add(@RequestParam double a, @RequestParam double b) {
        return service.add(a, b);
    }

    @RequestMapping(value = "/subtract", method = {RequestMethod.GET, RequestMethod.POST})
    public double subtract(@RequestParam double a, @RequestParam double b) {
        return service.subtract(a, b);
    }

    @RequestMapping(value = "/multiply", method = {RequestMethod.GET, RequestMethod.POST})
    public double multiply(@RequestParam double a, @RequestParam double b) {
        return service.multiply(a, b);
    }

    @RequestMapping(value = "/divide", method = {RequestMethod.GET, RequestMethod.POST})
    public Object divide(@RequestParam double a, @RequestParam double b) {
        try {
            return service.divide(a, b);
        } catch (IllegalArgumentException e) {
            return "Erro: " + e.getMessage();
        }
    }

    @RequestMapping(value = "/power", method = {RequestMethod.GET, RequestMethod.POST})
    public double power(@RequestParam double a, @RequestParam double b) {
        return service.power(a, b);
    }
}
