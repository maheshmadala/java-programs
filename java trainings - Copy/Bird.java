class Bird {

    int weight = 100;
    int height = 25;
    String colour = "Green";

    void fly() {
        System.out.println("Bird can fly");
    }

    void display() {
        System.out.println( height+ weight, color);
    }

    public static void main(String[] args) {
        Bird b = new Bird();
        b.fly();
        b.display();
    }
}