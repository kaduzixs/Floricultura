package floricultura._centao.service;

import org.springframework.stereotype.Service;

@Service
public class FlowersService {
    private String name;
    private int qtdFlowers;
    private String type;

    public FlowersService() {
    }

    public FlowersService(String name, int qtdFlowers, String type) {
        this.name = name;
        this.qtdFlowers = qtdFlowers;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public int getQtdFlowers() {
        return qtdFlowers;
    }

    public String getType() {
        return type;
    }
}
