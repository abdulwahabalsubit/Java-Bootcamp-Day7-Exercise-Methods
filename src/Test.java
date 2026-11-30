void main() {
    Scanner input = new Scanner(System.in);

    /*
3 - Write a Java method to check whether a string is a valid password.
Password rules:
A password must have at least ten characters. A
password consists of only letters and digits. A
password must contain at least two digits.
Expected Output:
1. A password must have at least eight characters.
2. A password consists of only letters and digits.
3. A password must contain at least two digits
Input a password (You are agreeing to the above Terms and Conditions.): abcd1234
Password is valid: abcd1234
 */
    System.out.print("Input a password (You are agreeing to the above Terms and Conditions.): ");
    String password = input.nextLine();

    System.out.println(checkRuleEmail(password));

}

public String checkRuleEmail(String password) {
    String isValid = "";
    boolean passwordrule = false;
    passwordrule = checkLengthPassword(password);
    passwordrule = checkconsistsOnlyLettersAndDigits(password);
    passwordrule = checkContainAtLeastTwoDigits(password);

    if (passwordrule)
        return "Password is valid: " + password;
    else
        return "Password is not valid: " + password;

}

public boolean checkLengthPassword(String password) {
    if (password.length() > 8)
        return true;
    else {
        System.out.println("not match in function : checkLengthPassword");
        return false;
    }
}

public boolean checkconsistsOnlyLettersAndDigits(String password) {
    boolean isValid = false;
    for (int i = 0; i < password.length(); i++) {
        if (Character.isLetterOrDigit(password.charAt(i)))
            isValid = true;
        else {
            isValid = false;
        }
    }
    return isValid;
}

public boolean checkContainAtLeastTwoDigits(String password) {

    int count = 0;
    for (int i = 0; i < password.length(); i++) {
        if (Character.isDigit(password.charAt(i)))
            count++;
    }
    if (count >= 2)
        return true;
    else
        return false;

}