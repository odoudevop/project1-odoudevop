// Olabiyi Odoulami

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Convert {

    public static void convertFile(String filename) throws IOException {

        Scanner sc = new Scanner(new File(filename));
        FileWriter writer = new FileWriter("triplog.csv");

        // Write header
        writer.write("Time,Latitude,Longitude\n");

        int time = 0;

        while (sc.hasNextLine()) {

            String line = sc.nextLine().trim();

            // Remove 
            line = line.replace("?", "");

            if (line.contains("<trkpt")) {

                // Extract latitude
                int latStart = line.indexOf("lat=\"") + 5;
                int latEnd = line.indexOf("\"", latStart);
                String latitude = line.substring(latStart, latEnd).replaceAll("\\s+", "");

                // Extract longitude
                int lonStart = line.indexOf("lon=\"") + 5;
                int lonEnd = line.indexOf("\"", lonStart);
                String longitude = line.substring(lonStart, lonEnd).replaceAll("\\s+", "");

                writer.write(time + "," + latitude + "," + longitude + "\n");

                time += 5;
            }
        }

        sc.close();
        writer.close();
    }
}