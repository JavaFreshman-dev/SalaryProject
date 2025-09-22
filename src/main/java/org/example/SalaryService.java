package org.example;

import java.util.ArrayList;

public class SalaryService {

    public void salaryService() {
         ArrayList<Integer> salaries = new ArrayList<>();
        salaries.add(500);
        salaries.add(600);
        salaries.add(700);
        salaries.add(650);
        salaries.add(550);


        System.out.println("Зарплата в конце месяца:");
        for (int s : salaries) {
            System.out.println("Сотрудник получил " + s + "$");
        }


        salaries.remove(1);


        System.out.println("\nПосле увольнения:");
        for (int s : salaries) {
            System.out.println("Сотрудник получил " + s + "$");

        }
    }
}
