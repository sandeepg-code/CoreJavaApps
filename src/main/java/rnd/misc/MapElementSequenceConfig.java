package rnd.misc;

import java.util.HashMap;
import java.util.Map;

public class MapElementSequenceConfig {
    public static void main(String[] args) {
        processMap(getMapData());
    }

    public static void processMap(Map<String, String> tempMap) {
        Map<String, String> jsonMap = new HashMap<>();
        if (tempMap.containsKey("messageRetour")) {

        } else if (tempMap.containsKey("")) {

        } else if (tempMap.containsKey("")) {

        } else if (tempMap.containsKey("")) {

        } else {

        }

    }

    private static Map<String, String> getMapData() {
        Map<String, String> dataMap = new HashMap<>();
        dataMap.put("messageRetour","SEQ++1'IND+2:AFL:LAR:211+MSG'CCI+++TDG:LIS:211'CAV+AFL:TDG:211'SEQ++2'IND+2:ALT:LAR:211+F-IDENTIF'CCI+++TDG:LIS:211'CAV+039:TDG:211:FRM'");
        dataMap.put("niveauAcceptation1","AFL");
        dataMap.put("statutRetour1","OK");
        dataMap.put("StatutRetourCR","OK");
        dataMap.put("niveauAcceptation2","ALT");
        dataMap.put("statutRetourCR","OKE");
        return dataMap;
    }
}
