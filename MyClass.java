package projectdavid;
import java.util.HashMap;
import java.util.Scanner;

public class MyClass {

    public static void main(String[] args){

    	HashMap<String, String> passwords = new HashMap<>();
    	passwords.put("Abram","ABC123");
    	passwords.put("Bob","DEF456");
    	passwords.put("Cal","GHI789");
    	passwords.put("Dom","321CBA");
    	passwords.put("Evan","654FED");
    	
    	HashMap<String, String> messages = new HashMap<>();
    	messages.put("Abram", "Hi Abram, Please eat the leftovers.");
    	messages.put("Bob", "Hi Bob, Happy Birthday!");
    	messages.put("Cal", "Whats up Cal?, The ceiling.");
    	messages.put("Dom", "Hey Dom, Don't forget to wash your hands.");
    	messages.put("Evan", "Hi Evan, How is your day.");
    	
    	Scanner scanner = new Scanner(System.in);
    	
    	System.out.print("Enter username: ");
    	String username = scanner.nextLine();
    	System.out.print("Enter password: ");
    	String password = scanner.nextLine();
    	
    	if (passwords.containsKey(username) && passwords.get(username).equals(password)) {
    		System.out.println("Login successfull!");
    		System.out.println("Message: " + messages.get(username));
    	} else {
    		System.out.println("Error: Invalid username or password.");
    	}
    	scanner.close();

    }
}