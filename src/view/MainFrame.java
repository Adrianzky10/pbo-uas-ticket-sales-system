package view;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {

    private JMenuBar menuBar;

    private JMenu fileMenu;
    private JMenu masterMenu;
    private JMenu transactionMenu;
    private JMenu aboutMenu;

    private JMenuItem logoutMenuItem;
    private JMenuItem ticketMenuItem;
    private JMenuItem transactionMenuItem;
    private JMenuItem aboutMenuItem;

    private JPanel contentPanel;

    public MainFrame() {

        initializeComponents();

        initializeFrame();

    }

    private void initializeComponents() {

        menuBar = new JMenuBar();

        fileMenu = new JMenu("File");
        masterMenu = new JMenu("Master");
        transactionMenu = new JMenu("Transaksi");
        aboutMenu = new JMenu("About");

        logoutMenuItem = new JMenuItem("Logout");
        ticketMenuItem = new JMenuItem("Master Tiket");
        transactionMenuItem = new JMenuItem("Transaksi");
        aboutMenuItem = new JMenuItem("About Us");

        contentPanel = new JPanel();

        ticketMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showTicketPanel();
            }
        });

        transactionMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showTransactionPanel();
            }
        });

        aboutMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAboutPanel();
            }
        });

        logoutMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logout();
            }
        });

    }

    private void initializeFrame() {

        setTitle("Sistem Informasi Penjualan Tiket");

        setSize(900, 600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        createMenu();

        add(contentPanel, BorderLayout.CENTER);

    }

    private void createMenu() {

        fileMenu.add(logoutMenuItem);

        masterMenu.add(ticketMenuItem);

        transactionMenu.add(transactionMenuItem);

        aboutMenu.add(aboutMenuItem);

        menuBar.add(fileMenu);
        menuBar.add(masterMenu);
        menuBar.add(transactionMenu);
        menuBar.add(aboutMenu);

        setJMenuBar(menuBar);

    }

    private void showTicketPanel() {

        contentPanel.removeAll();

        contentPanel.add(new TicketPanel());

        contentPanel.revalidate();

        contentPanel.repaint();

    }

    private void showTransactionPanel() {

        contentPanel.removeAll();

        contentPanel.add(new TransactionPanel());

        contentPanel.revalidate();

        contentPanel.repaint();

    }

    private void showAboutPanel() {

        contentPanel.removeAll();

        contentPanel.add(new AboutPanel());

        contentPanel.revalidate();

        contentPanel.repaint();

    }

    private void logout() {

        dispose();

        new LoginFrame().setVisible(true);

    }

}