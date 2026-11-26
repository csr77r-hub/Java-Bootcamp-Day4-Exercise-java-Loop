import java.util.Scanner;
void main() {
    Scanner input=new Scanner(System.in);
//1.Write a program that prints the numbers from 1 to 100 such that:
//If the number is a multiple of 3, you need to print "Fizz" instead of that number.
//If the number is a multiple of 5, you need to print "Buzz" instead of that number.
//If the number is a multiple of both 3 and 5, you need to print "FizzBuzz"
//instead of that number.

    System.out.println("1-..............................................");
    for (int number = 1; number <= 100; number++) {
        if (number % 3 == 0 && number % 5 == 0) {
            System.out.println("FizzBuzz");
            System.out.println("...........");
        } else if (number % 3 == 0) {
            System.out.println("Fizz");
            System.out.println("...........");
        } else if (number % 5 == 0) {
            System.out.println("Buzz");
            System.out.println("...........");
        }else{
            System.out.println(number);
            System.out.println("...........");
        }
    }
    System.out.println("..............................................\n");

//2.Write a Java program to reverse a string.
//Test Data: Input a string: The quick brown fox Expected Output: Reverse
//string: xof nworb kciuq ehT

    System.out.println("2-..............................................");
    System.out.println("Enter String (The quick brown fox):");
    String sentence = input.nextLine();
    String reverseSentence = "";
    int count = sentence.length() - 1;
    while (count >= 0) {
        reverseSentence += sentence.charAt(count);
        count--;
    }
    System.out.println("String: " + reverseSentence);
    System.out.println("..............................................\n");

//3.Write a program to find the factorial value of any number entered through the keyboard.

    System.out.println("3-..............................................");
    System.out.println("What number you want find the factorial value: ");
    int numberFactorial=input.nextInt(),factorial=1,count1=1;
    while(count1<=numberFactorial){
        factorial*=count1;
        count1++;
    }
    System.out.println("Factorial ( !"+numberFactorial+" ) ="+factorial);
    System.out.println("..............................................\n");

//4.Two numbers are entered through the keyboard. Write a program to find
//the value of one number raised to the power of another. (Do not use Java
//built-in method)

    System.out.println("4-..............................................");
    System.out.print("Enter number 1: ");
    int number1 = input.nextInt();
    System.out.print("Enter number 2 power: ");
    int number2 = input.nextInt();

    int power = 1;

    for (int count2 = 1; count2 <= number2; count2++) {
        power = power * number1;
    }
    System.out.println("Value of power " + power);
        System.out.println("..............................................\n");

//5.Write a program that reads a set of integers, and then prints the sum of
//the even and odd integers.

    System.out.println("5-..............................................");
    System.out.print("Enter how many numbers: ");
    int number3 = input.nextInt();
    int even = 0, odd = 0, count3 = 1;
    for (int nuM=number3;count3 <= number3;count3++){
        System.out.print("Enter number: ");
        int number4 = input.nextInt();
        if (number4 % 2 == 0) {
            even += number4;
        } else{
            odd += number4;
        }
    }
    System.out.println("Sum even= " + even+" , "+" Sum odd= " + odd);
    System.out.println("..............................................\n");

//6.Write a program that prompts the user to input a positive integer. It
//should then output a message indicating whether the number is a prime number.

    System.out.println("6-..............................................");
    System.out.println("Enter positive integer number :");
    int number5 = input.nextInt();
    int count4 = 0;
    for (int count5 = 1; count5 <= number5; count5++) {
        if (number5 % count5 == 0) {
            count4++;
        }
    }
    if (count4 == 2) {
        System.out.println("(" + number5 + ")-Prime.");
    } else {
        System.out.println("(" + number5 + ")-Not prime.");
    }
    System.out.println("..............................................\n");

//7.Use a for loop to print headings for four weeks (Weeks 1 - 4). Then use
//another for loop to print the days (Days 1 -7) for each week.

    System.out.println("7-..............................................");
    for (int weeks = 1; weeks <= 4; weeks++) {
        System.out.println(".........");
        System.out.println("weeks" + weeks);
        System.out.println(".........");
        for (int days = 1; days <= 7; days++) {
            System.out.println("Days" + days);
        }
    }
    System.out.println("..............................................\n");

//8.Write a program thats check if the word is a palindrome or not. hint: A
//string is said to be a palindrome if it is the same if we start reading it from
//left to right or right to left.

    System.out.println("8-..............................................");
    System.out.println("Enter word to check if the word is a palindrome or not: ");
    String word = input.nextLine();
    String word1 = input.nextLine();
    String reverseWord = "";
    int count5 = word1.length() - 1;
    while (count5 >= 0) {
        reverseWord += word1.charAt(count5);
        count5--;
    }
    if (word1.equals(reverseWord)) {
        System.out.println("(" + word1 + ")-Palindrome");
    } else {
        System.out.println("(" + word1 + ")-Not palindrome");
    }
    System.out.println("..............................................\n");
    }



