package Singleton;

public class Singleton {
    private static Singleton instance;
    public String s;

    private Singleton(String s) {                //private constructor
        this.s = s;
    }

    public static Singleton getInstance(String s) {
        if (instance == null)
            instance = new Singleton(s);
        return instance;
    }
}
 class Main {
    public static void main(String args[]) {
        Singleton x = Singleton.getInstance("A");
        System.out.println(x.hashCode());
        Singleton y = Singleton.getInstance("B");
        System.out.println(y.hashCode());
    }
}

