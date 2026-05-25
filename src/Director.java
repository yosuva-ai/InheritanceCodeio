class Director {
    public static void main(String[] args) {
        Suriya a = new Suriya();
        System.out.println(a.title);
        a.print();

        Atlee b = new Atlee();
        System.out.println(b.title);
        b.print();
    }
}

class Arm {
    String title = "Thuppakki";

    void print(){
        System.out.println("Comeback movie");
    }
}

class Vijay extends Arm{
    String title = "Mersal";
}

class Suriya extends Arm{
    String title = "Vaaranam Aayiram";
}

class Atlee extends Vijay{

}

