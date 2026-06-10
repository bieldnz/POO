package org.example;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;

public class AlunoBoundary implements Tela {

    private TextField txtNome = new TextField();
    private TextField txtMatricula = new TextField();
    
    @Override
    public Pane render() {

        BorderPane panPrincipal = new BorderPane();

        GridPane paneCampos = new GridPane();

         paneCampos.add( new Label("Nome"), 0, 0 );
         paneCampos.add(txtNome, 1, 0);

         paneCampos.add( new Label("Matrícula"), 0, 1);
         paneCampos.add(txtMatricula, 1, 1);

         panPrincipal.setCenter( paneCampos );

        return panPrincipal;
    }
}
