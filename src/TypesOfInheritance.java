class TypesOfInheritance {
    public static void main(String[] args) {
        Daughter m = new Daughter();
        System.out.println(m.gender);
        m.print();

        GrandDaughter u = new GrandDaughter();
        System.out.println(u.gender);
        u.print();
    }
}

class Father{
    char gender = 'M';
    void print(){
        System.out.println("Parent class");
    }
}

class Daughter extends Father{

    char gender = 'F';
}

class Son extends Father{
}

class GrandDaughter extends Daughter{

}
