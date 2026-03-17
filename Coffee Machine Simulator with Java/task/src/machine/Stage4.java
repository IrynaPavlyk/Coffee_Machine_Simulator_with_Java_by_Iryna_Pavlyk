//package machine;
//
//import java.util.Scanner;
//
//public class Stage4 {
//}
//
//class CoffeeMachine4 {
//    private static final Scanner SCANNER = new Scanner(System.in);
//    public static int sum = 550;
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
//        machine.CoffeeMachine.water = water;
//    }
//
//    public static int getCoffee_beans() {
//        return coffee_beans;
//    }
//
//    public static void setCoffee_beans(int coffee_beans) {
//        machine.CoffeeMachine.coffee_beans = coffee_beans;
//    }
//
//    public static int getMilk() {
//        return milk;
//    }
//
//    public static void setMilk(int milk) {
//        machine.CoffeeMachine.milk = milk;
//    }
//
//    public static int getCups() {
//        return cups;
//    }
//
//    public static void setCups(int cups) {
//        machine.CoffeeMachine.cups = cups;
//    }
//
//    public static int getSum() {
//        return sum;
//    }
//
//    public static void setSum(int sum) {
//        machine.CoffeeMachine.sum = sum;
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
//        stage4();
//    }
//
//    public static void stage4() {
//        printInfo();
//
//        System.out.println("Please enter a desired action: " +
//                "\"buy\", \"fill\", or \"take\":");
//        String action = SCANNER.next();
//        System.out.println("\n");
//
//        switch (action) {
//            case "buy":
//                buy(SCANNER);
//                break;
//            case "fill":
//                fill(SCANNER);
//                break;
//            case "take":
//                take();
//                break;
//            default:
//                System.out.println("Unknown action type " + action);
//        }
//        printInfo();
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
//        System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino");
//        int coffeeType = SCANNER.nextInt();
//
//        switch (coffeeType) {
//            case 1: {
//                Espresso1 espresso = new Espresso1(
//                        4, 250, 16, 0);
//                sellCoffee(espresso.cost);
//                setWater(getWater() - espresso.water);
//                setCoffee_beans(getCoffee_beans() - espresso.coffee);
//                setCups(getCups() - 1);
//                break;
//            }
//            case 2: {
//                Late1 latte = new Late1(
//                        7, 350, 20, 75);
//                sellCoffee(latte.cost);
//                setWater(getWater() - latte.water);
//                setCoffee_beans(getCoffee_beans() - latte.coffee);
//                setCups(getCups() - 1);
//                setMilk(getMilk() - latte.milk);
//                break;
//            }
//            case 3: {
//                Cappuccino1 cappuccino = new Cappuccino1(
//                        6, 200, 12, 100);
//                sellCoffee(cappuccino.cost);
//                setWater(getWater() - cappuccino.water);
//                setCoffee_beans(getCoffee_beans() - cappuccino.coffee);
//                setCups(getCups() - 1);
//                setMilk(getMilk() - cappuccino.milk);
//                break;
//            }
//            default:
//                System.out.println("Unknown coffee type " + coffeeType);
//        }
//    }
//
//    public static void sellCoffee(int cost) {
//        setSum(getSum() + cost);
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
//}
//
//class Coffee1 {
//    public int water;
//    public int coffee;
//    public int milk;
//    public int cost;
//
//    Coffee1(int cost, int water, int coffee, int milk) {
//        this.cost = cost;
//        this.water = water;
//        this.coffee = coffee;
//        this.milk = milk;
//    }
//}
//
//class Late1 extends Coffee1 {
//
//    Late1(int cost, int water, int coffee, int milk) {
//        super(cost, water, coffee, milk);
//    }
//}
//
//class Cappuccino1 extends Coffee1 {
//    public Cappuccino1(int cost, int water, int coffee, int milk) {
//        super(cost, water, coffee, milk);
//    }
//}
//
//class Espresso1 extends Coffee1 {
//    public Espresso1(int cost, int water, int coffee, int milk) {
//        super(cost, water, coffee, milk);
//    }
//}