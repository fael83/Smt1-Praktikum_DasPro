public class ValidLeaveDemo {
    public static void main(String[] args) {
        boolean validLeave = false;
        
        System.out.println("validLeave is: " + validLeave);
        System.out.println("!validLeave is: " + !validLeave);
        
        if (!validLeave) {
            System.out.println("The leave is not valid.");
        }
        
        validLeave = true;
        
        System.out.println("\nAfter changing validLeave to true:");
        System.out.println("validLeave is: " + validLeave);
        System.out.println("!validLeave is: " + !validLeave);
        
        if (!validLeave) {
            System.out.println("This line won't be printed.");
        } else {
            System.out.println("The leave is now valid.");
        }
    }
}