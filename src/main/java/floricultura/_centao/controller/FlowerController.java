package floricultura._centao.controller;


import floricultura._centao.service.FlowersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/api")
public class FlowersController {
    @Autowired
    private FlowersService flowersService;

    @GetMapping("/flowers")
    public String getInfo(){
        String getname = flowersService.getName();
        int getQtd = flowersService.getQtdFlowers();
        String getType = flowersService.getType();
        return "Name flower: "+getname+ "qtd Flowers: "+getQtd+ "type of flowers: "+ getType;
    }
}
