package org.example;

import javax.swing.*;
import java.awt.*;
import javax.swing.event.*;
import java.util.Arrays;


public class JFontChooser extends JDialog {
    public static final int OK_OPTION = 0;
    public static final int CANCEL_OPTION = 1;
    private Font selectedFont;
    private int result;

    private JList<String> fontList;
    private JList<String> styleList;
    private JList<String> sizeList;
    private JLabel previewLabel;

    public JFontChooser() {
        this(new Font("Dialog", Font.PLAIN, 12));
    }

    public JFontChooser(Font initialFont) {
        setTitle("Font Chooser");
        setModal(true);
        selectedFont = initialFont;

        //  Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Font Names
        String[] fontNames = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
        fontList = new JList<>(fontNames);
        fontList.setSelectedValue(initialFont.getFamily(), true);
        JScrollPane fontScroll = new JScrollPane(fontList);
        JPanel fontPanel = new JPanel(new BorderLayout());
        fontPanel.add(new JLabel("Font:"), BorderLayout.NORTH);
        fontPanel.add(fontScroll, BorderLayout.CENTER);

        //  Styles
        String[] styles = {"Plain", "Bold", "Italic", "Bold Italic"};
        styleList = new JList<>(styles);
        styleList.setSelectedIndex(initialFont.getStyle());
        JScrollPane styleScroll = new JScrollPane(styleList);
        JPanel stylePanel = new JPanel(new BorderLayout());
        stylePanel.add(new JLabel("Style:"), BorderLayout.NORTH);
        stylePanel.add(styleScroll, BorderLayout.CENTER);

        // Sizes
        Integer[] sizes = {8, 9, 10, 11, 12, 14, 16, 18, 20, 22, 24, 26, 28, 36, 48, 72};
        sizeList = new JList<>(Arrays.stream(sizes).map(String::valueOf).toArray(String[]::new));
        sizeList.setSelectedValue(String.valueOf(initialFont.getSize()), true);
        JScrollPane sizeScroll = new JScrollPane(sizeList);
        JPanel sizePanel = new JPanel(new BorderLayout());
        sizePanel.add(new JLabel("Size:"), BorderLayout.NORTH);
        sizePanel.add(sizeScroll, BorderLayout.CENTER);

        //  Combine lists
        JPanel listsPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        listsPanel.add(fontPanel);
        listsPanel.add(stylePanel);
        listsPanel.add(sizePanel);

        //  Preview
        previewLabel = new JLabel("AaBbYyZz");
        previewLabel.setHorizontalAlignment(JLabel.CENTER);
        previewLabel.setFont(selectedFont);
        previewLabel.setBorder(BorderFactory.createEtchedBorder());
        previewLabel.setPreferredSize(new Dimension(300, 100));

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton okButton = new JButton("OK");
        JButton cancelButton = new JButton("Cancel");

        okButton.addActionListener(e -> {
            result = OK_OPTION;
            dispose();
        });

        cancelButton.addActionListener(e -> {
            result = CANCEL_OPTION;
            dispose();
        });

        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        //  Font update listener
        ListSelectionListener updateListener = e -> updateFont();
        fontList.addListSelectionListener(updateListener);
        styleList.addListSelectionListener(updateListener);
        sizeList.addListSelectionListener(updateListener);

        // Layout
        mainPanel.add(listsPanel, BorderLayout.CENTER);
        mainPanel.add(previewLabel, BorderLayout.SOUTH);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(mainPanel, BorderLayout.CENTER);
        getContentPane().add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    private void updateFont() {
        try {
            String fontName = fontList.getSelectedValue();
            int style = styleList.getSelectedIndex();
            int size = Integer.parseInt(sizeList.getSelectedValue());
            selectedFont = new Font(fontName, style, size);
            previewLabel.setFont(selectedFont);
        } catch (Exception ignored) { }
    }

    public int showDialog(Component parent) {
        setLocationRelativeTo(parent);
        setVisible(true);
        return result;
    }

    public Font getSelectedFont() {
        return selectedFont;
    }
}
