package pdc;
import javax.swing.*;import javax.swing.table.*;import java.awt.*;import java.util.*;import java.util.List;import java.nio.file.*;
public class App extends JFrame {JTextArea input=new JTextArea("https://example.com\nhttp://192.0.2.1/verify-login",6,50);DefaultTableModel model=new DefaultTableModel(new String[]{"URL","Score","Result"},0);JLabel status=new JLabel("Ready");JButton run=ne