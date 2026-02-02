public class App {
    public static void main(String[] args) throws Exception {
        double num = Math.PI;
        System.out.println("A pi értéke:"+num);
        System.out.println(Math.abs(-25));
        System.out.println(Math.pow(2,4));
        System.out.println(Math.sqrt(9));
        double szog = 30;
        double rad = szog * Math.PI / 180;
        System.out.println(Math.sin(rad));
        System.out.println(Math.cos(rad));
        System.out.println(Math.tan(rad));

        System.out.println(Math.round(10.6));
        System.out.println(Math.ceil(10.2));
        System.out.println(Math.floor(3.5));
        System.out.println(Math.random());



    }
}
