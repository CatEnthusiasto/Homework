//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    System.out.println("\n--Task 1--");
    var dog = 8.0;
    System.out.println("Variable dog = " + dog);
    var cat = 3.6;
    System.out.println("Variable cat = " + cat);
    var paper = 763789;
    System.out.println("Variable paper = " + paper);

    System.out.println("\n--Task 2--");
    dog = dog + 4;
    System.out.println("Variable dog = " + dog);
    cat = cat + 4;
    System.out.println("Variable cat = " + cat);
    paper = paper + 4;
    System.out.println("Variable paper = " + paper);

    System.out.println("\n--Task 3--");
    dog = dog - 3.5;
    System.out.println("Variable dog = " + dog);
    cat = cat - 1.6;
    System.out.println("Variable cat = " + cat);
    paper = paper - 7639;
    System.out.println("Variable paper = " + paper);

    System.out.println("\n--Task 4--");
    var friend = 19;
    System.out.println("Variable friend = " + friend);
    friend = friend + 2;
    System.out.println("New variable friend = " + friend);
    friend = friend / 7;
    System.out.println("Newest variable friend = " + friend);

    System.out.println("\n--Task 5--");
    var frog = 3.5;
    System.out.println("Variable frog = " + frog);
    frog = frog * 10;
    System.out.println("New variable frog = " + frog);
    frog = frog / 3.5;
    System.out.println("Newer variable frog = " + frog);
    frog = frog + 4;
    System.out.println("Newest variable frog = " + frog);

    System.out.println("\n--Task 6--");
    var boxer1 = 78.2;
    var boxer2 = 82.7;
    var boxerSumMass = boxer1 + boxer2;
    System.out.println("Общая масса двух бойцов равна " + boxerSumMass + " кг");
    var boxerRangeMass = Math.max(boxer1,boxer2) - Math.min(boxer1,boxer2);
    System.out.println("Разница между массами бойцов равна " + boxerRangeMass + " кг");

    System.out.println("\n--Task 7--");
    var boxerRemains = Math.max(boxer1,boxer2) % Math.min(boxer1,boxer2);
    System.out.println("Остаток от деления между двумя весами боксеров равен " + boxerRemains + " кг");

    System.out.println("\n--Task 8--");
    var workHours = 640;
    var workHoursPerEmployee = 8;
    var totalEmployees = workHours / workHoursPerEmployee;
    System.out.println("Всего работников в компании - " + totalEmployees + " человек(а)");
    var extraEmployees = totalEmployees + 94;
    var newWorkHoursPerEmployee = workHours / extraEmployees;
    System.out.println("Если в компании работает " + extraEmployees + " человек, то всего " +
            newWorkHoursPerEmployee + " часа(ов) работы может быть поделено между сотрудниками");
}
