package com.plurasight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Receipt {
    private final Order order;

    Receipt(Order order){
        this.order = order;
    }


    public void saveReceipt(){
        // Use the same timestamp for the file name and the date printed on the receipt.
        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        // The assignment requires receipt files to use the yyyyMMdd-HHmmss.txt format.
        DateTimeFormatter receiptFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy 'at' h:mm:ss a");

        String receiptFileName = "src/main/resources/receipts/"+localDateTime.format(formatter) + ".txt";

        String receipt = "══════════ HABIBI DELI ══════════\n" +
                "          ORDER RECEIPT\n" +
                "\n" +
                localDateTime.format(receiptFormatter) + "\n" +
                "\n" +
                order.buildOrderDetails() +
                "─────────────────────────────────\n" +
                "Total        $" + order.orderTotalPrice().setScale(2) + "\n" +
                "Thank you for ordering from Habibi Deli!";


        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(receiptFileName));
            bufferedWriter.write(receipt);
            bufferedWriter.close();
        }catch (Exception receiptSaveException){
            System.out.println("Could not save your receipt." + receiptSaveException);
        }
    }
}
