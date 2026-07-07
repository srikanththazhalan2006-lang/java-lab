class DataValidator {

    // Check integer within range
    boolean isValid(int num, int low, int high) {

        return num >= low && num <= high;
    }

    // Check string minimum length
    boolean isValid(String str, int minLength) {

        return !str.isEmpty() && str.length() >= minLength;
    }

    // Check email format
    boolean isValid(String email) {

        return email.contains("@") && email.contains(".");
    }

    public static void main(String[] args) {

        DataValidator d = new DataValidator();

        System.out.println(d.isValid(15, 10, 20));

        System.out.println(d.isValid("Java", 3));

        System.out.println(d.isValid("abc@gmail.com"));
    }
}