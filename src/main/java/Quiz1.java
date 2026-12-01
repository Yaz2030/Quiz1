import java.util.ArrayList;
import java.util.Scanner;

public class Quiz1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        //Q1 Write a Java program that accept three numbers from the user and print the largest number .
        System.out.print("Enter a first integer: ");
        int num1 = sc.nextInt();
        System.out.print("Enter a second integer: ");
        int num2 = sc.nextInt();
        System.out.print("Enter a third integer: ");
        int num3 = sc.nextInt();

        if (num1 >= num2 && num1 >= num3){
            System.out.print("The largest number is: " + num1);
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println("The largest number is: " + num2);
        }else {
            System.out.print("The largest number is: " + num3);
        }


        //Q2 Write a Java program that accept a String and a number from the user, then print the character at the given index( the number) .
        System.out.print("Please enter a string: ");
        String sentence = sc.nextLine();
        System.out.print("Now enter the number of index you want: ");
        int index = sc.nextInt();

        while( !(index < sentence.length()) ) {
            System.out.print("Try again by another number must be smaller than " + sentence.length() + ": ");
            index = sc.nextInt();
        }
        System.out.print("The character its index(" + index + ") is: " + sentence.charAt(index));


        //Q3 Write a Java program that allows the user to enter numbers repeatedly until they choose to stop, then displays the total sum of all entered numbers.
        System.out.print("Please enter a many integers as you want. (To stop enter number zero \"0\": ");
        int num = sc.nextInt();
        int sum = 0;

        while(num != 0){
            sum += num;
            System.out.print("Enter another integer or zero to stop: ");
            num = sc.nextInt();
        }
        System.out.print("The sum of numbers you entered is: " + sum);


        //Q4 Write a Java program to determine whether each number in a given array is positive or negative.
        int[] numbers = {10, -21, 30, 31, -25};

        for (int i = 0; i < numbers.length; i++){
            if (numbers[i] % 2 == 0){
                System.out.println(numbers[i] + " is positive number");
            } else if (numbers[i] % 2 != 0) {
                System.out.println(numbers[i] + " is negative number");
            }else {
                System.out.println(numbers[i] + " is zero number.");
            }
        }


        //Q5 Write a Java program to find the shortest word in a given array of strings
        ArrayList<String> words = new ArrayList<>();
        words.add("Tuwaiq"); //words.get(0)
        words.add("Bootcamp");//words.get(1)
        words.add("Student");//words.get(2)
        words.add("JAVA");//words.get(3)

        System.out.println(words);


        String shortestWord = "";

        for (int i = 0; i < words.size(); i++){
           if (words.getFirst().length() < words.get(i).length()){
               shortestWord = words.getFirst();
           }else {
               shortestWord = words.get(i);
           }
        }
        System.out.print("The shortest word is: " + shortestWord);




    }
}
