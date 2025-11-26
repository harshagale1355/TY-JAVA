package ass3;

interface Operation {
    double PI = 3.142;     // constant

    void area();
    void volume();
}

class Cylinder implements Operation {
    double radius, height;

    Cylinder(double r, double h) {
        radius = r;
        height = h;
    }

    public void area() {
        double area = 2 * PI * radius * (radius + height);
        System.out.println("Area of Cylinder = " + area);
    }

    public void volume() {
        double volume = PI * radius * radius * height;
        System.out.println("Volume of Cylinder = " + volume);
    }

    public static void main(String[] args) {
        Cylinder c = new Cylinder(5, 10);   // Example values
        c.area();
        c.volume();
    }
}

