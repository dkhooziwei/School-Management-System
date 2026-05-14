/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package asystem;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author USER
 */
public class Dashboard {
    private JTextField tfStudentID, tfName, tfEmail, tfPhoneNumber, tfAddress;

    public void StudentDetails(String studentId) {
        try (BufferedReader br = new BufferedReader(new FileReader("studentdetails.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("::");
                if (data.length == 5 && data[0].equals(studentId)) {
                    tfStudentID.setText(data[0]);
                    tfName.setText(data[1]);
                    tfEmail.setText(data[2]);
                    tfPhoneNumber.setText(data[3]);
                    tfAddress.setText(data[4]);
                    break;
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error Reading Student File");
}
}
}
