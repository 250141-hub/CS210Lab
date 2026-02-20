import java.util.Random;
import java.util.Scanner;

//Problem1
class LibraryBook {

    private String bookTitle = "Unknow";
    private String author = "Unknown";
    private int pages = 1;

    public LibraryBook(String bookTitle, String author, int pages) {
        if (bookTitle != null && !bookTitle.isBlank()){
            this.bookTitle = bookTitle;
        }

        if (author != null && !author.isBlank()){
            this.author = author;
        }

        if (pages > 0) {
            this.pages = pages;
        }

    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        }
    }

    public boolean isThick(){
        return pages > 500;
    }
}

//public class Week4 {
//
//    public static void main(String[] args) {
//
//        LibraryBook book1 = new LibraryBook("Kecha va Kunduz","Abdulla Qodiriy", 615);
//        LibraryBook book2 = new LibraryBook(" "," ", -500);
//
//
//        System.out.println("Title: " + book1.getBookTitle());
//        System.out.println("Author: " + book1.getAuthor());
//        System.out.println("Number of pages: " + book1.getPages());
//        System.out.println("The book is thick: " + book1.isThick());
//
//        System.out.println();
//        System.out.println("Title: " + book2.getBookTitle());
//        System.out.println("Author: " + book2.getAuthor());
//        System.out.println("Number of pages: " + book2.getPages());
//        System.out.println("The book is thick: " + book2.isThick());
//    }
//}


//Problem2
class Sensor {

    private String location;
    private double reading;

    // Constructor
    public Sensor(String location, double reading) {
        this.location = location;

        if (reading < -50.0 || reading > 50.0) {
            this.reading = 0.0;
        } else {
            this.reading = reading;
        }
    }

    public String getLocation() {
        return location;
    }

    public double getReading() {
        return reading;
    }
}

//public class Week4 {
//
//    public static void main(String[] args) {
//        Random random = new Random();
//        Sensor[] sensors = new Sensor[5];
//        double total = 0;
//        for (int i = 0; i < sensors.length; i++) {
//            String location = "Zone" + (i + 1);
//            double temperature = -100 + (200 * random.nextDouble());
//            sensors[i] = new Sensor(location, temperature);
//            total += sensors[i].getReading();
//        }
//        for (Sensor s : sensors) {
//            System.out.println(s.getLocation() + ": " + s.getReading());
//        }
//        double average = total / sensors.length;
//        System.out.println("Average Temperature: "+ average);
//    }
//}


//Problem3
class StepCounter {

    private static int totalStepsAllUsers = 0;
    private int individualSteps = 0;

    public void walk(int steps) {
        if (steps > 0) {
            individualSteps += steps;
            totalStepsAllUsers += steps;
        }
    }

    public int getIndividualSteps() {
        return individualSteps;
    }

    public static int getTotalStepsAllUsers() {
        return totalStepsAllUsers;
    }

    public static void resetGlobalSteps() {
        totalStepsAllUsers = 0;
    }
}

//public class Week4 {
//
//    public static void main(String[] args) {
//        StepCounter userA = new StepCounter();
//        StepCounter userB = new StepCounter();
//        Scanner input = new Scanner(System.in);
//
//        System.out.print("UserA: ");
//        userA.walk(input.nextInt());
//        System.out.print("UserB: ");
//        userB.walk(input.nextInt());
//        System.out.println("Total steps: " + StepCounter.getTotalStepsAllUsers());
//        System.out.println();
//
//        System.out.print("UserA: ");
//        userA.walk(input.nextInt());
//        System.out.print("UserB: ");
//        userB.walk(input.nextInt());
//        System.out.println("Total steps: " + StepCounter.getTotalStepsAllUsers());
//        System.out.println();
//
//        StepCounter.resetGlobalSteps();
//        System.out.println("Resetting global steps");
//        System.out.println("Total steps: " + StepCounter.getTotalStepsAllUsers());
//    }
//}


//Problem4
class StopWatch{

    private long startTime;
    private long endTime;

    public StopWatch() {
        startTime = System.currentTimeMillis();
    }

    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    public void start() {
        startTime = System.currentTimeMillis();
    }

    public void stop() {
        endTime = System.currentTimeMillis();
    }

    public long getElapsedTime() {
        return endTime - startTime;
    }

}

class MathTool {
    public static long factorialRecursive(int n) {
        if (n <= 1)
            return 1;
        return n * factorialRecursive(n - 1);
    }

    public static long factorialIterative(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}

//public class Week4 {
//
//    public static void main(String[] args) {
//        int number = 20;
//        int repetitions = 1000000;
//        StopWatch stopwatch = new StopWatch();
//
//        stopwatch.start();
//        for (int i = 0; i < repetitions; i++) {
//            MathTool.factorialRecursive(number);
//        }
//        stopwatch.stop();
//        long recursiveTime = stopwatch.getElapsedTime();
//
//        stopwatch.start();
//        for (int i = 0; i < repetitions; i++) {
//            MathTool.factorialIterative(number);
//        }
//        stopwatch.stop();
//        long iterativeTime = stopwatch.getElapsedTime();
//
//        System.out.println("Recursive Time: " + recursiveTime + " ms");
//        System.out.println("Iterative Time: " + iterativeTime + " ms");
//    }
//}