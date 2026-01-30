import java.util.Scanner;

public class Exercise1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //problem 0
//        String line = "--------------------------------";
//        System.out.printf("%s%n", line);
//        System.out.printf("%5sJava's Primitive Types%n%5s(printf table example)%n", "", "");
//        System.out.printf("%s%n", line);
//        System.out.println("| CATEGORY   | NAME     | BITS |");
//        System.out.printf("%s%n", line);
//        System.out.printf("| %-11s| %-9s| %04d |%n", "Floating", "double", 64);
//        System.out.printf("| Floating   | float    | %04d |%n", 32);
//        System.out.printf("| Integral   | long     | %04d |%n", 64);
//        System.out.printf("| Integral   | int      | %04d |%n", 32);
//        System.out.printf("| Integral   | char     | %04d |%n", 16);
//        System.out.printf("| Integral   | short    | %04d |%n", 16);
//        System.out.printf("| Integral   | byte     | %04d |%n", 8);
//        System.out.printf("| Integral   | boolean  | %04d |%n", 1);

        //problem 1
//        System.out.printf("Yusuf%n68 Miro Street%nFairfield%nConnecticut 06825%nUNITED STATES OF AMERICA");

        //problem 2
//        System.out.print("Your name: ");
//        String name = scanner.nextLine();
//        System.out.printf("Hi, %s!", name);

        //problem 3
//        System.out.printf("Area: %f%nPerimeter: %f", 4.5*7.9, 2*(4.5+7.9));

        //problem 4
//        System.out.print("Radius and length of cylinder: ");
//        double radius, length;
//        radius = scanner.nextDouble();
//        length = scanner.nextDouble();
//        scanner.nextLine();
//        double surfaceArea = 2 * Math.PI * length;
//        double volume = Math.PI * radius * radius * length;
//        System.out.printf("Surface area: %.2f meters squared.%nVolume: %.2f meters cubed.%n", surfaceArea, volume);

        //problem 5
//        System.out.print("Side length and height of equilateral triangle: ");
//        double length, height;
//        length = scanner.nextDouble();
//        height = scanner.nextDouble();
//        scanner.nextLine();
//        double area = (Math.sqrt(3)/4) * length * length;
//        double volume = area * height;
//        System.out.printf("Area of triangle: %.2f%nVolume of triangular prism: %.3f", area, volume);

        //problem 6
//        System.out.print("Cost of your meal: ");
//        double cost;
//        cost = scanner.nextDouble();
//        scanner.nextLine();
//        double taxAmount = .12 * cost;
//        double tipAmount = .18 * cost;
//        double total = taxAmount + tipAmount + cost;
//        System.out.printf("Tax amount: %.2f%nTip amount: %.2f%nGrand total: %.2f", taxAmount, tipAmount, total);

        //problem 7
//        System.out.print("Enter driving distance: ");
//        double distance, fuelEfficiency, pricePerGallon;
//        distance = scanner.nextDouble();
//        System.out.print("Enter miles per gallon: ");
//        fuelEfficiency = scanner.nextDouble();
//        System.out.print("Enter price per gallon: ");
//        pricePerGallon = scanner.nextDouble();
//        double gallons = distance / fuelEfficiency;
//        double cost = pricePerGallon * gallons;
//        System.out.printf("Cost of driving is $%.2f", cost);

        //problem 8
        System.out.print("Enter a 4 digit number: ");
        int num, digit;
        num = scanner.nextInt();
        while (num > 0) {
            digit = num % 10;
            System.out.print(digit + " + ");
            num /= 10;
        }

        scanner.close();
    }
}
