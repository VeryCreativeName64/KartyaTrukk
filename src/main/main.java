package main;

import java.util.Scanner;

public class main {
    static String[] pakli = new String[21];
    static Scanner sc =new Scanner(System.in);
    
    public static void main(String[] args) {
        osszeallit();
        kirak();
        //beker();
         
    }

    private static void osszeallit() {
        String[] szinek = {"P", "T", "Z", "M"};
        String[] ertekek = {"Ász", "Kir", "Fel", "X", "IX", "VIII"};
        
        int k = 0;
        for (int i = 0; i < szinek.length; i++) {
            for (int j = 0; j < ertekek.length; j++) {
                if(k < pakli.length){
                    pakli[k++] = szinek[i] + "_" + ertekek[j];
                }
            }
        }
    }
    
    private static void kirak(){
        for (int i = 0; i < pakli.length; i++) {
            System.out.printf("%-7s".formatted(pakli[i]));
            if((i+1) % 3 == 0){
                System.out.println("");
            }
        }
    }
    
    private static int beker(){
        boolean jo;
        int oszlop;
        do {
            System.out.println("Melyik oszlop? (1-3)");
            oszlop = sc.nextInt();
            jo = oszlop >= 1 && oszlop <= 3;
        } while (!jo);
        return oszlop;
    }
    
    private static void kever() {
        String[] temp_pakli = new String[21];
        
        switch(beker()){
            case 1:
                for (int i = 1; i <= 7; i++) {
                    temp_pakli[i]    = pakli[20-(i-1)*3];
                    temp_pakli[i+7]  = pakli[19-(i-1)*3];
                    temp_pakli[i+14] = pakli[21-(i-1)*3];
                }
                break;
            case 2:
                for (int i = 1; i <= 7; i++) {
                    temp_pakli[i]    = pakli[19-(i-1)*3];
                    temp_pakli[i+7]  = pakli[20-(i-1)*3];
                    temp_pakli[i+14] = pakli[21-(i-1)*3];
                }
                break;
            case 3:
                for (int i = 1; i <= 7; i++) {
                    temp_pakli[i]    = pakli[19-(i-1)*3];
                    temp_pakli[i+7]  = pakli[21-(i-1)*3];
                    temp_pakli[i+14] = pakli[20-(i-1)*3];
                }
                break;
        }
        pakli = temp_pakli;
    }
}
