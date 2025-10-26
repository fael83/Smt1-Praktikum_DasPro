import java.util.Scanner;
public class Uas {
    static String [] index = {"Tittle", "ISBN", "Availabilty"};    
    static String[][] book = {
        {"Harry Potter", "978-3-16-148410-0", "Available"},
        {"Lord of The Ring", "978-1-843-56710-2","Available"},
        {"The Alchemist", "978-0-06-231500-7","Borrowed"},
        {"Sherlock Holmes", "978-1-566-19310-3", "Available"}
    };
    public static void main(Strng[] args) {
        System.out.println("Welcome");
        displayBook();
    }
    static void displayBook(){
    System.out.println("Index"+ "\t");
    for (int i = 0 ; i < index.length; i++){
        System.out.print(index[i] + "\t");
    }
    System.out.println();
    for (int i = 0; i < bookgth; i++){
        System.out.print(name[i] +"\t");
        for (int j = 0; j < grade[1].length; j++){
            System.out.print(grade[i][j] +"\t");
        }
        System.out.println();
    }
            }
        }
    }

}