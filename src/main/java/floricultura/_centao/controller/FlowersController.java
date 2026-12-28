package floricultura._centao.controller;

import floricultura._centao.service.FlowersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class FlowersController {
    @Autowired
    private final FlowersService flowersService;

    public FlowersController(FlowersService flowersService) {
        this.flowersService = flowersService;
    }
    @GetMapping("/flowers")
    public String getInfo() {
        return "Name flower: " + flowersService.getName() + ", qtd Flowers: " + flowersService.getQtdFlowers() + ", type of flowers: " + flowersService.getType();
    }
}
