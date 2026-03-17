package machine;

import java.util.Scanner;


public class CoffeeMachine {
    private static final Scanner SCANNER = new Scanner(System.in);
    private int sum = 550;
    private int water = 400;
    private int coffee_beans = 120;
    private int milk = 540;
    private int cups = 9;
    private int counter = 0;

    public int getWater() {
        return this.water;
    }

    public void setWater(int water) {
        this.water = water;
    }

    public int getCoffee_beans() {
        return this.coffee_beans;
    }

    public void setCoffee_beans(int coffee_beans) {
        this.coffee_beans = coffee_beans;
    }

    public int getMilk() {
        return this.milk;
    }

    public void setMilk(int milk) {
        this.milk = milk;
    }

    public int getCups() {
        return this.cups;
    }

    public void setCups(int cups) {
        this.cups = cups;
    }

    public int getSum() {
        return this.sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }

    public int getCounter() {
        return this.counter;
    }

    public void setCounter(int counter) {
        this.counter = counter;
    }

    public static void main(String[] args) {
        CoffeeMachine machine = new CoffeeMachine();

        do {
            System.out.println("Write action (buy, fill, take, remaining, clean, exit):");
            String action = SCANNER.next();

            switch (action) {
                case "buy":
                    if (machine.getCounter() >= 10) {
                        System.out.println("I need cleaning!");
                        break;
                    }
                    machine.buy(SCANNER);
                    break;
                case "fill":
                    machine.fill(SCANNER);
                    break;
                case "take":
                    machine.take();
                    break;
                case "remaining":
                    machine.printInfo();
                    break;
                case "clean":
                    machine.setCounter(0);
                    System.out.println("I have been cleaned!");
                    break;
                case "exit":
                    System.out.println("I am switching off.");
                    return;
                default:
                    System.out.println("Unknown action type " + action + "!");
            }
        } while (true);
    }


    public void printInfo() {
        System.out.println("The coffee machine has:");
        System.out.println(getWater() + " ml of water");
        System.out.println(getMilk() + " ml of milk");
        System.out.println(getCoffee_beans() + " g of coffee beans");
        System.out.println(getCups() + " disposable cups");
        System.out.println("$" + getSum() + " of money");
    }


    public void buy(Scanner SCANNER) {
        System.out.println("What do you want to buy? 1 - espresso, 2 - latte," +
                " 3 - cappuccino, back - to main menu:");
        String coffeeType = SCANNER.next();
        System.out.println();

        switch (coffeeType) {
            case "1": {
                Espresso espresso = new Espresso();
                if (checkIfWeCanPrepareCoffee(espresso)) {
                    changeResources(espresso);
                }
                break;
            }
            case "2": {
                Latte latte = new Latte();
                if (checkIfWeCanPrepareCoffee(latte)) {
                    changeResources(latte);
                }
                break;
            }
            case "3": {
                Cappuccino cappuccino = new Cappuccino();
                if (checkIfWeCanPrepareCoffee(cappuccino)) {
                    changeResources(cappuccino);
                }
                break;
            }
            case "back": {
                break;
            }
            default:
                System.out.println("Unknown coffee type!");
        }

    }


    public void sellCoffee(int cost) {
        setSum(getSum() + cost);
        this.setCounter(this.getCounter() + 1);
    }


    public void changeResources(Coffee coffee) {
        sellCoffee(coffee.cost);
        setWater(getWater() - coffee.water);
        setCoffee_beans(getCoffee_beans() - coffee.coffee);
        setCups(getCups() - 1);
        setMilk(getMilk() - coffee.milk);
    }


    public void fill(Scanner SCANNER) {
        System.out.println("How much water you want to add into the coffee machine?");
        setWater(getWater() + SCANNER.nextInt());

        System.out.println("How much milk you want to add into the coffee machine?");
        setMilk(getMilk() + SCANNER.nextInt());

        System.out.println("How much coffee beans you want to add into the coffee machine?");
        setCoffee_beans(getCoffee_beans() + SCANNER.nextInt());

        System.out.println("How many disposable cups you want to add into the coffee machine?");
        setCups(getCups() + SCANNER.nextInt());
    }


    public void take() {
        System.out.println("I gave you $" + getSum());
        setSum(0);
    }


    public boolean checkIfWeCanPrepareCoffee(Coffee coffee) {
        if (getWater() < coffee.water) {
            System.out.println("Sorry, not enough water!");
        } else if (getMilk() < coffee.milk) {
            System.out.println("Sorry, not enough milk!");
        } else if (getCoffee_beans() < coffee.coffee) {
            System.out.println("Sorry, not enough coffee beans!");
        } else if (getCups() < 1) {
            System.out.println("Sorry, not enough disposable cups!");
        } else {
            System.out.println("I have enough resources, making you a coffee!");
            return true;
        }
        return false;
    }
}

abstract class Coffee {
    public int water;
    public int coffee;
    public int milk;
    public int cost;

    Coffee(int cost, int water, int coffee, int milk) {
        this.cost = cost;
        this.water = water;
        this.coffee = coffee;
        this.milk = milk;
    }
}

class Latte extends Coffee {

    public Latte() {
        super(7, 350, 20, 75);
    }
}

class Cappuccino extends Coffee {
    public Cappuccino() {
        super(6, 200, 12, 100);
    }
}

class Espresso extends Coffee {
    public Espresso() {
        super(4, 250, 16, 0);
    }
}