module cz.vaculciksps.kontrolabaterie {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.vaculciksps.kontrolabaterie to javafx.fxml;
    exports cz.vaculciksps.kontrolabaterie;
}