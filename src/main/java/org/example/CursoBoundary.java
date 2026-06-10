package org.example;

import java.util.Optional;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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

public class CursoBoundary implements Tela {

    private TextField txtNome = new TextField();
    private ObservableList<String> periodos = FXCollections.observableArrayList("Manhã", "Tarde", "Noite");
    private ComboBox<String> cmbPeriodo = new ComboBox<>();

    private CursoControl control = new CursoControl();

    private TableView<Curso> table = new TableView<>();

    @Override
    public Pane render() {
        BorderPane panPrincipal = new BorderPane();
        GridPane paneCampos = new GridPane();

        cmbPeriodo.setItems(periodos);

        paneCampos.add(new Label("Nome"), 0, 0);
        paneCampos.add(txtNome, 1, 0);
        
        paneCampos.add(new Label("Período"), 0, 1);
        paneCampos.add(cmbPeriodo, 1, 1);

        Button btnSalvar = new Button("Salvar");
        btnSalvar.setOnAction(e -> {
            control.salvar();
            new Alert(AlertType.INFORMATION, "Curso gravado com sucesso").show();
        });

        Button btnPesquisar = new Button("Pesquisar");
        btnPesquisar.setOnAction(e -> {
            control.pesquisar();
        });

        paneCampos.add(btnSalvar, 0, 2);
        paneCampos.add(btnPesquisar, 1, 2);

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
        Bindings.bindBidirectional(cmbPeriodo.valueProperty(), control.periodoProperty());

        // Criar as colunas da tabela
        TableColumn<Curso, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(
            itemData -> new ReadOnlyStringWrapper(itemData.getValue().getNome())
        );

        TableColumn<Curso, String> colPeriodo = new TableColumn<>("Período");
        colPeriodo.setCellValueFactory(
            itemData -> new ReadOnlyStringWrapper(itemData.getValue().getPeriodo())
        );

        TableColumn<Curso, Void> colAcoes = new TableColumn<>("Ações");

        table.getSelectionModel().selectedItemProperty().addListener(
            (obj, antigo, novo) -> control.fromEntity(novo)
        );

        table.getColumns().add(colNome);
        table.getColumns().add(colPeriodo);
        table.getColumns().add(colAcoes);

        table.setItems(control.getLista());

        Callback<TableColumn<Curso, Void>, TableCell<Curso, Void>> callback = new Callback<>() {
            @Override
            public TableCell<Curso, Void> call(TableColumn<Curso, Void> column) {
                return new TableCell<Curso, Void>() {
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
                                "Apagar este Curso?", ButtonType.YES, ButtonType.NO);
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
