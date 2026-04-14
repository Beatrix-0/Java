public class EmailValidator {

    boolean isValidGmail(String email) {
        if (email == null) return false;
        if (!email.endsWith("@gmail.com")) return false;

        String username = email.substring(0, email.indexOf("@"));
        if (username.length() < 6 || username.length() > 30) return false;
        if (!username.matches("^[a-zA-Z0-9.]+$")) return false;
        if (username.startsWith(".") || username.endsWith(".")) return false;
        if (username.contains("..")) return false;
        return true;
    }

    // Test the method
    public static void main(String[] args) {
        // ✅ Valid examples
        System.out.println(isValidGmail("username123@gmail.com"));    // true
        System.out.println(isValidGmail("john.doe2023@gmail.com"));   // true

        // ❌ Invalid examples
        System.out.println(isValidGmail("abc@gmail.com"));            // false (too short)
        System.out.println(isValidGmail("john..doe@gmail.com"));      // false (double dot)
        System.out.println(isValidGmail(".username@gmail.com"));      // false (starts with dot)
        System.out.println(isValidGmail("username.@gmail.com"));      // false (ends with dot)
        System.out.println(isValidGmail("john_doe@gmail.com"));       // false (underscore not allowed)
        System.out.println(isValidGmail("user#name@gmail.com"));      // false (invalid character)
        System.out.println(isValidGmail("username@gmail.net"));       // false (not @gmail.com)
    }
}
