public class Account {
    private String id;
    private String name;
    private int balance = 0;


    public Account(){

    }
    public Account(String id , String name , int balance){
this.id=id;
this.name=name;
this.balance=balance;
    }
public void setId(String id){

    if(id!=null&&id.length()==10&&id.matches("[0-9]{10}")) {
            this.id = id;
        }
    else{
        System.out.println("The ID is more than 10 numbers.");
    }

    }
public String getId(){
        return id;
}

public void setName(String name){
        this.name=name;
}
public String getName(){
        return name;
}

public void setBalance(int balance){

        this.balance=balance;
}
public int getBalance(){
        return balance;
}

public int credit(int amount){//ايداع
    setBalance(balance += amount);
    return balance;
}

public int debit(int amount) {//سحب
    if (amount > 0 && amount <= balance) {
        balance -= amount;
    } else if (amount > balance) {
        System.out.println("Sorry the amount is more than you Have.");
    }
    return balance;
}


public int transferTo(Account another , int amount){
        getId();
        int amount3;
        if(balance >= amount){
         balance-=amount;//I did learn it in JavaScript if the data type the same we can add or subtract and save it in the same variable.
         another.credit(amount);
                 }
return balance;
}

    public String toString() {
        return "Account[id=" + id + ", name=" + name + ", balance=" + balance + "]";
    }

}
