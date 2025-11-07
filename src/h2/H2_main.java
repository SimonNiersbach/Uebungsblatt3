package h2;

import java.util.Scanner;

public class H2_main {
    public static void main(String[] args) {
        int jahr = 2104;
        boolean schalt = false;

        if(jahr % 4 == 0){
            if(jahr % 100 == 0){
                if(jahr % 400 == 0){
                    schalt = true;
                } else{
                    schalt = false;
                }
            } else{
                schalt = true;
            }
        }

        // System.out.println("Schaltjahr: " + schalt);

    }
}
