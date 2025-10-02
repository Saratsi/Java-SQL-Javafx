import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;




public class InsertUserController {

    @FXML
    private TextField idField;
    @FXML
    private TextField nameField;
    @FXML
    private TextField emailField;
    @FXML
    private Label statusLabel;

    @FXML
    private void handleInsertUser()
    {
        String idText = idField.getText();
        String name = nameField.getText();
        String email = emailField.getText();

        if(idText.isEmpty() || name.isEmpty() || email.isEmpty())
        {
            statusLabel.setText("Please fill all fields");
            return;
        }

        try
        {
            int id = Integer.parseInt(idText);

            try(Connection conn = ConnectionDB.getConnection())
            {
                String sql = "INSERT INTO users(id,name,email) VALUES(?,?,?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1,id);
                stmt.setString(2,name);
                stmt.setString(3,email);

                int rows = stmt.executeUpdate();
                if(rows > 0)
                {
                    statusLabel.setText("User Inserted");
                    idField.clear();
                    nameField.clear();
                    emailField.clear();
                }
                else
                {
                    statusLabel.setText("Failed");
                }
            }
            catch(SQLException e)
            {
                statusLabel.setText("Error" + e.getMessage());
                e.printStackTrace();
            }
        }
        catch(NumberFormatException e)
        {
            statusLabel.setText("ID must be a number");
        }
    }
}
