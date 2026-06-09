package se.extince;
import java.util.ArrayList;
import java.util.Scanner;

import java.util.List;



public class Main {
    List<Integer> numbers=new ArrayList<>();
    public void main() {

        while(true) {
            int thisNumber = 0;
            Scanner scanner = new Scanner(System.in);
            IO.print("Enter a number (0 to stop):");
            thisNumber = scanner.nextInt();
            if (thisNumber == 0) {
                break;
            } else{
                numbers.add(thisNumber);
                IO.println("Total: " + grandTotal() + "| Count: " + numbers.size());
            }
        }
        IO.println("--- Summary ---\n");
        IO.println("Count:\t\t" + numbers.size());
        IO.println("Total:\t\t" + grandTotal());
        IO.println("Average:\t\t" + (float) grandTotal() / (float) numbers.size());


        }
        private int grandTotal(){
        int tmp=0;
        for(int number : this.numbers)
            {
                tmp+=number;
            }
        return tmp;
        }


    }

