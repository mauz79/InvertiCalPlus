package main;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.*;
import java.util.Properties;
import dao.FcmDao;

public class MainGUI extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTextField txtFileLega, txtOutput, txtCustomCss;
    private JComboBox<String> comboComp, comboGirone, comboStile;
    private JButton btnCustomCss;
    private DefaultListModel<String> listModelCoda;
    private JList<String> listCoda;
    private JTextArea logArea;
    private static final String CONFIG_FILE = "invertical.properties";
    private static final String QUEUE_SEPARATOR = "###"; 

    public MainGUI() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        setTitle("InvertiCal Reborn 11.0 - Final Edition");
        setSize(950, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel pnlConfig = new JPanel(new GridLayout(5, 3, 10, 10));
        pnlConfig.setBorder(BorderFactory.createTitledBorder(" Configurazione "));
        pnlConfig.setBackground(new Color(245, 245, 245));
        
        txtFileLega = new JTextField(); 
        JButton btnFCM = new JButton("Sfoglia FCM");
        JButton btnLoad = new JButton("CARICA DATI");
        btnLoad.setBackground(new Color(220, 230, 255));
        
        txtOutput = new JTextField("C:\\InvertiCalOutput");
        JButton btnOut = new JButton("Sfoglia Output");
        
        // --- NUOVI NOMI SKIN RICHIESTI ---
        String[] stili = {
            "Maelstrom", 
            "alterRevo", 
            "Revo2.13 AlterSkin", 
            "Modern", 
            "raw", 
            "Personalizzato (importa CSS)"
        };
        comboStile = new JComboBox<>(stili);
        
        txtCustomCss = new JTextField(); txtCustomCss.setEnabled(false);
        btnCustomCss = new JButton("Sfoglia CSS"); btnCustomCss.setEnabled(false);
        
        pnlConfig.add(new JLabel(" File Lega (.fcm):", SwingConstants.RIGHT)); pnlConfig.add(txtFileLega); pnlConfig.add(btnFCM);
        pnlConfig.add(new JLabel(" Cartella Output:", SwingConstants.RIGHT)); pnlConfig.add(txtOutput); pnlConfig.add(btnOut);
        pnlConfig.add(new JLabel(" Stile Grafico:", SwingConstants.RIGHT)); pnlConfig.add(comboStile); pnlConfig.add(new JLabel("")); 
        pnlConfig.add(new JLabel(" CSS Custom:", SwingConstants.RIGHT)); pnlConfig.add(txtCustomCss); pnlConfig.add(btnCustomCss);
        pnlConfig.add(new JLabel("")); pnlConfig.add(new JLabel("")); pnlConfig.add(btnLoad);

        JPanel pnlSelect = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        pnlSelect.setBorder(BorderFactory.createTitledBorder(" Competizioni "));
        pnlSelect.setBackground(Color.WHITE);
        
        comboComp = new JComboBox<>(); comboComp.setPreferredSize(new Dimension(250, 25));
        comboGirone = new JComboBox<>(); comboGirone.setPreferredSize(new Dimension(250, 25));
        JButton btnAdd = new JButton("Aggiungi (+)");
        JButton btnRem = new JButton("Rimuovi (-)");
        
        pnlSelect.add(new JLabel("Comp:")); pnlSelect.add(comboComp);
        pnlSelect.add(new JLabel("Girone:")); pnlSelect.add(comboGirone);
        pnlSelect.add(btnAdd); pnlSelect.add(btnRem);

        listModelCoda = new DefaultListModel<>();
        listCoda = new JList<>(listModelCoda);
        logArea = new JTextArea(); logArea.setEditable(false);
        logArea.setBackground(new Color(30,30,30)); logArea.setForeground(Color.GREEN);
        
        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(listCoda), new JScrollPane(logArea));
        split.setDividerLocation(180);

        JButton btnRun = new JButton("ELABORA TUTTO");
        btnRun.setBackground(Color.WHITE);
        btnRun.setForeground(Color.BLACK);
        btnRun.setFont(new Font("Arial", Font.BOLD, 16));
        btnRun.setOpaque(true);
        btnRun.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        btnRun.setPreferredSize(new Dimension(100, 60));

        JLabel footer = new JLabel("InvertiCalPlus - mauz79 2026 | Based on InvertiCal by Arghami", SwingConstants.CENTER);
        footer.setBorder(BorderFactory.createEmptyBorder(5,0,5,0));

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(btnRun, BorderLayout.CENTER);
        bottomPanel.add(footer, BorderLayout.SOUTH);

        add(pnlConfig, BorderLayout.NORTH);
        JPanel center = new JPanel(new BorderLayout());
        center.add(pnlSelect, BorderLayout.NORTH);
        center.add(split, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        loadConfig();

        comboStile.addActionListener(e -> {
            boolean custom = "Personalizzato (importa CSS)".equals(comboStile.getSelectedItem());
            txtCustomCss.setEnabled(custom);
            btnCustomCss.setEnabled(custom);
        });

        btnCustomCss.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if(fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) txtCustomCss.setText(fc.getSelectedFile().getAbsolutePath());
        });

        btnFCM.addActionListener(e -> sfoglia(txtFileLega, false));
        btnOut.addActionListener(e -> sfoglia(txtOutput, true));

        btnLoad.addActionListener(e -> {
            try (FcmDao dao = new FcmDao(txtFileLega.getText())) {
                comboComp.removeAllItems();
                for(String s : dao.getListaCompetizioni()) comboComp.addItem(s);
                log("DB Caricato.");
                saveConfig(); 
            } catch (Exception ex) { log("Errore caricamento DB: " + ex.getMessage()); }
        });

        comboComp.addActionListener(e -> {
            if(comboComp.getSelectedItem() == null) return;
            String id = ((String)comboComp.getSelectedItem()).split(" - ")[0];
            try (FcmDao dao = new FcmDao(txtFileLega.getText())) {
                comboGirone.removeAllItems();
                for(String s : dao.getListaGironi(id)) comboGirone.addItem(s);
            } catch (Exception ex) {}
        });

        btnAdd.addActionListener(e -> {
            if(comboGirone.getSelectedItem() != null) {
                listModelCoda.addElement(comboComp.getSelectedItem() + " >>> " + comboGirone.getSelectedItem());
                saveConfig();
            }
        });
        
        btnRem.addActionListener(e -> {
            if(listCoda.getSelectedIndex() != -1) {
                listModelCoda.remove(listCoda.getSelectedIndex());
                saveConfig(); 
            }
        });

        btnRun.addActionListener(e -> {
            saveConfig(); 
            new Thread(this::process).start();
        });
    }

    private void loadConfig() {
        Properties prop = new Properties();
        try (InputStream input = new FileInputStream(CONFIG_FILE)) {
            prop.load(input);
            txtFileLega.setText(prop.getProperty("db", ""));
            txtOutput.setText(prop.getProperty("out", "C:\\InvertiCalOutput"));
            
            String skin = prop.getProperty("skin", "Maelstrom");
            comboStile.setSelectedItem(skin);
            
            String cssPath = prop.getProperty("custom_css", "");
            txtCustomCss.setText(cssPath);
            if(skin.equals("Personalizzato (importa CSS)")) {
                txtCustomCss.setEnabled(true);
                btnCustomCss.setEnabled(true);
            }

            String queue = prop.getProperty("queue", "");
            if(!queue.isEmpty()) {
                String[] items = queue.split(QUEUE_SEPARATOR);
                for(String item : items) {
                    if(!item.trim().isEmpty()) listModelCoda.addElement(item);
                }
            }
            
        } catch (IOException ex) {}
    }

    private void saveConfig() {
        Properties prop = new Properties();
        prop.setProperty("db", txtFileLega.getText());
        prop.setProperty("out", txtOutput.getText());
        
        if(comboStile.getSelectedItem() != null)
            prop.setProperty("skin", (String)comboStile.getSelectedItem());
        
        prop.setProperty("custom_css", txtCustomCss.getText());

        StringBuilder sb = new StringBuilder();
        for(int i=0; i<listModelCoda.size(); i++) {
            sb.append(listModelCoda.get(i)).append(QUEUE_SEPARATOR);
        }
        prop.setProperty("queue", sb.toString());

        try (OutputStream output = new FileOutputStream(CONFIG_FILE)) { 
            prop.store(output, null); 
        } catch (IOException io) {}
    }

    private void sfoglia(JTextField t, boolean dir) {
        JFileChooser fc = new JFileChooser();
        if(dir) fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        else fc.setFileFilter(new FileNameExtensionFilter("FCM", "fcm"));
        if(fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) t.setText(fc.getSelectedFile().getAbsolutePath());
    }

    private void log(String s) { logArea.append(s + "\n"); logArea.setCaretPosition(logArea.getDocument().getLength()); }

    private void process() {
        if(listModelCoda.isEmpty()) return;
        java.util.List<String> coda = new java.util.ArrayList<>();
        for(int i=0; i<listModelCoda.size(); i++) coda.add(listModelCoda.get(i));
        try {
            ProcessingEngine.esegui(txtFileLega.getText(), txtOutput.getText(), (String)comboStile.getSelectedItem(), txtCustomCss.getText(), coda, logArea);
            JOptionPane.showMessageDialog(this, "Sito generato con successo!");
        } catch (Exception e) {
            log("ERRORE: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true)); }
}