import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Login {
    private List<User> users;
    private User currentUser;

    public Login() {
        this.users = new ArrayList<>();
    }

    public boolean
checkUserName (String username){
    return username.contains("_") && username.length() <= 5;
}

    public boolean
checkPasswordComplexity (String password){
    if (password.length() < 8) 
        return false;
    if (!Pattern.compile("[A-Z]").matcher(password).find()) 
        return false;
    if (!Pattern.compile("[0-9]").matcher(password).find()) 
        return false;
    if (!Pattern.compile("[^a-zA-Z0-9]").matcher(password).find())
        return false;
    return true;
}

    public boolean
checkCellphoneNumber(String Cellphone){
    // Using regex to validate South African cellphone numbers with country code 
    return Pattern.compile("^(\\+27|0)[6-8][0-9]{8}$" cellphone);
} 

    public String registerUser (String firstname, String lastname, String username, String password, String cellphone){
    if (!checkUserName(username)) {
        return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.";
    }
    if (!checkPasswordComplexity(password)) {
        return "Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number, and a special character.";
    }
    if (!checkCellphoneNumber(cellphone)) {
        return "Cellphone number is not correctly formatted, please ensure that the cellphone number is a valid South African number.";
    }
}

// Check if username already exists
    for (User user : users) {
        if (user.getUsername().equals(username)) {
            return "Username already exists. Please choose a different username.";
        }
    }

// create and add new user
    User newUser = new User(firstname, lastname, username, password, cellphone);
    users.add(newUser);
    return "User registered successfully.";
}

    public boolean loginUser (String username, String password){
    for (User user : users) {
        if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
            currentUser = user;
            return true;
        }
        return false;
    }
    public String returnLoginStatus(Strung username , String password){ 
        if (loginUser(username, password)) {
            return "Login successful. Welcome " + currentUser.getFirstname() + " " + currentUser.getLastname() + "!";
        } else {return "Login failed. Incorrect username or password.";
        }
    }


//Helper method for testsing 
    public list<User> getUsers() {
        return users;
    }
}  




