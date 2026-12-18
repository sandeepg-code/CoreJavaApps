package rnd;

public class TestLastCharacterRemoval {

    public static void main(String[] args) {
        TestLastCharacterRemoval testObj = new TestLastCharacterRemoval();


        String str1 = "ARB:100::::::::10";
        /*System.out.println(testObj.getValidString(str1));
        str1 = "ARB:100::::::::";
        System.out.println(testObj.getValidString(str1));
        str1 = "ARB:100";
        System.out.println(testObj.getValidString(str1));*/

        StringBuffer strBuffer = new StringBuffer();
        //strBuffer.append("SEQ++1'IND++F-IDENTIF 2100000000AANAD'NAD+ZZZ+362521879:100:ZZZ++Merouane ETBER+null null:null null+123++123+123'CTA+ZZZ'");
        strBuffer.append("'NAD+ZZZ+:100:ZZZ'CTA+ZZZ'COM1'COM2");
        testObj.getCorrectCTAData(strBuffer);

        strBuffer = new StringBuffer();
        strBuffer.append("'NAD+ZZZ+:100:ZZZ'CTA+ZZZ'COM1'COM2+test@test.fr:EM");
        testObj.getCorrectCOM1Data(strBuffer);

        strBuffer = new StringBuffer();
        strBuffer.append("'NAD+ZZZ+:100:ZZZ'CTA+ZZZ'COM1+02101010141:TE'COM2");
        testObj.getCorrectCOM2Data(strBuffer);

    }

    public String getValidString(String str) {

        if (str.endsWith(":")) {
            str = str.substring(0, str.length() - 1);
             return getValidString(str);

        } else {
            return str;
        }
    }

    public void getCorrectCTAData(StringBuffer strBuffer) {
        System.out.println("In getCorrectCTAData() - validating CTA");
        System.out.println(strBuffer.toString());
        //System.out.println(strBuffer.length());
        strBuffer.replace(strBuffer.lastIndexOf("CTA+ZZZ"),strBuffer.length(),""); // If Both COM are absent.
        System.out.println(strBuffer.toString());
        //System.out.println(strBuffer.lastIndexOf("'CTA+ZZZ"));
        //System.out.println(strBuffer.length());
        System.out.println("------------------------------------------------");

        //return strBuffer.toString();
    }

    public void getCorrectCOM1Data(StringBuffer strBuffer) {
        System.out.println("In getCorrectCOM1Data() - validating COM1");
        System.out.println(strBuffer.toString());
        strBuffer.replace(strBuffer.lastIndexOf("'COM1"),strBuffer.lastIndexOf("'COM2"),""); // If COM1 is absent.
        strBuffer.append("'");
        System.out.println(strBuffer.toString());
        System.out.println("------------------------------------------------");
    }

    public void getCorrectCOM2Data(StringBuffer strBuffer) {
        System.out.println("In getCorrectCOM2Data() - validating COM2");
        System.out.println(strBuffer.toString());
        strBuffer.replace(strBuffer.lastIndexOf("'COM2"),strBuffer.length(),"'"); // If COM2 is absent.
        System.out.println(strBuffer.toString());
        System.out.println("------------------------------------------------");
    }

}
