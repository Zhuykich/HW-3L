//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int age = 17;
        if (age >= 18){
            System.out.println("Ты уже взрослый карасик");
        }
        else {
            System.out.println("Ты еще мелкий шпундик, подожди немного");
        }

        int temp = 6;
        if (temp < 5){
            System.out.println("На улице холодно, нужно надеть шапку");
            System.out.println("На улице " + temp + " градусов, нужно надеть шапку");
        }
        if (temp > 5){
            System.out.println("Сегодня тепло, можно идти без шапки");
            System.out.println("На улице " + temp + " градусов, можно идти без шапки");
        }
        //В задании не учтено, что человеку делать, если на улице будет 5 градусов. В дальнейших заданиях так же есть логические упущения

        int speed = 61;
        if (speed < 60){
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно");
        }
        if (speed > 60){
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф");
        }

        int age2 = 17;
        if (age2 <= 6 && age2 >= 2){
            System.out.println("Если возраст человека равен " + age2 + ", то ему нужно ходить в детский сад");
        }
        if (age2 <= 17 && age2 >= 7){
            System.out.println("Если возраст человека равен " + age2 + ", то ему нужно ходить в школу");
        }
        if (age2 <= 24  && age2 >= 18){
            System.out.println("Если возраст человека равен " + age2 + ", то ему нужно ходить в университет");
        }
        if (age2 > 24){
            System.out.println("Если возраст человека равен " + age2 + ", то ему нужно ходить на работу");
        }

        int age3 = 12;
        if (age3 < 5){
            System.out.println("Если возраст ребенка равен " + age3 + ", то ему нельзя кататься на аттракционе");
        }
        if (age3 >= 5 && age3 <= 14){
            System.out.println("Если возраст ребенка равен " + age3 + ", то ему можно кататься на аттракционе в сопровождении взрослого");
        }
        if (age3 > 14){
            System.out.println("Если возраст ребенка равен " + age3 + ", то ему можно кататься на аттракционе без сопровождения взрослого");
        }

        int passengers = 69;
        int capacity = 102;
        int sitCapacity = 60;
        if (passengers < sitCapacity){
            System.out.println("В вагоне есть сидячее место");
        }
        if (passengers >= sitCapacity && passengers < capacity){
            System.out.println("В вагоне есть стоячее место");
        }
        else{
            System.out.println("В вагоне нет мест");
        }

        int one = 1;
        int two = 2;
        int three = 3;
        if(one >= two){
            if(one >= three){
                System.out.println(one);
            }
            else{
                System.out.println(three);
            }
        }
        else{
            if(two >= three){
                System.out.println(two);
            }
            else{
                System.out.println(three);
            }
        }
    }
}