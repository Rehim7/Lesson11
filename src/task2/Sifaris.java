package task2;

import java.util.LinkedList;

public class Sifaris {
    public static void main(String[] args) {
        LinkedList<Order> sifarisler = new LinkedList<>();
        Order order = new Order("customerName","orderId");
        sifarisler.add(new Order("ferid","330"));
        sifarisler.add(new Order("metin","19"));
        sifarisler.add(new Order("esmer","11"));
        sifarisler.add(new Order("huseyn","320"));
        sifarisler.add(new Order("amil","49"));
        sifarisler.addFirst(new Order("rehim","1"));

        while (!sifarisler.isEmpty()){
            Order order1 = sifarisler.removeFirst();
            System.out.println("Sifaris catdirildi:" + order1);
            System.out.println("Qalan sifarisler :" + sifarisler.size());
            System.out.println(sifarisler);

        }




    }


}
