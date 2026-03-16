package com.main;

import com.dao.UserDAO;
import com.dao.ItemDAO;
import com.model.User;
import com.model.Item;
import com.service.ItemService;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        ItemDAO itemDAO = new ItemDAO();
        ItemService service = new ItemService();

        while(true){

            System.out.println("\n1 Register");
            System.out.println("2 Login");
            System.out.println("3 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if(choice==1){

                System.out.print("Username: ");
                String u = sc.nextLine();

                System.out.print("Password: ");
                String p = sc.nextLine();

                userDAO.register(new User(u,p));
            }

            else if(choice==2){

                System.out.print("Username: ");
                String u = sc.nextLine();

                System.out.print("Password: ");
                String p = sc.nextLine();

                User user = userDAO.login(u,p);

                if(user!=null){

                    while(true){

                        System.out.println("\n1 Report Lost Item");
                        System.out.println("2 Report Found Item");
                        System.out.println("3 View Lost Items");
                        System.out.println("4 View Found Items");
                        System.out.println("5 Search Match");
                        System.out.println("6 Logout");

                        int c = sc.nextInt();
                        sc.nextLine();

                        if(c==1){

                            System.out.print("Item name: ");
                            String name = sc.nextLine();

                            System.out.print("Description: ");
                            String desc = sc.nextLine();

                            System.out.print("Location: ");
                            String loc = sc.nextLine();

                            itemDAO.reportItem(
                                    new Item(name,desc,loc,"LOST",user.getUserId())
                            );
                        }

                        else if(c==2){

                            System.out.print("Item name: ");
                            String name = sc.nextLine();

                            System.out.print("Description: ");
                            String desc = sc.nextLine();

                            System.out.print("Location: ");
                            String loc = sc.nextLine();

                            itemDAO.reportItem(
                                    new Item(name,desc,loc,"FOUND",user.getUserId())
                            );
                        }

                        else if(c==3){

                            itemDAO.viewItems("LOST");
                        }

                        else if(c==4){

                            itemDAO.viewItems("FOUND");
                        }

                        else if(c==5){

                            System.out.print("Enter keyword: ");
                            String k = sc.nextLine();

                            service.matchLostItems(k);
                        }

                        else if(c==6){

                            break;
                        }
                    }
                }
                else{
                    System.out.println("Invalid login.");
                }
            }

            else{
                System.exit(0);
            }
        }
    }
}