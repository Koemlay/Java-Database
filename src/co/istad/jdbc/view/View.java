package co.istad.jdbc.view;

import co.istad.jdbc.model.Items;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

public class View {
    public static void printAppMenu() {
        System.out.println("Welcome to JDBC System");
        System.out.println("--------------");
        System.out.println("""
                1. List Product
                2. Add Product
                3. Update Product
                4. Delete Product
                5. Exit
                """);
    }
    public static void table(Items products) {
        Table table = new Table(6, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        table.addCell("ID");
        table.addCell("CODE");
        table.addCell("NAME");
        table.addCell("PRICE");
        table.addCell("QTY");
        table.addCell("IS_DELETED");

        table.addCell(String.valueOf(products.getId()));
        table.addCell(products.getCode());
        table.addCell(products.getName());
        table.addCell(products.getPrice().toString());
        table.addCell(String.valueOf(products.getQuantity()));
        table.addCell(String.valueOf(products.getIsDeleted()));

        print(table.render(), true);
    }


    public static void table(List<Items> productsList) {
        Table table = new Table(6, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        table.addCell("ID");
        table.addCell("CODE");
        table.addCell("NAME");
        table.addCell("PRICE");
        table.addCell("QTY");
        table.addCell("IS_DELETED");


        for (Items products : productsList) {
            table.addCell(String.valueOf(products.getId()));
            table.addCell(products.getCode());
            table.addCell(products.getName());
            table.addCell(products.getPrice().toString());
            table.addCell(String.valueOf(products.getQuantity()));
            table.addCell(String.valueOf(products.getIsDeleted()));
        }

        print(table.render(), true);
    }

    public static void print(String text, boolean b){
        System.out.println(text);
    }
}