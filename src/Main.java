void main (){

    double initialBalance = 5000;
    double interestRate = 0.17;
    double monthOneBalance;
    double monthTwoBalance;

    monthOneBalance = initialBalance * interestRate;
    monthTwoBalance = monthOneBalance * interestRate;

    System.out.println("An initial balance of " + initialBalance + " with an interest rate of " + interestRate + " yields a month one balance of " + monthOneBalance);

    System.out.println("An initial balance of " + monthOneBalance + " with an interest rate of " + interestRate + " yields a month two balance of " + monthTwoBalance);
}