//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
            var dog = 8.0;
            System.out.println(dog);
            var cat = 3.6;
            System.out.println(cat);
            var paper = 763789;
            System.out.println(paper);
            dog = dog + 4;
            System.out.println(dog);
            cat = cat + 4;
            System.out.println(cat);
            paper = paper + 4;
            System.out.println(paper);
            dog = dog - 3.5;
            System.out.println(dog);
            cat = cat - 1.6;
            System.out.println(cat);
            paper = paper - 7639;
            System.out.println(paper);

            var friend = 19;
            System.out.println(friend);
            friend = friend + 2;
            System.out.println(friend);
            friend = friend / 7;
            System.out.println(friend);

            var frog = 3.5;
            System.out.println(frog);
            frog = frog * 10;
            System.out.println(frog);
            frog = frog / 3.5;
            System.out.println(frog);
            frog = frog + 4;
            System.out.println(frog);

            var mass1 = 78.2;
            System.out.println(mass1);
            var mass2 = 82.7;
            System.out.println(mass2);
            var totalMass = mass1 + mass2;
            System.out.println("общая масса = " + totalMass + " кг ");
            var difference = mass2 - mass1;
            System.out.println("разница между массами бойцов = " + difference + " кг ");
            double remainder = mass2 % mass1;
            System.out.println("остаток от деления = " + remainder + " кг ");

            var totalHours = 640;
            System.out.println(totalHours);
            var hoursPerPerson = 8;
            System.out.println(hoursPerPerson);
            var workers = totalHours / hoursPerPerson;
            System.out.println("всего работников в компании - " + workers + " человек ");
            var totalWorkers = workers + 94;
            System.out.println(totalWorkers);
            var timeForOne = totalHours / totalWorkers;
            System.out.println("Если в компании работает " + totalWorkers + " то всего " + timeForOne + " часов работы может быть поделено между сотрудниками ");
        }
    }
}