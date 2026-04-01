public class practiceset {
    public static void main(String[] args) {
        // problem no. 1
        String name = "Sahil Gidwani";
        String value = name.toLowerCase();
        System.out.println(value);

        //problem no.2
        String myletter = "My name is    sahil gidwani";
        String value1 = myletter.replace(" ","_");
        System.out.println(value1);

        //problem no.3
        String letter = "Dear <|name|>, thanks a lot";
        String value2 = letter.replace("<|name|>","Sahil");
        System.out.println(value2);

        //problem no.4
        String detect = "My name is sahil gidwani";
        System.out.println(detect.indexOf(" "));
        System.out.println(detect.indexOf("   "));

        //problemno.5
        String value3 = "Dear Sahil ,\n\tThis is a java course,\n\t\tThanks";
        System.out.println(value3);
    }

}
