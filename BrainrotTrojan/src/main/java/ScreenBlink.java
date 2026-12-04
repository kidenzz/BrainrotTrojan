import java.awt.Color;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JWindow;

public class ScreenBlink {
	
	public ScreenBlink() throws Exception {
		Robot robot = new Robot();
		
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		
		Rectangle rect = new Rectangle(screenSize);
		BufferedImage img = robot.createScreenCapture(rect);
		
		for (int x = 0; x < img.getWidth(); x++) {
			for (int y = 0; y < img.getHeight(); y++) {
				int rgba = img.getRGB(x, y);
				
				Color color = new Color(rgba, true);
				Color inverted = new Color(255 - color.getRed(), 255 - color.getGreen(), 255 - color.getBlue());
				
				img.setRGB(x, y, inverted.getRGB());
			}
			
		}
		JWindow window = new JWindow();
		window.setAlwaysOnTop(true);
		
		JLabel label = new JLabel(new ImageIcon(img));
		
		window.add(label);
		window.pack();
		window.setLocation(0, 0);
		window.setVisible(true);
		
		Random r = new Random();
		ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
		scheduler.schedule(() -> { window.dispose(); }, r.nextInt(10, 100), TimeUnit.MILLISECONDS);
	}

}
