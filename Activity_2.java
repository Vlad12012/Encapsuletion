class Shape {
    public double getArea() {
        return 0;
    }
}

class Triangle extends Shape {
    private double base;
    private double height;
    public Triangle(double base, double height) {
    this.base = base;
    this.height = height;
    }

    public double getArea() {
    return 0.5 * base * height;
    }
}

class Square extends Shape {
    private double side;
    public Square(double side) {
    this.side = side;
    }

    public double getArea() {
    return side * side;
    }
}

class Activity_2 {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[2];
        shapes[0] = new Square(5);
        shapes[1] = new Triangle(2, 12);

        System.out.println("Area of Square: " + shapes[0].getArea());
        System.out.println("Area of Triangle: " + shapes[1].getArea());
    }
}