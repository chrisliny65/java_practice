import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TheaterGUI extends JFrame implements ActionListener, ItemListener {

    JTextField txtName, txtTickets;
    JComboBox<String> cmbCategory, cmbShow;
    JTextArea area;
    JButton btnBook;

    ShowTime[] actionShows = new ShowTime[4];
    ShowTime[] scifiShows  = new ShowTime[4];
    ShowTime[] dramaShows  = new ShowTime[4];

    ShowTime[] currentShows;

    public TheaterGUI() {

        // Movies
        Movie fastx   = new Movie("Fast X", 9000);
        Movie mission = new Movie("Mission Impossible", 11000);

        Movie avatar  = new Movie("Avatar 2", 10000);
        Movie dune    = new Movie("Dune", 12000);

        Movie titanic = new Movie("Titanic", 8000);
        Movie notebook= new Movie("The Notebook", 7000);

        // Action
        actionShows[0] = new ShowTime(fastx,"10:00 AM",50);
        actionShows[1] = new ShowTime(fastx,"6:00 PM",50);
        actionShows[2] = new ShowTime(mission,"1:00 PM",50);
        actionShows[3] = new ShowTime(mission,"9:00 PM",50);

        // Sci-Fi
        scifiShows[0] = new ShowTime(avatar,"11:00 AM",50);
        scifiShows[1] = new ShowTime(avatar,"7:00 PM",50);
        scifiShows[2] = new ShowTime(dune,"2:00 PM",50);
        scifiShows[3] = new ShowTime(dune,"10:00 PM",50);

        // Drama
        dramaShows[0] = new ShowTime(titanic,"9:00 AM",50);
        dramaShows[1] = new ShowTime(titanic,"5:00 PM",50);
        dramaShows[2] = new ShowTime(notebook,"12:00 PM",50);
        dramaShows[3] = new ShowTime(notebook,"8:00 PM",50);

        currentShows = actionShows;

        setTitle("🎬 Smart Movie Theater Booking System");
        setSize(950,520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------- HEADER ----------
        JLabel title = new JLabel("SMART MOVIE THEATER BOOKING SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JPanel header = new JPanel();
        header.setBackground(new Color(20,40,120));
        header.add(title);

        // ---------- FORM ----------
        JPanel form = new JPanel(new GridLayout(10,1,10,10));
        form.setBorder(BorderFactory.createTitledBorder("Ticket Booking"));
        form.setBackground(Color.WHITE);

        txtName = new JTextField();
        txtTickets = new JTextField();

        cmbCategory = new JComboBox<>(new String[]{
            "Action", "Sci-Fi", "Drama"
        });

        cmbShow = new JComboBox<>();
        loadShows(actionShows);

        btnBook = new JButton("Confirm Booking");
        btnBook.setBackground(new Color(0,120,200));
        btnBook.setForeground(Color.WHITE);

        form.add(new JLabel("Customer Name:"));
        form.add(txtName);
        form.add(new JLabel("Select Category:"));
        form.add(cmbCategory);
        form.add(new JLabel("Select Movie & Time:"));
        form.add(cmbShow);
        form.add(new JLabel("Number of Tickets:"));
        form.add(txtTickets);
        form.add(new JLabel(""));
        form.add(btnBook);

        // ---------- TEAM PANEL ----------
        JTextArea team = new JTextArea();
        team.setEditable(false);
        team.setFont(new Font("Arial",Font.PLAIN,12));
        team.setText(
            "SYSTEM TEAM\n\n"+
            "1. LAURENT MADUMA | BIT/D/2024/0028\n   CEO & System Architect\n\n"+
            "2. LILIAN CHRISTIAN | BIT/D/2024/0007\n   Lead Programmer & UI Designer\n\n"+
            "3. FAUSTINE MAGINGA |BIT/D/2024/0022 \n   Backend Developer\n\n"+
            "4. PERPETUA ALBERTO| BIT/D/2024/0010\n   Logic Engineer\n\n"+
            "5. MOGA AMMA | EIM/D/2023/0001\n   System Tester\n\n"+
            "6. FADHILI PAULO | EIM/D/2024/0012\n   Documentation"
        );

        JScrollPane teamPane = new JScrollPane(team);
        teamPane.setBorder(BorderFactory.createTitledBorder("Development Team"));

        // ---------- OUTPUT ----------
        area = new JTextArea();
        area.setEditable(false);
        area.setBackground(new Color(255,255,210));
        JScrollPane output = new JScrollPane(area);
        output.setBorder(BorderFactory.createTitledBorder("Booking Receipts"));

        JLabel footer = new JLabel("© 2026 Smart Cinema System | INF 202 Project", JLabel.CENTER);

        add(header, BorderLayout.NORTH);
        add(form, BorderLayout.WEST);
        add(output, BorderLayout.CENTER);
        add(teamPane, BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);

        cmbCategory.addItemListener(this);
        btnBook.addActionListener(this);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void loadShows(ShowTime[] shows) {
        cmbShow.removeAllItems();
        for(ShowTime s : shows) {
            cmbShow.addItem(
                s.getMovie().getTitle()+" - "+s.getTime()+" (Seats: "+s.getAvailableSeats()+")"
            );
        }
        currentShows = shows;
    }

    public void itemStateChanged(ItemEvent e) {

        if(e.getSource() == cmbCategory && e.getStateChange() == ItemEvent.SELECTED) {

            String cat = cmbCategory.getSelectedItem().toString();

            if(cat.equals("Action"))   loadShows(actionShows);
            if(cat.equals("Sci-Fi"))   loadShows(scifiShows);
            if(cat.equals("Drama"))    loadShows(dramaShows);
        }
    }

    public void actionPerformed(ActionEvent e) {

        try {
            String name = txtName.getText();
            int tickets = Integer.parseInt(txtTickets.getText());

            if(name.isEmpty() || tickets <= 0) {
                JOptionPane.showMessageDialog(this,"Invalid input!");
                return;
            }

            ShowTime show = currentShows[cmbShow.getSelectedIndex()];

            if(show.bookSeats(tickets)) {
                Customer c = new Customer(name);
                Booking b = new Booking(c, show, tickets);

                area.append(b.getReceipt()+"\n-----------------------\n");
                loadShows(currentShows);
            } else {
                JOptionPane.showMessageDialog(this,"Not enough seats!");
            }

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this,"Invalid input!");
        }
    }

    public static void main(String[] args) {
        new TheaterGUI();
    }
}
