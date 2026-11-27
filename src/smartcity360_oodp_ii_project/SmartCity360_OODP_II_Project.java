
package smartcity360_oodp_ii_project;

import java.awt.Desktop;
import java.net.URI;

public class SmartCity360_OODP_II_Project {

    public static void main(String[] args) {

        try {
            String applicationUrl =
                    "http://localhost:8080/SmartCity360/";

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(
                        new URI(applicationUrl)
                );
            } else {
                System.out.println(
                        "Open this URL in your browser: "
                        + applicationUrl
                );
            }

        } catch (Exception e) {
            System.out.println(
                    "Unable to open SmartCity360 Web Application."
            );
            e.printStackTrace();
        }
    }
}
