package com.dsa;

import java.util.List;
import java.util.Scanner;

import com.dsa.Model.User;
import com.dsa.Repository.UserRepository;
import com.dsa.Service.Impl.UserServiceImpl;

public class Main {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        var userRepository = new UserRepository();
        var userService = new UserServiceImpl(userRepository);
        var option = 0;
        do{
            try {
                showMenu();
            option = sc.nextInt();
            sc.nextLine(); // Limpiar el buffer
            switch (option) {
                case 1:
                    var user = createUser();
                    userService.registerUser(user);
                    System.out.println("User registered succesfully");
                    break;
                case 2: 
                var users =userService.getAllUsers(); 
                printUsers(users);
                break;
                case 3: 
                var name = readName();
                var usersFoundByName=userService.getAllUsersByName(name);
                printUsers(usersFoundByName);
                break;
                case 4:
                var email = readEmail();
                var userFound= userService.getUserByEmail(email);
                System.out.println(userFound.getName() + " - " + userFound.getEmail() + " - " + userFound.getPassword());
                break;
                case 5:
                var emailToUpdate= readEmail();
                var newEmail= readEmail();
                userService.updateUserEmail(emailToUpdate, newEmail);
                System.out.println("Action completed succesfully");
                break;
                case 6:
                var emailToUpdatePassword= readEmail();
                var password = readPassword();
                userService.updateUserPassword(emailToUpdatePassword, password);
                System.out.println("Action completed succesfully");
                break;
                case 7:
                var emailToDelete = readEmail();
                userService.deleteUser(emailToDelete);
                System.out.println("Action completed succesfully");
                break;
                case 8:
                System.out.println("Exiting.....");
                default:
                System.out.println("Invalid input, please try again");
                    break;
            }
            } catch (Exception e) {
             System.out.println("Error: "+ e.getMessage());
            }
            
        }while(option!=8);
    }

    public static void showMenu(){
        System.out.println("1. Register User");
        System.out.println("2. Get All Users");
        System.out.println("3. Get Users By Name");
        System.out.println("4. Get User By Email");
        System.out.println("5. Update User Email");
        System.out.println("6. Update User Password");
        System.out.println("7. Delete User");
        System.out.println("8. Exit");
        System.out.print("Choose an option: ");
    }



    public static String readEmail(){
        System.out.print("Enter email: ");
        var email = sc.nextLine();
        return email;
    }
    public static String readName(){
         System.out.print("Enter name: ");
        var name = sc.nextLine();
        return name;
    }

    public static String readPassword(){
         System.out.print("Enter password: ");
        var password = sc.nextLine();
        return password;
    }


    public static User createUser(){
       var name = readName();
       var email = readEmail();
       var password = readPassword();
        return new User(name, email, password);
    }

    public static void printUsers(List<User> users){
        for (var u : users) {
            System.out.println(u.getName() + " - " + u.getEmail() + " - " + u.getPassword());
        }
    }
}