class VoidParamDemo {

    void greet(String name) {
        System.out.println("Hello" +name);
    }

    public static void main(String[] args) {

        VoidParamDemo pd = new VoidParamDemo();
        pd.greet(" Mahesh");
    }
}