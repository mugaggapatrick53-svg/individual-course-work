// Prints area of each shape using dynamic binding
public static void printAreas(Shape[] shapes) {
    for (Shape s : shapes) {
        System.out.println("Area = " + s.getArea());
    }
}
// Returns shape with the largest area
public static Shape largest(Shape[] shapes) {

    Shape maxShape = shapes[0];

    for (int i = 1; i < shapes.length; i++) {
        if (shapes[i].getArea() > maxShape.getArea()) {
            maxShape = shapes[i];
        }
    }

    return maxShape;
}