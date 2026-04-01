package stringMethod;

public class manipulation {
    public static void main(String[] args) {
        String firstName = "Sahil";
        String lastName =" Gidwani";
        String fullName = firstName.concat("").concat(lastName);
        String lowerCase = fullName.toLowerCase();
        System.out.println(lowerCase);
        System.out.println(lowerCase.toUpperCase());
    }
}
