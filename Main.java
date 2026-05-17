import javax.swing.JOptionPane;

public class Main {
    private LoginView loginView;
    private DashboardView dashboardView;
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new Main().startApp();
        });
    }
    public void startApp() {
        loginView = new LoginView(this);
        dashboardView = new DashboardView(this);
        loginView.setVisible(true);
    }
    public void authenticate(String username, String password) {
        if (username.equals("admin") && password.equals("password123")) {
            loginView.setVisible(false);
            dashboardView.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(loginView, "Invalid Credentials!");
        }
    }
    public void logout() {
        dashboardView.setVisible(false);
        loginView.clearFields();
        loginView.setVisible(true);
    }
}