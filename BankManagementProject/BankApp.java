import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class BankApp {
    static ArrayList<Account> list = new ArrayList<>();
    static Account user = null;
    static JFrame f = new JFrame("Bank App");
    static Color navy = new Color(0, 31, 63); // ভরাট গাঢ় নীল

    public static void main(String[] args) {
        f.setSize(400, 500);
        f.setDefaultCloseOperation(3);
        f.setLocationRelativeTo(null);
        menu();
    }
     // ১. মেইন মেনু
    static void menu() {
        f.getContentPane().removeAll();
        f.setLayout(new FlowLayout(1, 10, 20));
        f.getContentPane().setBackground(Color.WHITE);

        f.add(new JLabel("--- DIGITAL BANKING SYSTEM ---"));

        btn("Create Account").addActionListener(e -> reg());
        btn("Login").addActionListener(e -> log());
        btn("Exit").addActionListener(e -> System.exit(0)); // এক্সিট বাটন

        f.revalidate(); f.repaint(); f.setVisible(true);
    }
// ২. অ্যাকাউন্ট খোলা
    static void reg() {
        JTextField n = new JTextField(), i = new JTextField(), p = new JTextField(), d = new JTextField();
        Object[] in = {"Name:", n, "Acc No:", i, "PIN:", p, "Deposit:", d};
        if (JOptionPane.showConfirmDialog(null, in, "Register", 2) == 0) {
            list.add(new Account(i.getText(), p.getText(), n.getText(), Double.parseDouble(d.getText())));
            JOptionPane.showMessageDialog(null, "Success!");
        }
    }

    // ৩. লগইন
    static void log() {
        String id = JOptionPane.showInputDialog("Acc No:"), pin = JOptionPane.showInputDialog("PIN:");
        for (Account a : list) if (a.getAccountNumber().equals(id) && a.getPin().equals(pin)) {
            user = a; dash(); return;
        }
        JOptionPane.showMessageDialog(null, "Failed!");
    }

    // ৪. ড্যাশবোর্ড
    static void dash() {
        f.getContentPane().removeAll();
        f.setLayout(new FlowLayout(1, 10, 20)); 
        JLabel title = new JLabel("Dashboard Screen");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        f.add(title);

        String[] ops = {"Balance", "Deposit", "Withdraw", "Logout"};
        for (String s : ops) btn(s).addActionListener(e -> work(s));
        
        f.revalidate(); 
        f.repaint();
    }

    // ৫. সব কাজ (উইথড্র, ডিপোজিট, ব্যালেন্স)
    static void work(String op) {
        if (op.equals("Logout")) { user = null; menu(); return; }
        if (op.equals("Balance")) JOptionPane.showMessageDialog(null, "Current: $" + user.getBalance());
        else {
            String v = JOptionPane.showInputDialog("Amount:");
            if (v != null) {
                double amt = Double.parseDouble(v);
                if (op.equals("Deposit")) user.setBalance(user.getBalance() + amt);
                else if (amt <= user.getBalance()) user.setBalance(user.getBalance() - amt);
                else { JOptionPane.showMessageDialog(null, "Low Balance!"); return; }
                JOptionPane.showMessageDialog(null, "Success! New Balance: $" + user.getBalance());
            }
        }
    }

    // সহজ বাটন মেথড (গাঢ় নীল বক্স, সাদা লেখা)
    static JButton btn(String t) {
        JButton b = new JButton(t);
        b.setPreferredSize(new Dimension(280, 45));
        b.setBackground(navy); b.setForeground(Color.WHITE);
        b.setOpaque(true); b.setBorderPainted(false); b.setFocusPainted(false);
        f.add(b);
        return b;
    }
}
