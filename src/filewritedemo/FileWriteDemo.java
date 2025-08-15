/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package filewritedemo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 *
 * @author 344_1
 */
public class FileWriteDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        String fileName;
        String friendName;
        int numFriend;
        
        Scanner scan = new Scanner(System.in);
        System.out.print("How many friends do you have? ");
        numFriend = scan.nextInt();
        
        scan.nextLine();
        System.out.print("Enter file name : ");
        
        fileName=scan.nextLine();
        FileWriter fwriter = new FileWriter(fileName);
        PrintWriter outputFile = new PrintWriter(fwriter);
        
        for(int x=1;x<=numFriend;x++){
            System.out.print("Enter your friend's name : "+numFriend+" "+x+": ");
            friendName = scan.nextLine();
            outputFile.println(friendName);
        }
        outputFile.close();
        System.out.print("data written to file... ");
        FileReader freader = new FileReader(fileName);
        BufferedReader inputFile = new BufferedReader(freader);
        String str = inputFile.readLine();
        while(str != null){
            System.out.println("str");
            str = inputFile.readLine();
        }
        inputFile.close();
    }
    
}
