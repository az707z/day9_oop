void main() {
Account a1 = new Account("123456789","Abdulaziz",1200);
Account a2 = new Account();
Account a3 = new Account();

    System.out.println("Name: "+a1.getName());
    System.out.println("ID: "+a1.getId());
    System.out.println("Balance: "+a1.getBalance());
    System.out.println("Credit: "+a1.credit(200));
    System.out.println("Debit: "+a1.debit(200));

System.out.println();

    a2.setName("majd");
    System.out.println("Name: "+a2.getName());
    a2.setId("1122334455");
    System.out.println("ID: "+a2.getId());
    a2.setBalance(5000);
    System.out.println("Balance: "+a2.getBalance());
    System.out.println("Credit: "+a2.credit(1000));
    System.out.println("Debit: "+a2.debit(7000));

System.out.println();

    a3.setName("Ali");
    System.out.println("Name: "+a3.getName());
    a3.setId("1133557799");
    System.out.println("ID: "+a3.getId());
    a3.setBalance(17000);
    System.out.println("Balance: "+a3.getBalance());
    System.out.println("Credit: "+a3.credit(1000));
    System.out.println("Debit: "+a3.debit(200));


    System.out.println(""+a2.transferTo(a1,100));
    System.out.println(a1);
    System.out.println(a2);
    System.out.println(a3);

/*          The Employee class         */

    Employee e1 = new Employee("1103497182", "Abdulaziz", 1200);
    Employee e2 = new Employee();
    Employee e3 = new Employee("1133557799", "Ali", 7000);

    e2.setName("Majd");
    e2.setId("112233445a");
    e2.setSalary(15000);
        System.out.println();
        System.out.println("Name: " +e1.getName());
        System.out.println("Annual salary: " + e1.getAnnualSalary());
        System.out.println("Salary after 10% raise: " + e1.raisedSalary(10));
        System.out.println("Annual salary after raise: " + e1.getAnnualSalary());

System.out.println();


    System.out.println("Name: " +e2.getName());
    System.out.println("Annual salary: " + e2.getAnnualSalary());
    System.out.println("Salary after 10% raise: " + e2.raisedSalary(10));
    System.out.println("Annual salary after raise: " + e2.getAnnualSalary());

System.out.println();

    System.out.println("Name: " +e3.getName());
    System.out.println("Annual salary: " + e3.getAnnualSalary());
    System.out.println("Salary after 10% raise: " + e3.raisedSalary(10));
    System.out.println("Annual salary after raise: " + e3.getAnnualSalary());

System.out.println();

    System.out.println(e1);
    System.out.println(e2);
    System.out.println(e3);
}

