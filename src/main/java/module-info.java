module iub.oop.courseproject.demo6 {
    requires javafx.controls;
    requires javafx.fxml;


    opens iub.oop.courseproject.demo6 to javafx.fxml;
    exports iub.oop.courseproject.demo6;
}