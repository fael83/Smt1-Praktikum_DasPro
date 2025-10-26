import java.util.Scanner;

public class UAS {
    static String [] index = {"Tittle", "  ISBN", "  Availabilty"};    
    static String[][] book = {
        {"Harry Potter    ", "978-3-16-148410-0", "Available"},
        {"Lord of The Ring", "978-1-843-56710-2","Available"},
        {"The Alchemist   ", "978-0-06-231500-7","Borrowed"},
        {"Sherlock Holmes ", "978-1-566-19310-3", "Available"}
    };
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Welcome to Library!");
            displayBook();
            System.out.print("You want to Borrow/Return (0 to exit): ");
            String choice = sc.next();
            if (choice.equalsIgnoreCase("borrow")) {
                borrowBook();
                continue;
            }
            if (choice.equalsIgnoreCase("return")) {
                returnBook();
                continue;
            }
            else if (choice.equalsIgnoreCase("0")){
                System.out.println("Thank You!");
                break;
            }
            else {
                continue;
            }
        }
    }
    static void displayBook(){
    System.out.print("Index"+ "\t");
    for (int i = 0 ; i < index.length; i++){
        System.out.print(index[i] + "\t              ");
    }
    System.out.println();
    int angka = 0;
    for (int i = 0; i < book.length; i++){
        System.out.print((angka+1) +"\t");
        angka++;
        for (int j = 0; j < book[1].length; j++){
            System.out.print( book[i][j] +"\t");
        }
        System.out.println();
        }
    }
    static void borrowBook(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Select book by index: ");
        int index= sc.nextInt();
        while (true) {
            if (index < 5) {
                System.out.println("Select index (1-4)");
                break;
            }
        } 
        if (book[index-1][2] == "Borrowed") {
            System.out.println("The book is borrowed.");
        }
        else{
        book[index-1][2] = "Borrowed";
        System.out.println("The book index " + index + " is Borrowed");
        }
        System.out.println();
    }
    static void returnBook(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Select the book that you want to return by index: ");
        int index = sc.nextInt();
        while (true) {
            if (index < 5) {
                System.out.println("Select index (1-4)");
                break;
            }
        } 
        book[index-1][2] = "Available";
        System.out.println("The book index " + index + " is Available");
        System.out.println();
    }
}
