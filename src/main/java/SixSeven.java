import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JWindow;

public class SixSeven {
	
	public SixSeven() {
		JWindow window = new JWindow();
		
		ImageIcon gif = new ImageIcon(Main.class.getResource("/sixseven.gif"));
		JLabel label = new JLabel(gif);
		
		window.add(label);
		window.pack();
		
		window.setAlwaysOnTop(true);
		window.setBackground(new Color(0, 0, 0, 0));
		
		Random r = new Random();
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		int x = r.nextInt(-screenSize.width, screenSize.width);
		int y = r.nextInt(-screenSize.height, screenSize.height);
		
		window.setLocation(x, y);
		window.setVisible(true);
		
		ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
		scheduler.schedule(() -> {
			window.dispose();
		}, 5, TimeUnit.SECONDS);
	}

}
