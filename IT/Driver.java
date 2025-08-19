import java.util.ArrayList;
import java.util.Scanner;

public class Driver {
	// ArrayList for Dog
    private static ArrayList<Dog> dogList = new ArrayList<Dog>();
    // ArrayList for Monkey
    private static ArrayList<Monkey> monkeyList = new ArrayList<Monkey>();
    // Scanner for user input
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {


        initializeDogList();
        initializeMonkeyList();

        // loop that displays the menu, accepts the users input
        // and takes the appropriate action.

        String userInput;
        do {
        	displayMenu();
        	userInput = scanner.nextLine();
        	
        	switch (userInput) {
        	case "1":
        		intakeNewDog(scanner);
        		break;
        	case "2":
        		intakeNewMonkey(scanner);
        		break;
        	case"3":
        		reserveNewAnimal(scanner);
        		break;
        	case "4":
        		printAnimals("dog");
        		break;
        	case "5":
        		printAnimals("monkey");
        		break;
        	case "6":
        		printAnimals("available");
        		break;
        	case "q":
        		System.out.println("Exiting the application");
        		break;
        	default:
        		System.out.println("Invalid input. Please try valid input.");
        	}
        } while (!userInput.equalsIgnoreCase("q"));

    }

    // This method prints the menu options
    public static void displayMenu() {
        System.out.println("\n\n");
        System.out.println("\t\t\t\tRescue Animal System Menu");
        System.out.println("[1] Intake a new dog");
        System.out.println("[2] Intake a new monkey");
        System.out.println("[3] Reserve an animal");
        System.out.println("[4] Print a list of all dogs");
        System.out.println("[5] Print a list of all monkeys");
        System.out.println("[6] Print a list of all animals that are not reserved");
        System.out.println("[q] Quit application");
        System.out.println("Enter a menu selection");
    }


    // Adds dogs to a list for testing
    public static void initializeDogList() {
        Dog dog1 = new Dog("Spot", "German Shepherd", "male", "1", "25.6", "05-12-2019", "United States", "intake", false, "United States");
        Dog dog2 = new Dog("Rex", "Great Dane", "male", "3", "35.2", "02-03-2020", "United States", "Phase I", false, "United States");
        Dog dog3 = new Dog("Bella", "Chihuahua", "female", "4", "25.6", "12-12-2019", "Canada", "in service", true, "Canada");

        dogList.add(dog1);
        dogList.add(dog2);
        dogList.add(dog3);
    }


    // Adds monkeys to a list for testing
    //Optional for testing
    public static void initializeMonkeyList() {

    }


    // Complete the intakeNewDog method
    // The input validation to check that the dog is not already in the list
    // is done for you
    public static void intakeNewDog(Scanner scanner) {
        System.out.println("What is the dog's name?");
        String name = scanner.nextLine();
        for(Dog dog: dogList) {
            if(dog.getName().equalsIgnoreCase(name)) {
                System.out.println("\n\nThis dog is already in our system\n\n");
                return; //returns to menu
            }
        }

        // instantiate a new dog and add it to the appropriate list
        System.out.println("Enter breed:");
        String breed = scanner.nextLine();
        System.out.println("Enter gender:");
        String gender = scanner.nextLine();
        System.out.println("Enter age:");
        String age = scanner.nextLine();
        System.out.println("Enter weight:");
        String weight = scanner.nextLine();
        System.out.println("Enter date of acquisition");
        String acquisitionDate = scanner.nextLine();
        System.out.prinln("Enter country of acquisition");
        String acquisitionCountry = scanner.nextLine();
        System.out.println("Enter training status:");
        String trainingStatus = scanner.nextLine();
        System.out.println("Is the dog reserved? (True/False):");
        boolean reserved = Boolean.parseBoolean(scanner.nextLine());
        System.out.prinln("Enter in service country:");
        String inServiceCountry = scanner.nextLine();
        
        Dog newDog = new Dog(name, breed, gender, age, weight, acquisitionDate, acquisitionCountry, trainingStatus, reserved, inServiceCountry);
        doglist.add(newDog);
        System.out.println("New dog added successfully!");
    }
    
    // Intake a new monkey
    public static void intakeNewMonkey(Scanner scanner) {
        System.out.println("What is the monkey's name?");
        String name = scanner.nextLine();
        for(Monkey monkey: monkeyList) {
            if(monkey.getName().equalsIgnoreCase(name)) {
                System.out.println("\n\nThis monkey is already in our system\n\n");
                return; //returns to menu
            }
        }

        	
        	// Monkey info
        System.out.println("Enter species (Capuchin/Guenon/Macaque/Marmoset/Squirrel monkey/Tamarin):");
        String species = scanner.nextLine();
        if (!isValidMonkeySpecies(species)) {
        	System.out.println("Invalid species. Intake cancelled.");
        	return;
        	}
        	
        	
        		// create and add new monkey class
        	Monkey newMonkey = new Monkey (species, height, tailLength, bodyLength, torseLength, skullLength, neckLength );
        	monkeyList.add(newMonkey);
        	System.out.println("New monkey added successfully!");
        	}
        }

       
     public static void reserveAnimal(Scanner scanner) {
         System.out.println("Enter animal type (dog/monkey):");
         String animalType = scanner.nextLine().toLowerCase();
         System.out.println("Enter the country of service:");
         String country = scanner.nextLine();
            
         ArrayList<? extends RescueAnimal> animalList = animalType.equals("dog") ? dogList : monkeyList;
         boolean reserved = false;
            
         for (RescueAnimal animal : animalList) {
             if (animal.getInServiceLocation().equalsIgnoreCase(country) &&
            	animal.getTrainingStatus().equalsIgnoreCase("in service") &&
            	!animal.getReserved()) {
            	animal.setReseved(true);
            	System.out.p[rintln(animal.getName() + " has been reserved.");
            	reserved = true;
            	break;	
            	}
            }
            if (!reserved) {
            	System.out.println("No available " + animalType + " found in " + country);
            }
        }

       
        public static void printAnimals(String listType) {
            switch (listType) {
            case"dog":
            	for (Dog dog : dogList) {
            		System.out.println(dog);
            	}
            	break;
            case "monkey":
            	for (Monkey monkey : monkeyList) {
            		System.out.println(monkey);
            	}
            	break;
            case "available":
            	System.out.println("Available Dogs:");
            	for (Dog dog : dogList) {
            		if (dog.getTrainingStatus().equalsIgnoreCase("in service") && !dog.getReserved()) {
            			System.out.println(dog);
            		}
            	}
            	System.out.println("Available Monkeys:");
            	for (Monkey monkey : monkeyList) {
            		if (monkey.getTrainingStatus().equalsIgnoreCase("in service") && !monkey.getReserved()) {
            			System.out.println(monkey);
            		}
            	}
            	break;
            default:
            	System.out.println("Invalid list type.");
            }
        }
        
        private static boolean isValidMonkeySpecies(String species) {
        	String[] validSpecies = {"Capuchin", "Guenon", "Macaque", "Marmoset", "Squirrel Monkey", "Tamarin"};
        	for (String valid Species : validSpecies) {
        		if (validSpecies.equalsIgnoreCase(species)) {
        			return true;
        		}
        	}
            return false;
            
        }
}

