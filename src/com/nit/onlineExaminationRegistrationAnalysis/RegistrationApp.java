
package com.nit.onlineExaminationRegistrationAnalysis;

import java.util.Scanner;

public class RegistrationApp {

    public static void main(String[] args) {

        RegistrationManager rm = new RegistrationManager();

        Scanner sc = new Scanner(System.in);

        acceptRegistrationDetails(rm, sc);

        displayRegistrationReport(rm);

        System.out.println("Enter search ID : ");
        int searchId = sc.nextInt();

        if (rm.searchRegistration(searchId)) {
            System.out.println("Registration Id " + searchId + " is registered");
        }
        else {
            System.out.println("Registration Id " + searchId + " is Not registered");
        }

    }

    public static void acceptRegistrationDetails(RegistrationManager rm, Scanner sc) {

        System.out.println("Enter number of Registrations : ");
        int n = sc.nextInt();

        System.out.println("Enter Registration ID's : ");

        for (int i = 1; i <= n; i++) {
            rm.addRegisdtration(sc.nextInt());
        }
    }

    public static void displayRegistrationReport(RegistrationManager rm) {

        System.out.println("Total registration attempts : " + rm.registrationAttempt.size());

        System.out.println("Total Unique registrations : " + rm.uniqueRegistrations.size());

        System.out.println("Duplicate registration attempts : " + rm.countDuplicateAttemps());

        System.out.println();

        rm.displayUniqueRegistration();

        System.out.println("Maximum Registration frequency : " + rm.getMaximumFrequency());

        System.out.println("Most frequency Registred IDs : ");

        rm.displayMostFrequentRegidstrations();
    }

}
