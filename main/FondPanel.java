import java.awt.*;
import javax.swing.*;

public class FondPanel extends JPanel {
    private Image image;

    public FondPanel(String cheminImage) {
        this.image = new ImageIcon(cheminImage).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
    }
}
