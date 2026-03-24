package com.example.fotoalbumspring.config;

import com.example.fotoalbumspring.model.Instrument;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class InitData {

    private ArrayList<Instrument> instrumentlist = new ArrayList<>();

    public InitData(){
        instrumentlist.add(new Instrument(1, "Fender", 2005, "El-Guitar", "brun", "guitar-2925274_1920-1024x605.jpg"));
        instrumentlist.add(new Instrument(2, "Gretsch", 2010, "Trommesæt", "sort", "trommesat1.png"));
        instrumentlist.add(new Instrument(3, "Donner", 2015, "Keyboard", "sort", "Donner_Oura_S100_el-klaver_1.jpg"));
        instrumentlist.add(new Instrument(4, "Bryce", 2020, "El-Bas", "sort", "bryce-elbas-sat-inkl-forstarker.jpeg"));
    }

    public ArrayList<Instrument> getInstrumentList() {return instrumentlist;}
}
