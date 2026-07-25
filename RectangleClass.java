class Rectangle {

    int length;
    int breadth;

    Rectangle(int length, int breadth) {

        this.length = length;
        this.breadth = breadth;
    }

    int area() {

        return length * breadth;
    }

    void display() {

        System.out.println("Length  = " + length);
        System.out.println("Breadth = " + breadth);
        System.out.println("Area    = " + area());
    }
}

public class RectangleClass {

    public static void main(String[] args) {

        Rectangle rect = new Rectangle(10, 5);

        rect.display();
    }
}