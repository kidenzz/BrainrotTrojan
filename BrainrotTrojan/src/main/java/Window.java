import java.awt.Dimension;
import java.awt.Image;
import java.awt.Point;
import java.awt.Toolkit;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.Timer;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.Resource;
import io.github.classgraph.ScanResult;

@SuppressWarnings("serial")
public class Window extends JFrame {
	
	private int velX;
	private int velY;
	
	public Window() {
		Random r = new Random();
		
		setResizable(false);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setSize(400, 400);
		
		System.out.println(Main.class.getResource("/67.png"));
		ImageIcon icon = new ImageIcon(Main.class.getResource("/67.png"));
		setIconImage(icon.getImage());
		
		try (ScanResult scan = new ClassGraph().acceptPaths("brainrots").scan()) {
			List<Resource> images = scan.getAllResources();
			
			Resource res = images.get(r.nextInt(images.size()));
			ImageIcon img = new ImageIcon(Main.class.getResource("/" + res.getPath())); // random image
			Image scaled = img.getImage().getScaledInstance(getWidth(), getHeight(), Image.SCALE_SMOOTH);
			
			JLabel label = new JLabel(new ImageIcon(scaled));
			
			Dimension s = Toolkit.getDefaultToolkit().getScreenSize();
			int x = Math.max(1, s.width - img.getIconWidth());
			int y = Math.max(1, s.height - img.getIconHeight());
			
			setLocationRelativeTo(null);
			setLocation(r.nextInt(x), r.nextInt(y));
			add(label);
			
			setVisible(true);
			
			velX = r.nextInt(3, 10);
			velY = r.nextInt(3, 10);
			
			Timer dvdTimer = new Timer(10, i -> {
				Point p = getLocation();
				
				int posX = p.x + velX;
				int posY = p.y + velY;
				
				if (posX <= 0 || posX + getWidth() >= s.width) {
					velX *= -1;
				}
				
				if (posY <= 0 || posY + getHeight() >= s.height) {
					velY *= -1;
				}
				
				setLocation(posX, posY);
			});
			
			if (r.nextInt(2) == 0) {
				dvdTimer.start();
			}
			
			ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
			scheduler.schedule(() -> {
				dispose();
			}, 30, TimeUnit.SECONDS);
		}
	}

}
