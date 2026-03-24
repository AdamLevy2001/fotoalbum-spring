package com.example.fotoalbumspring.controller;

import com.example.fotoalbumspring.model.Instrument;
import com.example.fotoalbumspring.repository.InstrumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class InstrumentController {

    @Autowired
    InstrumentRepository instrumentRepo;

    @GetMapping("/getCreateInstrument")
    public String createInstrument() {
        return "createInstrument";
    }

    @PostMapping("/saveCreateInstrument")
    public String postCreateInstrument(@RequestParam("brand") String brand,
                                       @RequestParam("modelyear") int modelyear,
                                       @RequestParam("type") String type,
                                       @RequestParam("colour") String colour,
                                       @RequestParam("image") String image) {

        Instrument instrument = new Instrument(brand, modelyear, type, colour, image);
        instrumentRepo.save(instrument);
        return "redirect:/";
    }

    @GetMapping("/")
    public String fotoalbum(Model model) {
        model.addAttribute("instrumentList", instrumentRepo.getAllInstruments());
        return "fotoalbum";
    }

    @GetMapping("/showInstrument")
    public String showInstrument(@RequestParam("id") int id, Model model) {
        Instrument instrument = instrumentRepo.getInstrumentByID(id);
        model.addAttribute("instrument", instrument);
        return "showInstrument";
    }
}
