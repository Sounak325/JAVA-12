import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
public class PersonalLifeManager implements ActionListener {
    JFrame dashboard;
    JButton taskBtn, habitBtn, quoteBtn, journalBtn;
    JFrame taskFrame;
    JTextField taskField;
    JButton addTask, deleteTask;
    DefaultListModel<String> taskModel;
    JList<String> taskList;
    JFrame habitFrame;
    JCheckBox exercise, reading, meditation, study;
    JFrame quoteFrame;
    JLabel quoteLabel;
    JButton newQuote;
    JFrame journalFrame;
    JTextArea journalArea;

    String quotes[] = {
            "Believe in yourself",
            "Stay consistent",
            "Small steps every day",
            "Discipline beats motivation",
            "Focus on progress"
    };

    Random r = new Random();

    PersonalLifeManager() {

        // Dashboard
        dashboard = new JFrame("Personal Life Manager");
        dashboard.setSize(400,400);
        dashboard.setLayout(new GridLayout(5,1));
        JLabel title = new JLabel("Personal Productivity Dashboard", JLabel.CENTER);
        taskBtn = new JButton("Task Manager");
        habitBtn = new JButton("Habit Tracker");
        quoteBtn = new JButton("Quote Generator");
        journalBtn = new JButton("Mini Journal");
        dashboard.add(title);
        dashboard.add(taskBtn);
        dashboard.add(habitBtn);
        dashboard.add(quoteBtn);
        dashboard.add(journalBtn);
        taskBtn.addActionListener(this);
        habitBtn.addActionListener(this);
        quoteBtn.addActionListener(this);
        journalBtn.addActionListener(this);
        dashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        dashboard.setVisible(true);
    }
    void openTaskManager() {
        taskFrame = new JFrame("Task Manager");
        taskFrame.setSize(400,400);
        taskFrame.setLayout(new FlowLayout());
        taskField = new JTextField(20);
        addTask = new JButton("Add Task");
        deleteTask = new JButton("Delete Task");
        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);
        JScrollPane scroll = new JScrollPane(taskList);
        scroll.setPreferredSize(new Dimension(350,200));
        taskFrame.add(taskField);
        taskFrame.add(addTask);
        taskFrame.add(deleteTask);
        taskFrame.add(scroll);
        addTask.addActionListener(this);
        deleteTask.addActionListener(this);
        taskFrame.setVisible(true);
    }
    void openHabitTracker() {
        habitFrame = new JFrame("Habit Tracker");
        habitFrame.setSize(300,300);
        habitFrame.setLayout(new GridLayout(5,1));

        JLabel label = new JLabel("Today's Habits", JLabel.CENTER);

        exercise = new JCheckBox("Exercise");
        reading = new JCheckBox("Reading");
        meditation = new JCheckBox("Meditation");
        study = new JCheckBox("Study");

        habitFrame.add(label);
        habitFrame.add(exercise);
        habitFrame.add(reading);
        habitFrame.add(meditation);
        habitFrame.add(study);

        habitFrame.setVisible(true);
    }
    void openQuoteGenerator() {
        quoteFrame = new JFrame("Quote Generator");
        quoteFrame.setSize(400,200);
        quoteFrame.setLayout(new FlowLayout());
        quoteLabel = new JLabel("Click button for quote");
        newQuote = new JButton("Generate Quote");
        quoteFrame.add(quoteLabel);
        quoteFrame.add(newQuote);
        newQuote.addActionListener(this);
        quoteFrame.setVisible(true);
    }
    void openJournal() {
        journalFrame = new JFrame("Mini Journal");
        journalFrame.setSize(400,300);
        journalFrame.setLayout(new BorderLayout());
        journalArea = new JTextArea();
        JScrollPane scroll = new JScrollPane(journalArea);
        journalFrame.add(scroll, BorderLayout.CENTER);
        journalFrame.setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==taskBtn)
            openTaskManager();
        if(e.getSource()==habitBtn)
            openHabitTracker();
        if(e.getSource()==quoteBtn)
            openQuoteGenerator();
        if(e.getSource()==journalBtn)
            openJournal();
        if(e.getSource()==addTask) {
            String task = taskField.getText();
            if(!task.equals(""))
                taskModel.addElement(task);
        }
        if(e.getSource()==deleteTask) {
            int index = taskList.getSelectedIndex();
            if(index!=-1)
                taskModel.remove(index);
        }
        if(e.getSource()==newQuote) {
            int i = r.nextInt(quotes.length);
            quoteLabel.setText(quotes[i]);
        }
    }
    public static void main(String args[]) {
        new PersonalLifeManager();
    }
}