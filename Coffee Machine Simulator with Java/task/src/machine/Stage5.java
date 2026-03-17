//package machine;
//
//import java.util.Scanner;
//
//public class Stage5 {
//}
//
//class CoffeeMachine5 {
//    private static final Scanner SCANNER = new Scanner(System.in);
//    private static int sum = 550;
//    public static int water = 400;
//    public static int coffee_beans = 120;
//    public static int milk = 540;
//    public static int cups = 9;
//
//    public static int getWater() {
//        return water;
//    }
//
//    public static void setWater(int water) {
//        CoffeeMachine.water = water;
//    }
//
//    public static int getCoffee_beans() {
//        return coffee_beans;
//    }
//
//    public static void setCoffee_beans(int coffee_beans) {
//        CoffeeMachine.coffee_beans = coffee_beans;
//    }
//
//    public static int getMilk() {
//        return milk;
//    }
//
//    public static void setMilk(int milk) {
//        CoffeeMachine.milk = milk;
//    }
//
//    public static int getCups() {
//        return cups;
//    }
//
//    public static void setCups(int cups) {
//        CoffeeMachine.cups = cups;
//    }
//
//    public static int getSum() {
//        return sum;
//    }
//
//    public static void setSum(int sum) {
//        CoffeeMachine.sum = sum;
//    }
//
//
//    enum Action {
//        BUY, FILL, TAKE;
//
//        Action() {
//        }
//    }
//
//    public static void main(String[] args) {
//        stage5();
//    }
//
//    public static void stage5() {
//
//        do {
//            System.out.println("Please enter a desired action: " +
//                    "\"buy\", \"fill\", \"take\", \"remaining\", or \"exit\":");
//            String action = SCANNER.next();
//            // action = SCANNER.nextLine();
//            System.out.println("\n");
//
//            switch (action) {
//                case "buy":
//                    buy(SCANNER);
//                    break;
//                case "fill":
//                    fill(SCANNER);
//                    break;
//                case "take":
//                    take();
//                    break;
//                case "remaining":
//                    printInfo();
//                    break;
//                case "exit":
//                    System.out.println("I am switching off.");
//                    return;
//                default:
//                    System.out.println("Unknown action type " + action + "!");
//            }
//        } while (true);
//    }
//
//    public static void printInfo() {
//        System.out.println("The coffee machine has:");
//        System.out.println(getWater() + " ml of water");
//        System.out.println(getMilk() + " ml of milk");
//        System.out.println(getCoffee_beans() + " g of coffee beans");
//        System.out.println(getCups() + " disposable cups");
//        System.out.println("$" + getSum() + " of money");
//    }
//
//    public static void buy(Scanner SCANNER) {
//        System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");
//        String coffeeType = SCANNER.next();
//        System.out.println("\n");
//
//        switch (coffeeType) {
//            case "1": {
//                Espresso5 espresso = new Espresso5(
//                        4, 250, 16, 0);
//                if (calculateIfWeCanPrepareCoffee(espresso)) {
//                    changeResources(espresso);
//                }
//                break;
//            }
//            case "2": {
//                Latte5 latte = new Latte5(
//                        7, 350, 20, 75);
//                if (calculateIfWeCanPrepareCoffee(latte)) {
//                    changeResources(latte);
//                }
//                break;
//            }
//            case "3": {
//                Cappuccino5 cappuccino = new Cappuccino5(
//                        6, 200, 12, 100);
//                if (calculateIfWeCanPrepareCoffee(cappuccino)) {
//                    changeResources(cappuccino);
//                }
//                break;
//            }
//            case "back": {
//                break;
//            }
//            default:
//                System.out.println("Unknown coffee type!");
//        }
//
//    }
//
//    public static void sellCoffee(int cost) {
//        setSum(getSum() + cost);
//    }
//
//    public static void changeResources(Coffee5 coffee) {
//        sellCoffee(coffee.cost);
//        setWater(getWater() - coffee.water);
//        setCoffee_beans(getCoffee_beans() - coffee.coffee);
//        setCups(getCups() - 1);
//        setMilk(getMilk() - coffee.milk);
//    }
//
//    public static void fill(Scanner SCANNER) {
//        System.out.println("How much water you want to add into the coffee machine?");
//        setWater(getWater() + SCANNER.nextInt());
//
//        System.out.println("How much milk you want to add into the coffee machine?");
//        setMilk(getMilk() + SCANNER.nextInt());
//
//        System.out.println("How much coffee beans you want to add into the coffee machine?");
//        setCoffee_beans(getCoffee_beans() + SCANNER.nextInt());
//
//        System.out.println("How many disposable cups you want to add into the coffee machine?");
//        setCups(getCups() + SCANNER.nextInt());
//    }
//
//    public static void take() {
//        System.out.println("I gave you $" + getSum());
//        setSum(0);
//    }
//
//
//    public static boolean calculateIfWeCanPrepareCoffee(Coffee5 coffee) {
//        boolean state = false;
//        if (getWater() < coffee.water) {
//            System.out.println("Sorry, not enough water!");
//        } else if (getMilk() < coffee.milk) {
//            System.out.println("Sorry, not enough milk!");
//        } else if (getCoffee_beans() < coffee.coffee) {
//            System.out.println("Sorry, not enough coffee beans!");
//        } else if (getCups() < 1) {
//            System.out.println("Sorry, not enough disposable cups!");
//        } else {
//            System.out.println("I have enough resources, making you a coffee!");
//            state = true;
//        }
//        return state;
//    }
//}
//
//class Coffee5 {
//    public int water;
//    public int coffee;
//    public int milk;
//    public int cost;
//
//    Coffee5(int cost, int water, int coffee, int milk) {
//        this.cost = cost;
//        this.water = water;
//        this.coffee = coffee;
//        this.milk = milk;
//    }
//}
//
//class Latte5 extends Coffee5 {
//
//    Latte5(int cost, int water, int coffee, int milk) {
//        super(7, 350, 20, 75);
//    }
//}
//
//class Cappuccino5 extends Coffee5 {
//    public Cappuccino5(int cost, int water, int coffee, int milk) {
//        super(6, 200, 12, 100);
//    }
//}
//
//class Espresso5 extends Coffee5 {
//    public Espresso5(int cost, int water, int coffee, int milk) {
//        super(4, 250, 16, 0);
//    }
//}
