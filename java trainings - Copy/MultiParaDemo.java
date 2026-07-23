class MultiParamDemo {

    int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

       MultiParamDemo mp = new MultiParamDemo();

        int result = mp.add(10, 20);

        System.out.println("Result: " + result);
    }
}