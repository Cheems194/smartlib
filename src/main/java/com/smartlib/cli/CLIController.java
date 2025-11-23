package com.smartlib.cli;

import com.smartlib.service.LibraryService;
import com.smartlib.model.*;

import java.util.List;
import java.util.Scanner;

public class CLIController {
    private final LibraryService service = new LibraryService();

    public void start(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Smart Library (In-Memory) CLI");
        while(true){
            System.out.println("\n1) Register User  2) Add Book  3) Borrow  4) Return  5) List Books  6) List Users  7) List Loans  8) Overdue  9) Exit");
            String opt = sc.nextLine();
            try{
                switch(opt){
                    case "1":
                        System.out.print("Name: "); String name=sc.nextLine();
                        System.out.print("Email: "); String email=sc.nextLine();
                        var u=service.registerUser(name,email,"MEMBER");
                        System.out.println("User Registered: "+u);
                        break;
                    case "2":
                        System.out.print("Title: "); String title=sc.nextLine();
                        System.out.print("Author: "); String author=sc.nextLine();
                        System.out.print("Copies: "); int c=Integer.parseInt(sc.nextLine());
                        var b=service.addBook(title,author,c);
                        System.out.println("Book added: "+b);
                        break;
                    case "3":
                        System.out.print("UserId: "); int uid=Integer.parseInt(sc.nextLine());
                        System.out.print("BookId: "); int bid=Integer.parseInt(sc.nextLine());
                        var loan=service.borrowBook(uid,bid);
                        System.out.println("Borrowed: "+loan);
                        break;
                    case "4":
                        System.out.print("LoanId: "); int lid=Integer.parseInt(sc.nextLine());
                        service.returnBook(lid);
                        System.out.println("Returned loan " + lid);
                        break;
                    case "5":
                        List<Book> books = service.listBooks(); books.forEach(System.out::println); break;
                    case "6":
                        service.listUsers().forEach(System.out::println); break;
                    case "7":
                        service.listLoans().forEach(System.out::println); break;
                    case "8":
                        service.getOverdueLoans().forEach(System.out::println); break;
                    case "9":
                        System.out.println("Bye"); return;
                    default:
                        System.out.println("Invalid option");
                }
            } catch(Exception e){ System.err.println("Error: "+e.getMessage()); }
        }
    }
}
