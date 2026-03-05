//olabiyi odoulami

import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

public class TestConvert {

    @Test
    void testLineCount() throws IOException {
        Convert.convertFile("triplog.gpx");

        File actFile = new File("triplog.csv");
        Scanner sc = new Scanner(actFile);

        // skip header
        sc.nextLine();

        int count = 0;
        while (sc.hasNextLine()) {
            sc.nextLine();
            count++;
        }

        assertEquals(790, count);
        sc.close();
    }

    @Test
    void testFirstValue() throws IOException {
        Convert.convertFile("triplog.gpx");

        Scanner sc = new Scanner(new File("triplog.csv"));
        sc.nextLine();                 // header
        String line = sc.nextLine();   // first data line

        assertEquals("0,35.211037,-97.438866", line);
        sc.close();
    }

    @Test
    void testLastValue() throws IOException {
        Convert.convertFile("triplog.gpx");

        Scanner sc = new Scanner(new File("triplog.csv"));
        sc.nextLine(); // header

        String line = "";
        for (int i = 0; i < 790; i++) {   // 790 data lines
            line = sc.nextLine();
        }

        assertEquals("3940,35.260788,-97.47337", line);
        sc.close();
    }

    @Test
    void testRandomValues() throws IOException {
        Convert.convertFile("triplog.gpx");

        Scanner sc = new Scanner(new File("triplog.csv"));
        sc.nextLine(); // header

        String line1 = "";
        String line2 = "";
        String line3 = "";

        for (int idx = 0; idx < 790; idx++) {
            String line = sc.nextLine();

            if (idx == 99)  line1 = line;  // time 495
            if (idx == 199) line2 = line;  // time 995
            if (idx == 299) line3 = line;  // time 1495
        }

        assertEquals("495,35.10553,-106.68067", line1);
        assertEquals("995,35.17436,-113.7846", line2);
        assertEquals("1495,36.230103,-116.7672", line3);

        sc.close();
    }
}