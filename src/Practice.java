import java.util.ArrayList;

// 1) LIBRARY MANAGEMENT

class Book {
    protected String title;
    protected String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void getFormat() {
        System.out.println("Generic book format");
    }
}

class EBook extends Book {

    public EBook(String title, String author) {
        super(title, author);
    }

    @Override
    public void getFormat() {
        System.out.println("Digital format");
    }
}

class PrintedBook extends Book {

    public PrintedBook(String title, String author) {
        super(title, author);
    }

    @Override
    public void getFormat() {
        System.out.println("Paper format");
    }
}

// 2) GAME CHARACTERS


class Character {

    public void attack() {
        System.out.println("Character attacks");
    }

    public void defend() {
        System.out.println("Character defends");
    }
}

class Warrior extends Character {

    @Override
    public void attack() {
        System.out.println("Warrior swings sword");
    }
}

class Mage extends Character {

    @Override
    public void attack() {
        System.out.println("Mage casts fireball");
    }
}

class Archer extends Character {

    @Override
    public void attack() {
        System.out.println("Archer shoots arrow");
    }
}


// 3) BANKING SYSTEM

class Account {

    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}

class SavingsAccount extends Account {

    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Not enough balance!");
        }
    }
}

class CheckingAccount extends Account {

    public CheckingAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) {
        balance -= amount; // overdraft allowed
    }
}


// MAIN CLASS

public class Practice {

    public static void main(String[] args){

        // 1) LIBRARY MANAGEMENT
        System.out.println("=== TASK 1: LIBRARY ===");

        ArrayList<Book> books = new ArrayList<>();
        books.add(new EBook("Java Basics", "John Smith"));
        books.add(new PrintedBook("OOP Guide", "Anna Brown"));

        for (Book b : books) {
            System.out.println("Title: " + b.title);
            System.out.println("Author: " + b.author);
            b.getFormat();
            System.out.println();
        }

        // 2) GAME CHARACTERS
        System.out.println("=== TASK 2: GAME ===");

        ArrayList<Character> characters = new ArrayList<>();
        characters.add(new Warrior());
        characters.add(new Mage());
        characters.add(new Archer());

        for (Character c : characters) {
            c.attack();
            c.defend();
            System.out.println();
        }


        // 3) BANKING SYSTEM
        System.out.println("=== TASK 3: BANK ===");

        SavingsAccount savings = new SavingsAccount(100);
        CheckingAccount checking = new CheckingAccount(100);

        savings.withdraw(120);   // not allowed
        checking.withdraw(120);  // allowed (negative)

        savings.deposit(50);
        checking.deposit(50);

        System.out.println("Savings balance: " + savings.getBalance());
        System.out.println("Checking balance: " + checking.getBalance());
    }
}