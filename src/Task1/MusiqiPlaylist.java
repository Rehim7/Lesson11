package Task1;

import java.util.ArrayList;

public class MusiqiPlaylist {
    public static void main(String[] args) {
    ArrayList<String> musiqiler = new ArrayList<>();

    musiqiler.add("ev");
    musiqiler.add("tarix");
    musiqiler.add("kimse");
    musiqiler.add("insan");
    musiqiler.add("zaman");
        musiqiler.set(3,"bina");
        musiqiler.remove("kimse");


        System.out.println(musiqiler.get(0));
        System.out.println(musiqiler.get(2));


        while (!musiqiler.isEmpty()){
            musiqiler.removeFirst();
            System.out.println(musiqiler);

        }






    }



}
