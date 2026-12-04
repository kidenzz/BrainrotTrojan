import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.io.File;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import com.sun.jna.Native;
import com.sun.jna.win32.StdCallLibrary;

public class Main {
	
	public interface User32 extends StdCallLibrary {
        User32 INSTANCE = (User32) Native.load("user32", User32.class);
        boolean SystemParametersInfoA(int uiAction, int uiParam, String pvParam, int fWinIni);
    }
	
	public static void main(String[] args) {
		JFrame frame = new JFrame();
		
		frame.setTitle("Pedido de desculpas :(");
		frame.setSize(500, 500);
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		
		ImageIcon icon = new ImageIcon(Main.class.getResource("/67.png"));
		frame.setIconImage(icon.getImage());
		
		BorderLayout layout = new BorderLayout();
		frame.setLayout(layout);
		
		JLabel label = new JLabel("<html><div style='text-align: center; font-size:11px'>"
				+ "Estou aqui para dar meus sinceros pedidos de desculpas!<br>"
				+ "<br>Por favor, não me processe, foi tudo apenas uma brincadeira.<br>"
			    + "Nenhum dano à máquina foi causado, e todo o estrago na área de trabalho pode ser revertido com apenas 1 botão. <br>"
			    + "Foi tudo num intuito de gerar humor e entretenimento, e você não foi realmente prejudicado.<br>"
			    + "<br>Visite meu canal do youtube, pois isso foi gravado e será postado lá KKKKKK <br>"
			    + "<br><span style='font-size:16px;'>youtube.com/@kidenzz</span><br>"
			    + "<br>Novamente, e concluindo, espero que você possa me perdoar pelo ocorrido, e todo o código do trojan está no meu github, caso queira verificar exatamente o que ele faz.<br>"
			    + "<span style='font-size:14px;'>https://github.com/kidenzz<br>"
				+ "</div></html>");
		label.setHorizontalAlignment(SwingConstants.CENTER);
		frame.add(label, BorderLayout.NORTH);
		
		JButton revertButton = new JButton("Reverter tudo");
		JPanel painelSul = new JPanel(new FlowLayout(FlowLayout.CENTER));
		revertButton.setPreferredSize(new Dimension(200, 60));
		revertButton.addActionListener(e->{ RevertEverything(); });
		painelSul.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0)); // margem inferior
		painelSul.add(revertButton);

		frame.add(painelSul, BorderLayout.SOUTH);
		frame.setVisible(true);
	}
	
	public static void RevertEverything() {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		boolean wallpaperFound = false;
		boolean deletedEverything = false;
		Path logpath = Path.of(System.getenv("APPDATA"), "BrainrotTrojan/log.txt");
		
		if (new File(logpath.toString()).exists()) {
			try {
				List<String> lines = Files.readAllLines(logpath);
				
				for (String line : lines) {
					Files.deleteIfExists(Path.of(line));
					System.out.println("Deleted: " + (Path.of(line).toString()));
					deletedEverything = true;
				}
			} catch (Exception e) {
				e.printStackTrace();
				
				JOptionPane.showMessageDialog(null, "Não foi possível deletar os arquivos na área de trabalho :(", "Revertedor do caos", JOptionPane.ERROR_MESSAGE);
			}
		}
		else {
			JOptionPane.showMessageDialog(null, "Não há nenhum item na área de trabalho para ser deletado.", "Revertedor do caos", JOptionPane.ERROR_MESSAGE);
		}
		
		// FIND WALLPAPER WITH CORRECT EXTENSIOn
		Path path = Path.of(System.getenv("APPDATA"), "BrainrotTrojan");
		try (DirectoryStream<Path> stream = Files.newDirectoryStream(path, "wallpaper.*")){
			for (Path filepath : stream) {
				User32.INSTANCE.SystemParametersInfoA(0x0014, 0, filepath.toString(), 0x01 | 0x02);
				System.out.println(filepath.toString());
				wallpaperFound = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
			
			JOptionPane.showMessageDialog(null, "Não foi possivel reverter seu wallpaper, sinto muito :(", "Revertedor do caos", JOptionPane.ERROR_MESSAGE);
		}
		
		if (deletedEverything) {
			JOptionPane.showMessageDialog(null, "Todos os itens da área de trabalho foram deletados com sucesso.", "Revertedor do caos", JOptionPane.INFORMATION_MESSAGE);
		}
		if (!wallpaperFound) {
			JOptionPane.showMessageDialog(null, "Não foi possivel reverter seu wallpaper, sinto muito :(", "Revertedor do caos", JOptionPane.ERROR_MESSAGE);
		}
		else {
			JOptionPane.showMessageDialog(null, "Wallpaper revertido com sucesso.", "Revertedor do caos", JOptionPane.INFORMATION_MESSAGE);
		}
		
		System.exit(0);
	}

}
