package org.example;

import java.util.Optional;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.util.Callback;

public class AlunoBoundary implements Tela {

    private TextField txtNome = new TextField();
    private TextField txtMatricula = new TextField();
    private ComboBox<Curso> cmbCurso = new ComboBox<>();

    private AlunoControl control = new AlunoControl();

    private TableView<Aluno> table = new TableView<>();

    @Override
    public Pane render() {
        BorderPane panPrincipal = new BorderPane();
        GridPane paneCampos = new GridPane();

        // Recarrega os cursos para garantir que a lista esteja atualizada
        control.carregarCursos();
        cmbCurso.setItems(control.getListaCursos());

        paneCampos.add(new Label("Nome"), 0, 0);
        paneCampos.add(txtNome, 1, 0);

        paneCampos.add(new Label("Matrícula"), 0, 1);
        paneCampos.add(txtMatricula, 1, 1);

        paneCampos.add(new Label("Curso"), 0, 2);
        paneCampos.add(cmbCurso, 1, 2);

        Button btnSalvar = new Button("Salvar");
        btnSalvar.setOnAction(e -> {
            if (cmbCurso.getValue() == null) {
                new Alert(AlertType.WARNING, "Selecione um curso para o aluno").show();
                return;
            }
            control.salvar();
            new Alert(AlertType.INFORMATION, "Aluno gravado com sucesso").show();
        });

        Button btnPesquisar = new Button("Pesquisar");
        btnPesquisar.setOnAction(e -> {
            control.pesquisar();
        });

        paneCampos.add(btnSalvar, 0, 3);
        paneCampos.add(btnPesquisar, 1, 3);

        // Safe loading of btnNovo image
        Button btnNovo = new Button("Limpar");
        try {
            var stream = getClass().getResourceAsStream("/images/borracha.png");
            if (stream != null) {
                Image iconNew = new Image(stream);
                ImageView imgViewNew = new ImageView(iconNew);
                imgViewNew.setFitWidth(25);
                imgViewNew.setFitHeight(25);
                btnNovo.setGraphic(imgViewNew);
                btnNovo.setText(""); // remove text if image loaded
            }
        } catch (Exception ex) {
            System.err.println("Erro ao carregar imagem borracha.png: " + ex.getMessage());
        }
        btnNovo.setOnAction(e -> control.limparCampos());
        paneCampos.add(btnNovo, 4, 0);

        panPrincipal.setTop(paneCampos);
        panPrincipal.setCenter(table);

        Bindings.bindBidirectional(txtNome.textProperty(), control.nomeProperty());
        Bindings.bindBidirectional(txtMatricula.textProperty(), control.matriculaProperty());
        Bindings.bindBidirectional(cmbCurso.valueProperty(), control.cursoSelecionadoProperty());

        // Criar as colunas da tabela
        TableColumn<Aluno, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(
                itemData -> new ReadOnlyStringWrapper(itemData.getValue().getNome()));

        TableColumn<Aluno, String> colMatricula = new TableColumn<>("Matrícula");
        colMatricula.setCellValueFactory(
                itemData -> new ReadOnlyStringWrapper(itemData.getValue().getMatricula()));

        TableColumn<Aluno, String> colCurso = new TableColumn<>("Curso");
        colCurso.setCellValueFactory(itemData -> {
            long cId = itemData.getValue().getCursoId();
            String cursoStr = "";
            for (Curso c : control.getListaCursos()) {
                if (c.getId() == cId) {
                    cursoStr = c.getNome() + " (" + c.getPeriodo() + ")";
                    break;
                }
            }
            return new ReadOnlyStringWrapper(cursoStr);
        });

        TableColumn<Aluno, Void> colAcoes = new TableColumn<>("Ações");

        table.getSelectionModel().selectedItemProperty().addListener(
                (obj, antigo, novo) -> control.fromEntity(novo));

        table.getColumns().add(colNome);
        table.getColumns().add(colMatricula);
        table.getColumns().add(colCurso);
        table.getColumns().add(colAcoes);

        table.setItems(control.getLista());

        Callback<TableColumn<Aluno, Void>, TableCell<Aluno, Void>> callback = new Callback<>() {
            @Override
            public TableCell<Aluno, Void> call(TableColumn<Aluno, Void> column) {
                return new TableCell<Aluno, Void>() {
                    private final Button btnApagar = new Button("Apagar");

                    {
                        try {
                            var stream = getClass().getResourceAsStream("/images/delete.png");
                            if (stream != null) {
                                Image iconDelete = new Image(stream);
                                ImageView imgViewDelete = new ImageView(iconDelete);
                                imgViewDelete.setFitWidth(25);
                                imgViewDelete.setFitHeight(25);
                                btnApagar.setGraphic(imgViewDelete);
                                btnApagar.setText(""); // remove text if image loaded
                            }
                        } catch (Exception ex) {
                            System.err.println("Erro ao carregar imagem delete.png: " + ex.getMessage());
                        }

                        btnApagar.setOnAction(e -> {
                            Alert alert = new Alert(AlertType.CONFIRMATION,
                                    "Apagar este Aluno?", ButtonType.YES, ButtonType.NO);
                            alert.setTitle("Confirma Deleção");

                            Optional<ButtonType> result = alert.showAndWait();
                            if (result.isPresent() && result.get() == ButtonType.YES) {
                                control.apagar(getIndex());
                            }
                        });
                    }

                    @Override
                    protected void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (!empty) {
                            setGraphic(btnApagar);
                        } else {
                            setGraphic(null);
                        }
                    }
                };
            }
        };

        colAcoes.setCellFactory(callback);

        return panPrincipal;
    }
}
