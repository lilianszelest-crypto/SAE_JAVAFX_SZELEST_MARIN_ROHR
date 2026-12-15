module com.example.sae_szelest_marin_rorh {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sae_szelest_marin_rorh to javafx.fxml;
    exports com.example.sae_szelest_marin_rorh;
}