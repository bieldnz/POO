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

public class DisciplinaBoundary implements Tela {

    private TextField txtNome = new TextField();
    private TextField txtCargaHoraria = new TextField();
    private ComboBox<Curso> cmbCurso = new ComboBox<>();

    private DisciplinaControl control = new DisciplinaControl();

    private TableView<Disciplina> table = new TableView<>();

    @Override
    public Pane render() {
        BorderPane panPrincipal = new BorderPane();
        GridPane paneCampos = new GridPane();

        // Recarrega os cursos para garantir que a lista esteja atualizada
        control.carregarCursos();
        cmbCurso.setItems(control.getListaCursos());

        paneCampos.add(new Label("Nome"), 0, 0);
        paneCampos.add(txtNome, 1, 0);
        
        paneCampos.add(new Label("Carga Horária"), 0, 1);
        paneCampos.add(txtCargaHoraria, 1, 1);

        paneCampos.add(new Label("Curso"), 0, 2);
        paneCampos.add(cmbCurso, 1, 2);

        Button btnSalvar = new Button("Salvar");
        btnSalvar.setOnAction(e -> {
            control.salvar();
            new Alert(AlertType.INFORMATION, "Disciplina gravada com sucesso").show();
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
        Bindings.bindBidirectional(txtCargaHoraria.textProperty(), control.cargaHorariaProperty());
        Bindings.bindBidirectional(cmbCurso.valueProperty(), control.cursoSelecionadoProperty());

        // Criar as colunas da tabela
        TableColumn<Disciplina, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(
            itemData -> new ReadOnlyStringWrapper(itemData.getValue().getNome())
        );

        TableColumn<Disciplina, String> colCargaHoraria = new TableColumn<>("Carga Horária");
        colCargaHoraria.setCellValueFactory(
            itemData -> new ReadOnlyStringWrapper(String.valueOf(itemData.getValue().getCargaHoraria()))
        );

        TableColumn<Disciplina, String> colCurso = new TableColumn<>("Curso");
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

        TableColumn<Disciplina, Void> colAcoes = new TableColumn<>("Ações");

        table.getSelectionModel().selectedItemProperty().addListener(
            (obj, antigo, novo) -> control.fromEntity(novo)
        );

        table.getColumns().add(colNome);
        table.getColumns().add(colCargaHoraria);
        table.getColumns().add(colCurso);
        table.getColumns().add(colAcoes);

        table.setItems(control.getLista());

        Callback<TableColumn<Disciplina, Void>, TableCell<Disciplina, Void>> callback = new Callback<>() {
            @Override
            public TableCell<Disciplina, Void> call(TableColumn<Disciplina, Void> column) {
                return new TableCell<Disciplina, Void>() {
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
                                "Apagar esta Disciplina?", ButtonType.YES, ButtonType.NO);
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
