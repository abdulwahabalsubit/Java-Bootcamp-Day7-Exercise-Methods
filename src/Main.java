//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner input = new Scanner(System.in);
/*
1 - Write a Java method to find the smallest number among three numbers.
Test Data:
Input the first number: 25
Input the Second number: 37
Input the third number: 29
Expected Output:
The smallest value is 25.0
 */
    System.out.println("find the smallest number among three numbers");
    System.out.print("Input the first number: ");
    double num1 = input.nextDouble();
    System.out.print("Input the Second number: ");
    double num2 = input.nextDouble();
    System.out.print("Input the third number: ");
    double num3 = input.nextDouble();

    System.out.println("The smallest value is: " + getsmallerNumber(num1, num2, num3));

    System.out.println();
    System.out.println("======================================");
    System.out.println();

/*
2 - Write a Java method that check if the entered number is negative or positive or zero.
*/
    System.out.print("enter the number you want to check:  ");
    System.out.println("the number is: " + checkNumber(input.nextInt()));


    System.out.println();
    System.out.println("======================================");
    System.out.println();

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

public double getsmallerNumber(double num1, double num2, double num3) {
    double currentValue = 0.0;
    if (num1 < num2 && num1 < num3)
        currentValue = num1;
    else if (num2 < num1 && num2 < num3)
        currentValue = num3;
    else if (num3 < num1 && num3 < num2)
        currentValue = num3;
    return currentValue;
}

public String checkNumber(int number) {
    String status = "";

    if (number > 0)
        status = "positive";
    else if (number < 0)
        status = "negative";
    else
        status = "zero";


    return status;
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
    else
        return false;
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