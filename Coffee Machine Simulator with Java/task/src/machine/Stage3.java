//package machine;
//
//import java.util.Arrays;
//import java.util.Scanner;
//
//public class Stage3 {
//}
//
//class CoffeeMachine3 {
//    private static final Scanner SCANNER = new Scanner(System.in);
//
//    enum Amount {
//        WATER(200, "ml"),
//        MILK(50, "ml"),
//        COFFEE_BEANS(15, "g");
//
//        public final int amount;
//        public final String unit;
//
//        Amount(int amount, String unit) {
//            this.amount = amount;
//            this.unit = unit;
//        }
//    }
//
//    public static void main(String[] args) {
//
//
//        Scanner scanner = new Scanner(System.in);
//
//        // Ask for the amount of suppliers that are available
//        System.out.println("Write how many ml of water the coffee machine has:");
//        int amountOfWaterAvailable = scanner.nextInt();
//
//
//        System.out.println("Write how many ml of milk the coffee machine has:");
//        int amountOfMilkAvailable = scanner.nextInt();
//
//        System.out.println("Write how many grams of coffee beans the coffee machine has:");
//        int amountOfCoffeeBeansAvailable = scanner.nextInt();
//
//        // Ask amount of coffee cups
//        System.out.println("Write how many cups of coffee you will need:");
//        int askedNumberOfCups = SCANNER.nextInt();
//
//
//        //calculations of suppliers for ordered cups of coffee
//        int amountOfWaterOrdered = Amount.WATER.amount * askedNumberOfCups;
//        int amountOfMilkOrdered = Amount.MILK.amount * askedNumberOfCups;
//        int amountOfCoffeeBeansOrdered = Amount.COFFEE_BEANS.amount * askedNumberOfCups;
//
//        //calculations how many cups we CAN prepare
//        int canMakeCupsWater = amountOfWaterAvailable / Amount.WATER.amount;
//        int canMakeCupsMilk = amountOfMilkAvailable / Amount.MILK.amount;
//        int canMakeCupsCoffeeBeans = amountOfCoffeeBeansAvailable / Amount.COFFEE_BEANS.amount;
//        int[] cupsCan = {canMakeCupsWater, canMakeCupsMilk, canMakeCupsCoffeeBeans};
//        Arrays.sort(cupsCan);
//        int canMakeCups = cupsCan[0];
//
//
//        //calculations how many MORE cups we can prepare
//        int moreCupsWater = 0;
//        int moreCupsMilk = 0;
//        int moreCupsCoffeeBeans = 0;
//        if (amountOfWaterAvailable >= amountOfWaterOrdered) {
//            moreCupsWater = (amountOfWaterAvailable - amountOfWaterOrdered) / Amount.WATER.amount;
//        }
//        if (amountOfMilkAvailable >= amountOfMilkOrdered) {
//            moreCupsMilk = (amountOfMilkAvailable - amountOfMilkOrdered) / Amount.MILK.amount;
//        }
//        if (amountOfCoffeeBeansAvailable >= amountOfCoffeeBeansOrdered) {
//            moreCupsCoffeeBeans = (amountOfCoffeeBeansAvailable - amountOfCoffeeBeansOrdered) / Amount.COFFEE_BEANS.amount;
//        }
//
//        int[] moreCups = {moreCupsWater, moreCupsMilk, moreCupsCoffeeBeans};
//        Arrays.sort(moreCups);
//        int moreCup = moreCups[0];
//
//        System.out.println("canMakeCups: " + canMakeCups);
//        System.out.println("askedNumberOfCups: " + askedNumberOfCups);
//        System.out.println("moreCup: " + moreCup);
//
//        if (canMakeCups == askedNumberOfCups) {
//            System.out.println("Yes, I can make that amount of coffee");
//        } else if (canMakeCups > askedNumberOfCups || moreCup > 0) {
//            System.out.print("Yes, I can make that amount of coffee (and even ");
//            if (askedNumberOfCups == 1) {
//                System.out.println((moreCup + 1) + " more than that)");
//            } else {
//                System.out.println(moreCup + " more than that)");
//            }
//        } else {
//            System.out.println("No, I can make only " + canMakeCups + " cup(s) of coffee");
//        }
//
//
//    }
//}
