package POOudemy.Composicao;

import POOudemy.Composicao.Entities.Departament;
import POOudemy.Composicao.Entities.HourContract;
import POOudemy.Composicao.Entities.Worker;
import POOudemy.Composicao.Entities.enums.WorkerLevel;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class CodigoPrincipal {
    static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.print("Enter departament's name: ");
        String dpName = sc.nextLine();

        System.out.println("Enter worker data: ");

        System.out.println("Name: ");
        String name = sc.nextLine();
        System.out.println("Level: (JUNIOR, MID_LEVEL, SENIOR) ");
        String level = sc.nextLine();
        System.out.println("Base salary: ");
        Double salary = sc.nextDouble();

        Worker w1 = new Worker(name, WorkerLevel.valueOf(level), salary, new Departament(dpName));

        System.out.println("How many contracts to this worker?: ");

        int num = sc.nextInt();

        for (int i = 0; i < num; i++) {
            System.out.println("Enter contract #" + (i + 1) + " data: ");
            System.out.print("Date(DD/MM/YYYY): ");
            Date contractDate = sdf.parse(sc.next());
            System.out.print("Value per hour: ");
            double valuePerHour = sc.nextDouble();
            System.out.print("Duration(hours): ");
            int hours = sc.nextInt();
            HourContract contract = new HourContract(contractDate, valuePerHour, hours);
            w1.addContract(contract);
        }

        System.out.println();
        System.out.println("Enter Month and year to calculate income (MM/YYYY)");
        String monthAndYear = sc.next();
        int month = Integer.parseInt(monthAndYear.substring(0, 2));
        int year = Integer.parseInt(monthAndYear.substring(3));

        System.out.println("Name: "+w1.getName());
        System.out.println("Departament: "+w1.getDepartament().getName());
        System.out.println("Income for: "+monthAndYear+": "+String.format("%.2f",w1.income(year, month)));


        sc.close();
    }
}