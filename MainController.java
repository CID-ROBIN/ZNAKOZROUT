package cz.znakozrout.controller;

import cz.znakozrout.service.CounterService;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigInteger;



@Controller
public class MainController {

    private final CounterService counterService;

    public MainController(CounterService counterService) {

        this.counterService = counterService;
    }

    @GetMapping("/")
    public String index() {
        return "ZNAKOZROUT";
    }


    @PostMapping("/pridej")
    public String pridej(@RequestParam String text, Model model) {

        // 1) převedeme vstup na číslice
        StringBuilder upraveny = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isDigit(c)) {
                upraveny.append(c);
            } else {
                upraveny.append('1');
            }
        }

        String upravenyVstup = upraveny.toString();

        if (upravenyVstup.isEmpty()) {
            upravenyVstup = "0";
        }

        // 2) převedeme na BigInteger
        BigInteger pricteni = new BigInteger(upravenyVstup);

        // 3) přičteme k uložené hodnotě v databázi
        BigInteger novaHodnota = counterService.add(pricteni);

        // 4) pošleme výsledek do HTML
        model.addAttribute("vysledek", novaHodnota);

        return "ZNAKOZROUT";
    }

    @PostMapping("/odeber")
    public String odeber(Model model) {

        BigInteger minusJedna = BigInteger.ONE.negate();

        BigInteger novaHodnota = counterService.add(minusJedna);

        model.addAttribute("vysledek", novaHodnota);

        return "ZNAKOZROUT";
    }


}
