class Rec {
    private double length;
    private double width;

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public void setLength(double length) {
        if (length < 0) {
            this.length = 0;
        } else {
            this.length = length;
        }
    }

    public void setWidth(double width) {
        if (width < 0) {
            this.width = 0;
        } else {
            this.width = width;
        }
    }

    public double calculateArea() {
        return length * width;
    }
}

public class _1_RectangleAreaCalculator {
    public static void main(String[] args) {
        Rec rect1 = new Rec();

        rect1.setLength(5.0);
        rect1.setWidth(3.0);
        System.out.println("First input of Length : " +rect1.getLength() );
        System.out.println("First input of Width : " +rect1.getWidth() );
        System.out.println("The Area of Rectangle is : "+rect1.calculateArea());
        System.out.println();
        rect1.setLength(7.0);
        rect1.setWidth(-2.0);
        System.out.println("Second input of Length : " +rect1.getLength() );
        System.out.println("Second input of Width : " +rect1.getWidth() );
        System.out.println("The Area of Rectangle is : "+rect1.calculateArea());
    }
}
