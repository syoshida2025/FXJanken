module com.kawahara.fxjanken {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.kawahara.fxjanken to javafx.fxml;
    exports com.kawahara.fxjanken;
}