package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.util.ArrayList;

import org.example.AlunoBoundary;
import org.example.CursoBoundary;
import org.example.ProfessorBoundary;

public class PrincipalBoundary extends Application {

    private BorderPane pane = new BorderPane();
    private MenuBar menuBar = new MenuBar();

    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(pane, 800, 600);

        pane.setCenter(new AlunoBoundary().render());

        MenuBar menuBar = generateMenuBarObject();
        pane.setTop(menuBar);

        stage.setScene(scene);
        stage.setTitle("Controle Acadêmico");
        stage.show();
    }

    private MenuBar generateMenuBarObject(){
        Menu menuCadastro = new Menu("Cadastro");

        MenuItem itemAluno = new MenuItem("Aluno");
        MenuItem itemCurso = new MenuItem("Curso");
        MenuItem itemDisciplina = new MenuItem("Disciplina");
        MenuItem itemProfessor = new MenuItem("Professor");

        itemAluno.setOnAction(e -> pane.setCenter(new AlunoBoundary().render()));
        itemCurso.setOnAction(e -> pane.setCenter(new CursoBoundary().render()));
        itemDisciplina.setOnAction(e -> pane.setCenter(new DisciplinaBoundary().render()));
        itemProfessor.setOnAction(e -> pane.setCenter(new ProfessorBoundary().render()));

        menuCadastro.getItems().addAll(itemAluno, itemCurso, itemDisciplina, itemProfessor);

        menuBar.getMenus().clear();
        menuBar.getMenus().add(menuCadastro);

        return menuBar;
    }

}