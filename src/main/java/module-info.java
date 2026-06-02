module lk.orm_project01 {

    requires javafx.controls;
    requires javafx.fxml;

    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires java.naming;
    requires java.sql;

    requires static lombok;
//    requires lk.orm_project01;
    requires javafx.base;
    requires javafx.graphics;
    requires spring.security.crypto;
    requires java.rmi;
//    requires lk.orm_project01;
    requires jbcrypt;
//    requires lk.orm_project01;
//    requires lk.orm_project01;
//    requires lk.orm_project01;


    opens lk.orm_project01 to org.hibernate.orm.core;
    exports lk.orm_project01;
    opens lk.orm_project01.dto to javafx.base;
    exports lk.orm_project01.Controller;
    exports lk.orm_project01.TM;
    opens lk.orm_project01.Controller to javafx.fxml;

    opens lk.orm_project01.entity to org.hibernate.orm.core;
}