package com.mysite.jw.model;
//Optional 사용을 위한 import
import java.util.Optional;

//Spring Controller 관련 import
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/model")
public class ModelController { //사용자 url요청받아서 service호출 html화면으로 연결함

    private final ModelService modelService;

    public ModelController(ModelService modelService) {
        this.modelService = modelService;
    }

    @GetMapping("/train")
    public String train() {
        this.modelService.train();
        return "redirect:/model/info";
    }

    @GetMapping("/info")
    public String info(Model model) {
        Optional<ModelInfo> modelInfo = this.modelService.getLatestModelOptional();
        model.addAttribute("modelInfo", modelInfo.orElse(null));
        return "model_info";
    }
}
