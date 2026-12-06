/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.proj4;

/**
 *
 * @author PC
 */
public class Proj4 {

    public static void main(String[] args) {

        int[] numbers = {20, 60, 80, 30, 90, 40};

        int count = 0;

        for (int number : numbers) {

            if (number > 50) {
                count++;
            }
        }

        System.out.println("Count = " + count);
    }
}
