package org.alibarandemir;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Course mat = new Course("Mat");
        Course fizik= new Course("Fizik");

        Scanner scn= new Scanner(System.in);
        System.out.println("Mat notu:");
        int matNote= scn.nextInt();
        System.out.println("Fizik notu:");
        int fizikNote= scn.nextInt();

        if(mat.isValidNote(matNote)&& fizik.isValidNote(fizikNote)){
            int avg= (fizikNote+matNote)/2;
            if(avg>=55){
                System.out.println("Geçtiniz");
            }
            else {
                System.out.println("Geçmediniz");
            }
        }
        else{
            System.out.println("Geçersiz durum");
        }

    }
}