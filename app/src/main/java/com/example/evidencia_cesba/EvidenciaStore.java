package com.example.evidencia_cesba;

import java.util.ArrayList;
import java.util.List;

public class EvidenciaStore {
    private static final List<Evidencia> evidenciaList = new ArrayList<>();

    public static List<Evidencia> getEvidenciaList() {
        return evidenciaList;
    }

    public static void addEvidencia(Evidencia evidencia) {
        evidenciaList.add(evidencia);
    }
}
