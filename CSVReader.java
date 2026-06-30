import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {

    public static void main(String[] args) {

        String csvFile = "D:\\students.csv";
        String line;
        String csvSplitBy = ",";

        int jumlahBaris = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {

            while ((line = br.readLine()) != null) {

                String[] student = line.split(csvSplitBy);

                System.out.println(
                        "NIM : " + student[0] +
                        " | Nama : " + student[1] +
                        " | Prodi : " + student[2]);

                jumlahBaris++;
            }

            System.out.println("\nJumlah data = " + jumlahBaris + " baris");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}