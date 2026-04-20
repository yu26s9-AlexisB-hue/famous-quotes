package com.pluralsight;

import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

       try{
           String[] quotes = {
                   "Do not take life too seriously. You will never get out of it alive",
                   "wisdom is chasing you, but you are just too fast",
                   "Better out than in I always say.",
                   "The difference between stupidity and genius is that genius has its limits.",
                   "Better to remain silent and be thought a fool than to speak out and remove all doubt.",
                   "People say nothing is impossible, but I do nothing every day.",
                   "Never argue with stupid people, they will drag you down to their level and then beat you with experience.",
                   "When life gives you lemons, squirt someone in the eye.",
                   "Life is short. Smile while you still have teeth.",
                   "Before you marry a person, you should first make them use a computer with slow Internet to see who they really are."
           };
           System.out.print("Pick a Quote(select 1-10)");
           int index = scanner.nextInt();

           System.out.println(quotes[index]);
       }
       catch (Exception e) {
           System.out.println("Your number was out of range!");
       }
        scanner.close();
    }
}
