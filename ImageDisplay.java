package historyFinal;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class ImageDisplay {

    public static void showImageAndText(String filename, String title, String paragraph) {

        SwingUtilities.invokeLater(() -> {
        	
            JFrame frame = new JFrame(title);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
            frame.setLayout(new BorderLayout());

            File file = new File(filename);

            if (!file.exists()) {
                JLabel error = new JLabel(
                        "<html><h2>Image Not Found</h2><p>" + filename + "</p></html>",
                        SwingConstants.CENTER
                );
                frame.add(error, BorderLayout.CENTER);
                frame.setSize(400, 200);
                frame.setVisible(true);
                return;
            }

            ImageIcon imageIcon = new ImageIcon(filename);
            JLabel imageLabel = new JLabel(imageIcon);
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

            JLabel textLabel = new JLabel(
                    "<html><p style='width:350px;'>" + paragraph + "</p></html>",
                    SwingConstants.CENTER
            );

            frame.add(imageLabel, BorderLayout.CENTER);
            frame.add(textLabel, BorderLayout.SOUTH);

            frame.pack();
            frame.setVisible(true);
        });
    }
}