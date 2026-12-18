package rnd.misc;

public class StringBufferDemo {

    public static void main(String[] args) {
        // SEQ++6'IND++2031      2100000000AHCCI'CCI++Oui+TON:LIS:211'CAV+Oui:TON:211'
        StringBuffer stringBuffer = new StringBuffer();
        String tempText = "'CCI++Oui+TBX:LIS:211'CAV";
        stringBuffer.append(tempText);
        System.out.println(stringBuffer.toString());

        System.out.println("Index Start: " + stringBuffer.indexOf("'CAV"));
        System.out.println("Index End: " + stringBuffer.indexOf("V"));
        stringBuffer.delete(stringBuffer.indexOf("'CAV"), stringBuffer.indexOf("V")+1);
        System.out.println(stringBuffer.toString());
    }
}
