package com.example.omikuji;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import static java.lang.Math.random;

@Controller
public class OmikujiController {

    @GetMapping("/omikuji")
    public String showOmikuji() {
        return "omikuji";
    }

    @PostMapping("/omikuji")
    public String drawOmikuji(Model model) {

        // おみくじの出る確率を変えるため、同じ運勢を複数登録
        String[] fortunes = {
                "大吉", "大吉",
                "中吉", "中吉", "中吉", "中吉",
                "小吉", "小吉", "小吉",
                "凶"
        };
        String result = fortunes[(int) (random() * fortunes.length)];
        model.addAttribute("result", result);
        return "omikuji";
    }

}
