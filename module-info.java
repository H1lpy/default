module ru.demo.pm02_02 {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires java.naming;
    requires java.desktop;


    opens ru.demo.pm02_02 to javafx.fxml;
    exports ru.demo.pm02_02;
    opens ru.demo.pm02_02.model to org.hibernate.orm.core, javafx.base;
}