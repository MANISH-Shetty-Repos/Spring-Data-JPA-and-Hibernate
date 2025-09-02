package com.example.springbootmvc2;

import com.example.springbootmvc2.Repository.AlienRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import com.example.springbootmvc2.model.Alien;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {

    @Autowired
    AlienRepo repository;

    @ModelAttribute
    public void modelData(Model model){
        model.addAttribute("name","Alien");
    }


    @RequestMapping("/")
    public String home(){
        return "index";
    }

    @GetMapping("getAliens")
    public String getAliens(Model model){

        model.addAttribute("result",repository.findAll());

        return "show";
    }


    @GetMapping("getAlien")
    public String getAlien(@RequestParam int aid,Model model){

        model.addAttribute("result",repository.getOne(aid));

        return "show";
    }

//    @GetMapping("getAliens")
//    public String getAliens(Model model){
//        List<Alien> aliens = new ArrayList<>();
//        aliens.add(new Alien("harish",1));
//        aliens.add(new Alien("girish",2));
//        model.addAttribute("result",aliens);
//
//        return "show";
//    }

    @PostMapping(value = "addAlien")
    public String addAlien(@ModelAttribute Alien a){

        repository.save(a);

//       m.addAttribute("alien",a);

        return "result";
    }

    @PostMapping(value = "remveAlien")
    public String remveAlien(@ModelAttribute Alien a){

        repository.delete(a);

//       m.addAttribute("alien",a);

        return "result";
    }

    @GetMapping("updateAlien")
    public String updateAlien(@RequestParam int aid, @RequestParam String aname, Model model) {

        Alien alien = repository.findById(aid)
                .orElseThrow(() -> new RuntimeException("Alien not found with id " + aid));

        // update the name
        alien.setAname(aname);

        // save back to DB
        repository.save(alien);

        // add to model
        model.addAttribute("result", alien);

        return "show";
    }

}
