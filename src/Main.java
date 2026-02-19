public class Main {
    public static void main(String[] args) {
        System.out.println("=======Farm Before Some Of Our Cows passed away========");

        DairyFarm dairyFarm = new DairyFarm(1,"Molly");

        dairyFarm.giveBirth(1,2,"Belly");
        dairyFarm.giveBirth(1,3,"John");
        dairyFarm.giveBirth(2,4,"Anthony");
        dairyFarm.giveBirth(2,5,"Lui");
        dairyFarm.giveBirth(5,7,"Luna");
        dairyFarm.giveBirth(7,8,"Dina");

        dairyFarm.printFarm();

        System.out.println("=======Farm After Some Of Our Cows passed away========");

        dairyFarm.endLifeSpan(4);
        dairyFarm.endLifeSpan(3);
        dairyFarm.endLifeSpan(5);

        dairyFarm.printFarm();
    }
}