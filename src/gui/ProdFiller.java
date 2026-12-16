package gui;

import all_products.PatrascuMarian.DigitalProduct;
import all_products.PatrascuMarian.PhysicalProduct;

import java.util.Scanner;

public class ProdFiller {


    public static void filterPhysicalByMaterialAndColor(Object[] vectorPhysicalProduct, String Material, String Color) {
        boolean found = false;

        for (Object pp : vectorPhysicalProduct) {
            PhysicalProduct p = (PhysicalProduct) pp;
            if (p.getMaterial().equalsIgnoreCase(Material) && p.getColor().equalsIgnoreCase(Color)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No PhysicalProduct match the conditions");
        }
    }

    public static void filterPhysicalByNameAndWarranty(Object[] vectorPhysicalProduct, String Name, int Warranty) {
        boolean found = false;

        for (Object pp : vectorPhysicalProduct) {
            PhysicalProduct p = (PhysicalProduct) pp;
            if (p.getName().equalsIgnoreCase(Name) && p.getWarranty() > Warranty) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No PhysicalProduct match the conditions");
        }
    }

    public static void filterDigitalProductByPlatformAndFormat(Object[] vectorDigitalProduct, String Platform, String Format) {
        boolean found = false;
        for (Object dp : vectorDigitalProduct) {
            DigitalProduct d = (DigitalProduct) dp;
            if (d.getPlatform().equalsIgnoreCase(Platform) && d.getFileFormat().equalsIgnoreCase(Format)) {
                System.out.println(d);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No DigitalProduct match the conditions");
        }
    }

    public static void filterDigitalProductByNameAndSize(Object[] vectorDigitalProduct, String Name, double minSize) {
        boolean found = false;
        for (Object dp : vectorDigitalProduct) {
            DigitalProduct d = (DigitalProduct) dp;
            if (d.getName().equalsIgnoreCase(Name) && d.getFileSize() > minSize) {
                System.out.println(d);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No DigitalProduct match the conditions");
        }
    }



//        System.out.println("\nPhysical Product: Material and Color ");
//        System.out.print("Material: ");
//        String material = scanner.next();
//        System.out.print("Color: ");
//        String color = scanner.next();
//        filterPhysicalByMaterialAndColor(vectorPhysicalProduct,material,color);
//
//
//        System.out.println("\nPhysical Product: Name and Warranty ");
//        System.out.print("Name: ");
//        String name = scanner.next();
//        System.out.print("Warranty: ");
//        int warranty = scanner.nextInt();
//        filterPhysicalByNameAndWarranty(vectorPhysicalProduct,name,warranty);
//
//
//
//        System.out.println("\nDigital Product: Platform and Format ");
//        System.out.print("Platform (Windows/Android/iOS/Web): ");
//        String Platform = scanner.next();
//        System.out.print("Format(EXE/APK/ZIP/IPA/MP3/MP4): ");
//        String Format = scanner.next();
//        filterDigitalProductByPlatformAndFormat(vectorDigitalProduct,Platform,Format);
//
//        System.out.println("\nDigital Product: Name and Size ");
//        System.out.print("Name: ");
//        String Name = scanner.next();
//        System.out.print("Minimum Size (mb): ");
//        double Size = scanner.nextDouble();
//        filterDigitalProductByNameAndSize(vectorDigitalProduct,Name,Size);




}