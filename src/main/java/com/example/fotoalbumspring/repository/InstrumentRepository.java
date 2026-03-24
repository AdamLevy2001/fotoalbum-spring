package com.example.fotoalbumspring.repository;

import com.example.fotoalbumspring.config.InitData;
import com.example.fotoalbumspring.model.Instrument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public class InstrumentRepository {

    @Autowired
    InitData initData;

    public Instrument getInstrumentByID(int id) {
        for (Instrument instrument : initData.getInstrumentList()) {
            if (instrument.getId() == id) {
                return instrument;
            }
        }
        return null;
    }

    public void save(Instrument instrument) {
        ArrayList<Instrument> instrumentList = initData.getInstrumentList();
        int newID;

        if (instrumentList.isEmpty()) {
            newID = 1;
        } else {
            newID = instrumentList.getLast().getId() + 1;
        }

        instrument.setId(newID);
        instrumentList.add(instrument);
    }

    public ArrayList<Instrument> getAllInstruments() {
        return initData.getInstrumentList();
    }
}
