class Cat {

    int weight = 500;
    int height = 50;
    String colour = "black";

    void fly() {
        System.out.println("Cat can fly");
    }

    void display() {
        System.out.println("Weight: " + weight + 
                           " Height: " + height + 
                           " Colour: " + colour);
    }

    public static void main(String[] args) {

        Cat c = new Cat();

        c.display();
        c.fly();
    }
}