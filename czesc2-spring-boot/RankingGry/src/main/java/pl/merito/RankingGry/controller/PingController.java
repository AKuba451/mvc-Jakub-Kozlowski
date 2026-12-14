package pl.merito.RankingGry.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController     // zwraca dane (JSON), a nie nazwę widoku
public class PingController {

    @GetMapping("/api/ping")
    public Map<String, String> ping() {
        return Map.of("status", "ok", "app", "rankingGry");
    }
}
