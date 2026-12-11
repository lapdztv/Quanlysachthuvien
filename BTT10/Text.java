public class Text {
    public static void main(String[] args) {
        Shape s1 = new Rectangle("Do", 4, 5);
        System.out.println(s1.toString());
        System.out.println("Dien Tich HCN: " + s1.getArea());

        Shape s2 = new Triangle("Xanh", 3, 6);
        System.out.println(s2.toString());
        System.out.println("Dien Tich Tam giac: " + s2.getArea());
    }
}