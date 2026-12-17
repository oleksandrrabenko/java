package sr2;
import javax.swing.*;
import java.awt.*;

public class App extends JFrame {
  private final JPanel mainContentPanel;
  private final CardLayout cardLayout;

  public App() {
    setTitle("Лабораторні роботи (ЛР 8–11)");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(980, 650);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());

    JPanel navPanel = new JPanel(new GridLayout(6, 1, 5, 5));
    navPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    navPanel.setBackground(new Color(245, 245, 245));

    cardLayout = new CardLayout();
    mainContentPanel = new JPanel(cardLayout);

    mainContentPanel.add(new Lab8Panel(), "Lab8");
    mainContentPanel.add(new Lab9Panel(), "Lab9");
    mainContentPanel.add(new Lab10Panel(), "Lab10");
    mainContentPanel.add(new Lab11Panel(), "Lab11");

    addNavButton(navPanel, "Лабораторна 8", "Lab8");
    addNavButton(navPanel, "Лабораторна 9", "Lab9");
    addNavButton(navPanel, "Лабораторна 10", "Lab10");
    addNavButton(navPanel, "Лабораторна 11", "Lab11");

    add(navPanel, BorderLayout.WEST);
    add(mainContentPanel, BorderLayout.CENTER);
  }

  private void addNavButton(JPanel navPanel, String title, String cardName) {
    JButton btn = new JButton(title);
    btn.addActionListener(e -> cardLayout.show(mainContentPanel, cardName));
    navPanel.add(btn);
  }
}