module fes.aragon.lectrodecaracteres {
    requires javafx.controls;
    requires javafx.fxml;


    opens fes.aragon.lectordecaracteres to javafx.fxml;
    exports fes.aragon.lectordecaracteres;
}