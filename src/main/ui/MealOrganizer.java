package ui;

import model.Dish;
import model.DishCollection;
import model.Member;
import model.Family;
import model.Ingredient;
import model.Ingredients;
import model.Spending;
import model.Spendings;
import persistence.dishes.JsonReaderDishCollection;
import persistence.dishes.JsonWriterDishCollection;
import persistence.family.JsonReaderFamily;
import persistence.family.JsonWriterFamily;
import persistence.ingredients.JsonReaderIngredients;
import persistence.ingredients.JsonWriterIngredients;
import persistence.spendings.JsonReaderSpendings;
import persistence.spendings.JsonWriterSpendings;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

// Meal and grocery organizer application
public class MealOrganizer {
    private static final String JSON_STORE_DISHES = "./data/dishCollection/dishCollection.json";
    private static final String JSON_STORE_INGREDIENTS = "./data/ingredients/ingredients.json";
    private static final String JSON_STORE_FAMILY = "./data/family/family.json";
    private static final String JSON_STORE_SPENDINGS = "./data/spendings/spendings.json";
    private DishCollection dishCollection;
    private Family family;
    private Ingredients ingredients;
    private Spending currentSpending;
    private Spendings spendings;
    private List<Spending> spendingList;
    private JsonWriterDishCollection jsonWriterDishes;
    private JsonReaderDishCollection jsonReaderDishes;
    private JsonWriterIngredients jsonWriterIngredients;
    private JsonReaderIngredients jsonReaderIngredients;
    private JsonWriterFamily jsonWriterFamily;
    private JsonReaderFamily jsonReaderFamily;
    private JsonWriterSpendings jsonWriterSpendings;
    private JsonReaderSpendings jsonReaderSpendings;
    private Scanner scanner;
    private int spendingIndex = -1;
    private int index = 0;

    // EFFECTS: runs the organizer application
    public MealOrganizer() throws FileNotFoundException {
        jsonWriterDishes = new JsonWriterDishCollection(JSON_STORE_DISHES);
        jsonReaderDishes = new JsonReaderDishCollection(JSON_STORE_DISHES);
        jsonWriterIngredients = new JsonWriterIngredients(JSON_STORE_INGREDIENTS);
        jsonReaderIngredients = new JsonReaderIngredients(JSON_STORE_INGREDIENTS);
        jsonWriterFamily = new JsonWriterFamily(JSON_STORE_FAMILY);
        jsonReaderFamily = new JsonReaderFamily(JSON_STORE_FAMILY);
        jsonWriterSpendings = new JsonWriterSpendings(JSON_STORE_SPENDINGS);
        jsonReaderSpendings = new JsonReaderSpendings(JSON_STORE_SPENDINGS);
        runOrganizer();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    public void runOrganizer() {
        boolean isRunning = true;
        init();
        System.out.println("\nHi, I'm your meal manager!");
        while (isRunning) {
            displayMenu();
            String input = scanner.nextLine().toLowerCase();
            if (input.equals("q")) {
                isRunning = false;
            } else {
                processMenuCommand(input);
            }
        }
        printDivider();
        System.out.println("\nThank you, bye bye!");
    }

    // MODIFIES: this
    // EFFECTS: initializes family, fridge (ingredients), dish collection, spendings and spending
    public void init() {
        scanner = new Scanner(System.in);
        scanner.useDelimiter("\r?\n|\r");
        family = new Family();
        ingredients = new Ingredients();
        spendings = new Spendings();
        spendings.addNewSpending(new Spending());
        spendingList = spendings.getSpendings();
        spendingIndex = spendingList.size() - 1;
        currentSpending = spendingList.get(spendingIndex);
        dishCollection = new DishCollection();
    }

    // EFFECTS: displays menu of options to user
    public void displayMenu() {
        System.out.println("\nPlease select an option:");
        System.out.println("\tp: plan meal");
        System.out.println("\tc: view dish collection");
        System.out.println("\tf: view fridge");
        System.out.println("\ts: view spending");
        System.out.println("\te: edit family");
        System.out.println("\ta: save application to device");
        System.out.println("\tl: load application from device");
        System.out.println("\tq: quit");
        printDivider();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    public void processMenuCommand(String input) {
        if (input.equals("p")) {
            planMeal();
        } else if (input.equals("c")) {
            viewDishCollection();
        } else if (input.equals("f")) {
            viewFridge();
        } else if (input.equals("s")) {
            viewSpending();
        } else if (input.equals("e")) {
            editFamily();
        } else if (input.equals("a")) {
            saveApp();
        } else if (input.equals("l")) {
            loadApp();
        } else {
            System.out.println("\nError... Select again");
            printDivider();
            home();
        } 
    }

    // MODIFIES: this
    // EFFECTS: displays menu for plan meal and processes user input
    public void planMeal() {
        System.out.println("\nFilter dish collection by:");
        System.out.println("\np: family prefered");
        System.out.println("\ni: available ingredients");
        System.out.println("\nt: prep time");
        System.out.println("\nr: return home");
        printDivider();
        processMealCommand();
    }

    // MODIFIES: this
    // EFFECTS: processes user input for plan meal
    public void processMealCommand() {
        String input = scanner.nextLine().toLowerCase();
        if (input.equals("p")) {
            preference();
        } else if (input.equals("i")) {
            ingredients();
        } else if (input.equals("t")) {
            time();
        } else if (input.equals("r")) {
            home();
        } else {
            System.out.println("\nError... Select again");
            printDivider();
            planMeal();
        } 
    }

    // MODIFIES: this
    // EFFECTS: returns to homepage and quits application
    public void home() {
        boolean isRunning = true;
        while (isRunning) {
            displayMenu();
            String input = scanner.nextLine().toLowerCase();
            if (input.equals("q")) {
                isRunning = false;
            } else {
                processMenuCommand(input);
            }
        }
        printDivider();
        System.out.println("\nThank you, bye bye!");
    }

    // MODIFIES: this
    // EFFECTS: display dishes filter by preference, displays dish menu, process user input
    public void preference() {
        System.out.println("\nDishes by preference:");
        index = 0;
        List<Dish> dishes = dishCollection.filterCollectionByPreference(family);
        while (true) {
            if (dishes.isEmpty()) {
                System.out.println("\nError... Dish collection is empty!");
                return;
            }
            displayDish(dishes, index);
            filteredMenu();
            printDivider();
            String input = scanner.nextLine().toLowerCase();
            if (input.equals("r")) {
                return;
            }
            processMakeMealCommand(dishes, index, input);
        }
    }

    // MODIFIES: this
    // EFFECTS: display dishes filter by available ingredients,
    //          displays dish menu, process user input
    public void ingredients() {
        System.out.println("\nDishes by available ingredients:");
        index = 0;
        List<Dish> dishes = dishCollection.filterCollectionByAvailableIngredients(ingredients);
        while (true) {
            if (dishes.isEmpty()) {
                System.out.println("\nError... Dish collection is empty!");
                return;
            }
            displayDish(dishes, index);
            filteredMenu();
            printDivider();
            String input = scanner.nextLine().toLowerCase();
            if (input.equals("r")) {
                return;
            }
            processMakeMealCommand(dishes, index, input);
        }
    }

    @SuppressWarnings("methodlength")
    // MODIFIES: this
    // EFFECTS: display dishes filter by given prep time,
    //          displays dish menu, process user input
    public void time() {
        int intInput = -1;
        do {
            System.out.println("\nEnter maximum prep time:");
            if (scanner.hasNextInt()) {
                intInput = scanner.nextInt();
                if (intInput <= 0) {
                    System.out.println("\nError... Enter a number greater then 0");
                } 
            }
        } while (intInput < 0);
        System.out.println("\nDishes that can be preped under " + intInput + " time:");
        index = 0;
        List<Dish> dishes = dishCollection.filterCollectionByPrepTime(intInput);
        while (true) {
            if (dishes.isEmpty()) {
                System.out.println("\nError... Dish collection is empty!");
                return;
            }
            displayDish(dishes, index);
            filteredMenu();
            printDivider();
            String input = scanner.nextLine().toLowerCase();
            if (input.equals("r")) {
                return;
            }
            processMakeMealCommand(dishes, index, input);
        }
    }

    // EFFECTS: displays dish having name, prep time and ingredients
    public void displayDish(List<Dish> dishes, int index) {
        Dish dish = dishes.get(index);
        String name = dish.getName();
        List<Ingredient> ingredients = dish.getIngredients();
        int time = dish.getPrepTime();
        System.out.println("\nname:" + name);
        System.out.println("preparation time:" + time);
        System.out.println("\nINGREDIENTS");
        System.out.println("-------------------");
        for (Ingredient ingredient : ingredients) {
            String name1 = ingredient.getName();
            int quantity = ingredient.getQuantity();
            System.out.println(quantity + " " + name1);
        }
        printDivider();
    }

    // EFFECTS: displays dish list menu
    public void filteredMenu() {
        System.out.println("\nPlease select an option:");
        System.out.println("\np: previous dish");
        System.out.println("\nm: make meal");
        System.out.println("\nn: next dish");
        System.out.println("\nr: return home");
    }

    // MODIFIES: this
    // EFFECTS: processes user input for make meal
    public void processMakeMealCommand(List<Dish> dishes, int index, String input) {
        if (input.equals("p")) {
            previousDish(dishes);
        } else if (input.equals("m")) {
            makeMeal(dishes.get(index));
        } else if (input.equals("n")) {
            nextDish(dishes);
        } else if (input.equals("r")) {
            home();
        } else {
            System.out.println("\nError... Select again");
            printDivider();
            filteredMenu();
        } 
    }

    // MODIFIES: this
    // EFFECTS: return previous dish, else return "This is the first dish."; update dish index
    public void previousDish(List<Dish> dishes) {
        if (index <= 0) {
            System.out.println("This is the first dish.");
        } else {
            index--;
        }
    }

    // MODIFIES: this
    // EFFECTS: return next dish, else return "This is the last dish."; update dish index
    public void nextDish(List<Dish> dishes) {
        if (index >= dishes.size() - 1) {
            System.out.println("This is the last dish.");
        } else {
            index++;
        }
    }

    // MODIFIES: this
    // EFFECTS: update fridge if able to make meal; else return grocery list for missing ingredients
    public void makeMeal(Dish dish) {
        if (dish.missingIngredients(ingredients).size() > 0) {
            System.out.println("Missing ingredients!");
            System.out.println("\nGROCERY LIST");
            System.out.println("-------------------");
            for (String ingredient : dish.missingIngredients(ingredients)) {
                System.out.println(ingredient);
            }
        } else {
            dish.makeMeal(ingredients);
            System.out.println("\nCongrats! Fridge updated.");
        }
    }

    // MODIFIES: this
    // EFFECTS: displays dish collection; else return error, displays dish collection menu,
    //          processes user input
    public void viewDishCollection() {
        System.out.println("\nDishes in collection:");
        index = 0;
        List<Dish> dishes = dishCollection.getDishCollection();
        while (true) {
            if (dishes.isEmpty()) {
                System.out.println("Error... Dish collection is empty!");
                addDish();
                return;
            }
            displayDish(dishes, index);
            dishCollectionMenu();
            printDivider();
            String input = scanner.nextLine().toLowerCase();
            scanner.nextLine();
            if (input.equals("r")) {
                return;
            }
            processDishCollectionCommand(dishes, input);
        }
    }

    // EFFECTS: displays dish collection menu
    public void dishCollectionMenu() {
        System.out.println("\nPlease select an option:");
        System.out.println("\np: previous dish");
        System.out.println("\nm: make meal");
        System.out.println("\nf: mark favourite");
        System.out.println("\nd: delete dish");
        System.out.println("\nn: next dish");
        System.out.println("\na: add dish");
        System.out.println("\nr: return home");
    }

    // MODIFIES: this
    // EFFECTS: processes user input for dish collection
    public void processDishCollectionCommand(List<Dish> dishes, String input) {
        if (input.equals("p")) {
            previousDish(dishes);
        } else if (input.equals("m")) {
            makeMeal(dishes.get(index));
        } else if (input.equals("f")) {
            makeFavourite(dishes.get(index));
        } else if (input.equals("d")) {
            deleteDish(dishes.get(index));
        } else if (input.equals("n")) {
            nextDish(dishes);
        } else if (input.equals("a")) {
            addDish();
        } else if (input.equals("r")) {
            home();
        } else {
            System.out.println("\nError... Select again");
            printDivider();
        } 
    }

    // MODIFIES: this
    // EFFECTS: mark dish as favourite
    public void makeFavourite(Dish dish) {
        String name = dish.getName();
        dish.setIsFavourite();
        System.out.println("\n" + name + " is marked favourite");
    }

    // MODIFIES: this
    // EFFECTS: delete dish from dish collection
    public void deleteDish(Dish dish) {
        String name = dish.getName();
        dishCollection.removeDishFromCollection(dish);
        System.out.println("\n" + name + " is removed from dish collection");
    }

    @SuppressWarnings("methodlength")
    // MODIFIES: this
    // EFFECTS: add dish to dish collection
    public void addDish() {
        System.out.println("\nWould you like to add a new dish to collection?");
        System.out.println("Enter y (or anything to skip)");
        String input = scanner.nextLine();
        if (!input.equals("y")) {
            return;
        }
        System.out.println("\nEnter dish name:");
        String dishName = scanner.nextLine();
        List<Ingredient> ingredients = new ArrayList<>();
        modifyIngredients(ingredients);
        System.out.println("\nEnter preperation time:");
        int time = scanner.nextInt();
        do {
            if (time <= 0) {
                System.out.println("\nError... Enter a number greater then 0");
                System.out.println("\nEnter ingredients quantity:");
                time = scanner.nextInt();
                scanner.nextLine();
            } 
        } while (time <= 0);
        Dish dish = new Dish(dishName, ingredients, time);
        dishCollection.addDishToCollection(dish);
        System.out.println("\n" + dishName + " is added to dish collection");
        scanner.nextLine();
    }

    // MODIFIES: this
    // EFFECTS: addes ingredients to ingredient list
    public void modifyIngredients(List<Ingredient> ingredients) {
        while (true) {
            System.out.println("\nEnter ingredient name (or enter done to finish):");
            String name = scanner.nextLine();
            if (name.equalsIgnoreCase("done")) {
                break;
            }
            System.out.println("Enter ingredient category:");
            String category = scanner.nextLine();
            System.out.println("Enter ingredients quantity:");
            int quantity = scanner.nextInt();
            scanner.nextLine();
            do {
                if (quantity <= 0) {
                    System.out.println("\nError... Enter a number greater then 0");
                    System.out.println("\nEnter ingredients quantity:");
                    quantity = scanner.nextInt();
                    scanner.nextLine();
                } 
            } while (quantity <= 0);
            Ingredient ingredient = new Ingredient(name, category, quantity);
            ingredients.add(ingredient);
            System.out.println("\n" + name + " is added to the ingredients");
        }
    }

    // EFFECTS: displays ingredients in fridge; else return fridge is empty
    public void viewFridge() {
        if (ingredients.getIngredients().isEmpty()) {
            System.out.println("\nFridge is empty, time to grocery shop!");
            home();
            scanner.nextLine();
            return;
        }
        System.out.println("\nINGREDIENTS IN FRIDGE");
        System.out.println("-------------------------");
        for (Ingredient ingredient : ingredients.getIngredients()) {
            String name = ingredient.getName();
            int quantity = ingredient.getQuantity();
            System.out.println("\n" + quantity + " " + name);
        }
    }

    @SuppressWarnings("methodlength")
    // MODIFIES: this
    // EFFECTS: records grocery shops, updates fridge and spending, displays spending menu,
    //          processes user input
    public void viewSpending() {
        System.out.println("\nNew month?");
        System.out.println("Enter y (or anything to skip):");
        String input = scanner.nextLine().toLowerCase();
        if (input.equals("y")) {
            spendings.addNewSpending(new Spending());
            System.out.println("\nGood job last month! Keep recording :)");
        }
        if (spendingList.isEmpty()) {
            System.out.println("\nNo spendings recorded yet.");
        } else {
            int average = spendings.averageSpending();
            System.out.println("\nYour average monthly spending on grocery is $" + average + ".");
        }
        int remain = currentSpending.remainingBudget();
        System.out.println("\nYour remaining budget on grocery is $" + remain + ".");
        printDivider();
        while (true) {
            spendingsMenu();
            printDivider();
            String command = scanner.nextLine();
            if (command.equals("r")) {
                return;
            } else {
                processSpendingsCommand(command);
            }
        }
    }

    // EFFECTS: displays spending menu
    public void spendingsMenu() {
        System.out.println("\nPlease select an option:");
        System.out.println("\nn: record new grocery shop");
        System.out.println("\nb: edit budget");
        System.out.println("\nr: return home");
    }

    // MODIFIES: this
    // EFFECTS: processes user input for spending
    public void processSpendingsCommand(String input) {
        if (input.equals("n")) {
            newGrocery();
        } else if (input.equals("b")) {
            editBudget();
        } else if (input.equals("r")) {
            home();
        } else {
            System.out.println("\nError... Select again");
            printDivider();
        } 
    }

    // MODIFIES: this
    // EFFECTS: updates spending and fridge
    public void newGrocery() {
        int amount;
        do {
            System.out.println("\nEnter $amount spent:");
            amount = scanner.nextInt();
            scanner.nextLine();

            if (amount <= 0) {
                System.out.println("\nError... Enter a number greater then 0");
            } 
        } while (amount <= 0);
        List<Ingredient> grocery = new ArrayList<>();
        modifyIngredients(grocery);
        currentSpending.addAmount(amount);
        ingredients.updateIngredients(grocery);
        System.out.println("\nFridge and monthly spending updated!");
        if (currentSpending.isOverBudget()) {
            System.out.println("\n!!!YOU ARE OVER BUDGET!!!");
        }
        int remain = currentSpending.remainingBudget();
        System.out.println("\nYour remaining budget on grocery is $" + remain + ".");
        printDivider();
    }

    // MODIFIES: spending.budget
    // EFFECTS: edits budget for this month
    public void editBudget() {
        int budget;
        do {
            System.out.println("\nEnter new $budget:");
            budget = scanner.nextInt();
            scanner.nextLine();
            if (budget < 0) {
                System.out.println("\nError... Enter a positive number");
            } 
        } while (budget < 0);
        currentSpending.setBudget(budget);
        System.out.println("\nBudget updated to $" + budget);
        printDivider();
    }

    // MODIFIES: this
    // EFFECTS: display family members, displays member menu, processes user input
    public void editFamily() {
        System.out.println("\nFamily members:");
        index = 0;
        List<Member> members = family.getFamilyMembers();
        while (true) {
            displayMember(members, index);
            memberMenu();
            printDivider();
            String input = scanner.nextLine().toLowerCase();
            scanner.nextLine();
            if (input.equals("r")) {
                return;
            } else {
                processMemberCommand(members, input);
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: display member name, return error if no member in list, ask to add member
    public void displayMember(List<Member> members, int index) {
        if (members.isEmpty()) {
            System.out.println("\nError... No member in family");
            addMember();
            return;
        }
        Member member = members.get(index);
        String name = member.getName();
        System.out.println("\nname:" + name);
        printDivider();
    }

    // EFFECTS: display member menu
    public void memberMenu() {
        System.out.println("\nPlease select an option:");
        System.out.println("\np: previous member");
        System.out.println("\nf: add preference");
        System.out.println("\ng: add allergy");
        System.out.println("\nn: next member");
        System.out.println("\na: add member");
        System.out.println("\nr: return home");
    }

    // MODIFIES: this
    // EFFECTS: processes user input for member
    public void processMemberCommand(List<Member> members, String input) {
        if (input.equals("p")) {
            previousMember(members);
        } else if (input.equals("f")) {
            addPreference(members.get(index));
        } else if (input.equals("g")) {
            addAllergy(members.get(index));
        } else if (input.equals("n")) {
            nextMember(members);
        } else if (input.equals("a")) {
            addMember();
        } else if (input.equals("r")) {
            home();
        } else {
            System.out.println("\nError... Select again");
            printDivider();
        } 
    }

    // MODIFIES: this
    // EFFECTS: return previous member, else return error; update member index
    public void previousMember(List<Member> members) {
        if (index <= 0) {
            System.out.println("This is the first member.");
        } else {
            index--;
        }
    }

    // MODIFIES: member.preference
    // EFFECTS: add member preference
    public void addPreference(Member member) {
        System.out.println("Enter dish name:");
        String dishName = scanner.nextLine();
        List<Ingredient> ingredients = new ArrayList<>();
        modifyIngredients(ingredients);
        int time;
        do {
            System.out.println("Enter preperation time:");
            time = scanner.nextInt();
            scanner.nextLine();
            if (time <= 0) {
                System.out.println("\nError... Enter a number greater then 0");
            } 
        } while (time <= 0);
        Dish dish = new Dish(dishName, ingredients, time);
        member.addPreference(dish);
        String name = member.getName();
        System.out.println("\n" + dishName + " is added to " + name + "'s preference list");
    }

    // MODIFIES: member.allergy
    // EFFECTS: add member allergy
    public void addAllergy(Member member) {
        System.out.println("Enter ingredient name:");
        String ingredientName = scanner.nextLine();
        System.out.println("Enter ingredient category:");
        String category = scanner.nextLine();
        int quantity = 0;
        Ingredient ingredient = new Ingredient(ingredientName, category, quantity);
        member.addAllergy(ingredient);
        String name = member.getName();
        System.out.println("\n" + ingredientName + " is added to " + name + "'s allergy list");
    }

    // MODIFIES: this
    // EFFECTS: return next member, else return error; update member index
    public void nextMember(List<Member> members) {
        if (index >= members.size() - 1) {
            System.out.println("This is the last member.");
        } else {
            index++;
        }
    }

    // MODIFIES: this
    // EFFECTS: add member to family
    public void addMember() {
        System.out.println("\nWould you like to add a new member to family?");
        System.out.println("Enter y (or anything to skip)");
        String input = scanner.nextLine();
        if (!input.equals("y")) {
            home();
        }
        System.out.println("\nEnter member name:");
        String name = scanner.nextLine();
        Member member = new Member(name);
        family.addFamilyMembers(member);
        System.out.println("\n" + name + " is added to family");
    }

    // EFFECTS: display a divider
    public void printDivider() {
        System.out.println("------------------------------------");
    }

     // EFFECTS: saves the application status to device
    private void saveApp() {
        try {
            jsonWriterDishes.open();
            jsonWriterDishes.write(dishCollection);
            jsonWriterDishes.close();
            jsonWriterIngredients.open();
            jsonWriterIngredients.write(ingredients);
            jsonWriterIngredients.close();
            jsonWriterFamily.open();
            jsonWriterFamily.write(family);
            jsonWriterFamily.close();
            jsonWriterSpendings.open();
            jsonWriterSpendings.write(spendings);
            jsonWriterSpendings.close();
            System.out.println("Saved application to device");
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to device");
        }
    }

    // MODIFIES: this
    // EFFECTS: loads application status from device
    private void loadApp() {
        try {
            dishCollection = jsonReaderDishes.read();
            ingredients = jsonReaderIngredients.read();
            family = jsonReaderFamily.read();
            spendings = jsonReaderSpendings.read();
            System.out.println("Loaded application status from device");
        } catch (IOException e) {
            System.out.println("Unable to read from device");
        }
    }
}