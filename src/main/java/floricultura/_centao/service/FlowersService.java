package floricultura._centao.service;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Service
@Getter
@Setter
public class FlowersService{
    public String name;
    public int qtdFlowers;
    public String type;

    public FlowersService (){}

    public FlowersService(String name, int qtdFlowers, String type){
        this.name = name;
        this.qtdFlowers = qtdFlowers;
        this.type = type;
    }
}