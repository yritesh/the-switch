package org.shiv.dsa.basics;

public class Pattern {
    public static void main(String[] args){

        System.out.println("Pattern 1:");
        pattern1();
        System.out.println("Pattern 2:");
        pattern2();
        System.out.println("Pattern 3:");
        pattern3();
        System.out.println("Pattern 4:");
        pattern4();
        System.out.println("Pattern 5:");
        pattern5();
        System.out.println("Pattern 6:");
        pattern6();
        System.out.println("Pattern 7:");
        pattern7();
        System.out.println("Pattern 8:");
        pattern8();
        System.out.println("Pattern 9:");
        pattern9();
        System.out.println("Pattern 10:");
        pattern10();
        System.out.println("Pattern 11:");
        pattern11();
        System.out.println("Pattern 12:");
        pattern12();
        System.out.println("Pattern 13:");
        pattern13();
        System.out.println("Pattern 14:");
        pattern14();
        System.out.println("Pattern 15:");
        pattern15();
        System.out.println("Pattern 16:");
        pattern16();
        System.out.println("Pattern 17:");
        pattern17();
        System.out.println("Pattern 18:");
        pattern18();
        System.out.println("Pattern 19:");
        pattern19();
        System.out.println("Pattern 20:");
        pattern20(6);
        System.out.println("Pattern 21:");
        pattern21();

    }

    private static void pattern1() {
        for(int i = 0; i < 5; i++){
            for(int j=0; j < 5; j++){
                System.out.print("* ");
            }
            System.out.print("\n");
        }
    }

    private static void pattern2() {
        for(int i = 0; i < 5; i++){
            for(int j=0; j <= i; j++){
                System.out.print("* ");
            }
            System.out.print("\n");
        }
    }
    private static void pattern3() {
        for(int i = 1; i <= 5; i++){
            for(int j=1; j <= i; j++){
                System.out.print(j);
            }
            System.out.print("\n");
        }
    }

    private static void pattern4() {
        for(int i = 1; i <= 5; i++){
            for(int j=1; j <= i; j++){
                System.out.print(i);
            }
            System.out.print("\n");
        }
    }

    private static void pattern5() {
        for(int i = 5; i > 0; i--){
            for(int j=0; j < i; j++){
                System.out.print("* ");
            }
            System.out.print("\n");
        }
    }

    private static void pattern6() {
        for(int i = 5; i > 0; i--){
            for(int j=1; j <= i; j++){
                System.out.print(j);
            }
            System.out.print("\n");
        }
    }

    private static void pattern7() {
        int blank;
        for(int i = 1; i <= 5; i++){
            blank = 5-i;
            for(int j=1; j <= i; j++){
                while(blank > 0){
                    System.out.print(" ");
                    blank--;
                }
                System.out.print("* ");
            }
            System.out.print("\n");
        }
    }

    private static void pattern8() {
        int blank;
        for(int i = 5; i > 0; i--){
            blank = 5-i;
            for(int j=0; j < i; j++){
                while(blank > 0){
                    System.out.print(" ");
                    blank--;
                }
                System.out.print("* ");
            }
            System.out.print("\n");
        }
    }

    private static void pattern9() {
        pattern7();
        pattern8();
    }

    private static void pattern10() {
        pattern2();
        pattern5();
    }

    private static void pattern11(){
        byte blinker = 1;
        for(int i = 1; i <= 5; i++){
            for(int j = 0; j < i; j++){
                System.out.print(blinker);
                if(blinker == 1){
                    blinker = 0;
                }else{
                    blinker++;
                }
            }
            System.out.print("\n");
        }
    }

    private static void pattern12(){
        int blank;
        int row = 0;
        int counter = 0;
        for(int i = 1; i < 5; i++){
            blank = 6-(row*2);
            for(int j=1; j <= i; j++){
                System.out.print(j);
                counter++;
            }
            while(blank > 0){
                System.out.print(" ");
                blank--;
            }
            while(counter > 0){
                System.out.print(counter);
                counter--;
            }
            row++;
            System.out.print("\n");
        }
    }

    private static void pattern13() {
        int counter = 1;
        for(int i = 1; i <= 5; i++){
            for(int j=1; j <= i; j++){
                System.out.print(counter++ + " ");
            }
            System.out.print("\n");
        }
    }

    private static void pattern14() {
        char x;
        for(int i = 1; i <= 5; i++){
            x = 'A';
            for(int j=1; j <= i; j++){
                System.out.print(x);
                x++;
            }
            System.out.print("\n");
        }
    }

    private static void pattern15() {
        char x;
        for(int i = 5; i > 0; i--){
            x = 'A';
            for(int j=1; j <= i; j++){
                System.out.print(x);
                x++;
            }
            System.out.print("\n");
        }
    }

    private static void pattern16() {
        char x = 'A';
        for(int i = 1; i <= 5; i++){
            for(int j=1; j <= i; j++){
                System.out.print(x);
            }
            x++;
            System.out.print("\n");
        }
    }

    private static void pattern17() {
        int blank;
        char x = 'A';
        for(int i = 1; i < 5; i++){
            blank = 5-i;
            for(int j=1; j <= i; j++){
                while(blank > 1){
                    System.out.print(" ");
                    blank--;
                }
                System.out.print(x);
                x++;
            }
            x--;
            while(x > 'A'){
                x--;
                System.out.print(x);
            }
            System.out.print("\n");
        }
    }

    private static void pattern18() {
        char xMax = 'E';
        char x;
        for(int i = 0; i < 5; i++){
            x = xMax;
            for(int j=0; j <= i; j++){
                System.out.print(x + " ");
                x++;
            }
            xMax--;
            System.out.print("\n");
        }
    }

    private static void pattern19(){
        int blank;
        int row = 0;
        int temp;
        for(int i = 5; i > 0; i--){
            blank = row*2;
            for(int j=0; j < i; j++){
                System.out.print("*");
            }
            while(blank > 0){
                System.out.print(" ");
                blank--;
            }
            temp = 0;
            while(temp < i){
                System.out.print("*");
                temp++;
            }
            System.out.print("\n");
            row++;
        }
        row = 0;
        for(int i = 0; i < 5; i++){
            blank = 8 - (row*2);
            for(int j=0; j <= i; j++){
                System.out.print("*");
            }
            while(blank > 0){
                System.out.print(" ");
                blank--;
            }
            temp = i;
            while(temp >= 0){
                System.out.print("*");
                temp--;
            }
            row++;
            System.out.print("\n");
        }
    }

    private static void pattern20(int n){
        int blank;
        int row = 0;
        int temp;
        for(int i = 0; i < n; i++){
            blank = (2*n-2) - (row*2);
            for(int j=0; j <= i; j++){
                System.out.print("*");
            }
            while(blank > 0){
                System.out.print(" ");
                blank--;
            }
            temp = i;
            while(temp >= 0){
                System.out.print("*");
                temp--;
            }
            row++;
            System.out.print("\n");
        }

        row = 1;
        for(int i = n-1; i > 0; i--) {
            blank = row * 2;
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            while (blank > 0) {
                System.out.print(" ");
                blank--;
            }
            temp = 0;
            while (temp < i) {
                System.out.print("*");
                temp++;
            }
            System.out.print("\n");
            row++;
        }
    }

    private static void pattern21(){
        int blank;
        int row = 0;
        int temp;
        for(int i = 5; i > 0; i--){
            blank = row*2;
            for(int j=0; j < i; j++) {
                if (j == 0 || i == 5) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            temp = 0;
            while(temp < i){
                if(temp == 0){
                System.out.print("*");}
                temp++;
            }
            System.out.print("\n");
            row++;
        }
        row = 0;
        for(int i = 0; i < 5; i++){
            blank = 8 - (row*2);
            for(int j=0; j <= i; j++){
                if(j==0 || i == 4) {
                    System.out.print("*");
                }
            }
            while(blank > 0){
                System.out.print(" ");
                blank--;
            }
            temp = i;
            while(temp >= 0){
                if(temp == 0) {
                    System.out.print("*");
                }
                temp--;
            }
            row++;
            System.out.print("\n");
        }
    }
}
