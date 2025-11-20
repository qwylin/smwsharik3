public class Test {
    public static void main(String[] args) {
        Shape s1 = new Circle(5.5, "RED", false);
        System.out.println(s1);
        System.out.println(s1.getArea());
        System.out.println(s1.getPerimeter());
        System.out.println(s1.getColor());
        System.out.println(s1.isFilled());


        Circle c1 = (Circle) s1;
        System.out.println(c1.getRadius());


        Shape s3 = new Rectangle(1.0, 2.0, "RED", false);

        Shape s4 = new Square(6.6);
        Rectangle r2 = (Rectangle) s4;

        Square sq1 = (Square) r2;
        System.out.println(sq1.getSide());
    }
}