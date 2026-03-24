class Account{
    String name;
    int age;
    String accountNumber;
    String email;
    String phoneNumber;

    public Account(String name,int age,String accountNumber,String email,String phoneNumber){
        this.name=name;
        this.age=age;
        this.accountNumber=accountNumber;
        this.email=email;
        this.phoneNumber=phoneNumber;
    }

    public String getName(){ return name; }
    public int getAge(){ return age; }
    public String getAccountNumber(){ return accountNumber; }
    public String getEmail(){ return email; }
    public String getPhoneNumber(){ return phoneNumber; }

    public void setEmail(String email){
        this.email=email;
    }

    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber=phoneNumber;
    }
}

class savingAccount extends Account{
    double balance;

    public savingAccount(String name,int age,String accountNumber,
                         String email,String phoneNumber,double balance){

        super(name,age,accountNumber,email,phoneNumber);
        this.balance = balance;
    }

    public double getBalance(){
        return balance;
    }

    public double deposit(double amount){
        balance += amount;
        return balance;
    }

    public double withdraw(double amount){
        balance -= amount;
        return balance;
    }
}

class loanAccount extends Account{
    double loanAmount;
    double interestRate;

    public loanAccount(String name,int age,String accountNumber,
                       String email,String phoneNumber,
                       double loanAmount,double interestRate){

        super(name,age,accountNumber,email,phoneNumber);
        this.loanAmount=loanAmount;
        this.interestRate=interestRate;
    }

    public double getInterestRate(){
        return interestRate;
    }

    public double getLoanAmount(){
        return loanAmount;
    }
}

class _10inheritence2{
    public static void main(String[] args) {

        savingAccount s = new savingAccount(
                "Parth",20,"ACC101",
                "parth@gmail.com","9999999999",5000);

        s.deposit(2000);
        s.withdraw(1000);

        System.out.println("Balance = " + s.getBalance());
    }
}
