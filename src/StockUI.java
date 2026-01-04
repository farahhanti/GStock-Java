import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class StockUI {

    private final BorderPane root = new BorderPane();

    // Fichier de stockage (dans le working directory)
    private final Path filePath = Path.of("produits.txt");

    // Données
    private final ObservableList<Produit> produits = FXCollections.observableArrayList();
    private final FilteredList<Produit> filtered = new FilteredList<>(produits, p -> true);

    // Table
    private final TableView<Produit> table = new TableView<>();

    // Recherche
    private final TextField searchField = new TextField();

    // Formulaire
    private final TextField idField = new TextField();
    private final TextField nomField = new TextField();
    private final TextField prixField = new TextField();
    private final TextField qteField = new TextField();

    private final Label status = new Label();

    // Mode édition
    private boolean editMode = false;
    private Produit editingProduit = null;

    // Boutons
    private final Button addBtn = new Button("➕ Ajouter");
//    private final Button updateBtn = new Button("✏️ Mettre à jour");
    private final Button cancelEditBtn = new Button("↩ Annuler");

    public StockUI() {
        buildTop();
        buildCenter();
        buildRight();
        buildBottom();

        wireSelectionToForm();
        wireSearch();

        loadFromFile();
        enableDoubleClickEdit();

    }

    /* ===================== TOP ===================== */
    private void buildTop() {
        Label title = new Label("Gestion de Stock");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        searchField.setPromptText("🔍 Rechercher par nom (live)...");
        searchField.setPrefWidth(320);

        HBox topLine = new HBox(15, title, searchField);
        topLine.setPadding(new Insets(15));
        topLine.setStyle("-fx-alignment: center-left;");

        root.setTop(topLine);
    }

    /* ===================== CENTER (TABLE) ===================== */
    private void buildCenter() {
        TableColumn<Produit, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idProduit"));

        TableColumn<Produit, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));

        TableColumn<Produit, Double> colPrix = new TableColumn<>("Prix");
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prixUnitaire"));

        TableColumn<Produit, Integer> colQte = new TableColumn<>("Quantité");
        colQte.setCellValueFactory(new PropertyValueFactory<>("quantite"));

        TableColumn<Produit, Double> colValeur = new TableColumn<>("Valeur");
        colValeur.setCellValueFactory(cd ->
                new SimpleDoubleProperty(cd.getValue().calculerValeurStock()).asObject()
        );

        table.getColumns().addAll(colId, colNom, colPrix, colQte, colValeur);

        // On affiche la liste filtrée
        table.setItems(filtered);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        root.setCenter(table);
    }

    /* ===================== RIGHT (FORM) ===================== */
    private void buildRight() {
        GridPane form = new GridPane();
        form.setPadding(new Insets(15));
        form.setHgap(10);
        form.setVgap(10);
        form.setPrefWidth(320);

        Label formTitle = new Label("Ajouter / Modifier");
        formTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        idField.setPromptText("ID");
        nomField.setPromptText("Nom");
        prixField.setPromptText("Prix");
        qteField.setPromptText("Quantité");

        addBtn.setMaxWidth(Double.MAX_VALUE);
//        updateBtn.setMaxWidth(Double.MAX_VALUE);
//        cancelEditBtn.setMaxWidth(Double.MAX_VALUE);

        addBtn.setOnAction(e -> ajouterProduit());
//        updateBtn.setOnAction(e -> updateProduit());
//        cancelEditBtn.setOnAction(e -> resetForm());

        // Au début, on n'est pas en mode édition
//        updateBtn.setDisable(true);
//        cancelEditBtn.setDisable(true);

        form.add(formTitle, 0, 0, 2, 1);

        form.add(new Label("ID"), 0, 1);
        form.add(idField, 1, 1);

        form.add(new Label("Nom"), 0, 2);
        form.add(nomField, 1, 2);

        form.add(new Label("Prix"), 0, 3);
        form.add(prixField, 1, 3);

        form.add(new Label("Quantité"), 0, 4);
        form.add(qteField, 1, 4);

        form.add(addBtn, 0, 5, 2, 1);
//        form.add(updateBtn, 0, 6, 2, 1);
//        form.add(cancelEditBtn, 0, 7, 2, 1);

        root.setRight(form);
    }

    private void enableDoubleClickEdit() {
        table.setRowFactory(tv -> {
            TableRow<Produit> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    table.getSelectionModel().select(row.getItem());
                }
            });
            return row;
        });
    }


    /* ===================== BOTTOM ===================== */
    private void buildBottom() {
        Button deleteBtn = new Button("🗑 Supprimer");
        deleteBtn.setOnAction(e -> supprimerProduit());

        Button saveBtn = new Button("💾 Enregistrer");
        saveBtn.setOnAction(e -> saveToFile());

        Button reloadBtn = new Button("🔄 Recharger");
        reloadBtn.setOnAction(e -> {
            produits.clear();
            resetForm();
            loadFromFile();
        });

        HBox box = new HBox(15, deleteBtn, saveBtn, reloadBtn, status);
        box.setPadding(new Insets(10));

        root.setBottom(box);
    }

    /* ===================== SELECTION -> FORM ===================== */
    private void wireSelectionToForm() {
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
            if (selected == null) return;

            // Remplir le formulaire
            idField.setText(String.valueOf(selected.getIdProduit()));
            nomField.setText(selected.getNom());
            prixField.setText(String.valueOf(selected.getPrixUnitaire()));
            qteField.setText(String.valueOf(selected.getQuantite()));

            // Passer en mode édition
            editMode = true;
            editingProduit = selected;

            idField.setDisable(true);        // ID non modifiable (pratique + évite conflits)
            addBtn.setDisable(true);

//            updateBtn.setDisable(false);
//            cancelEditBtn.setDisable(false);

//            status.setText("✏️ Mode édition (clic sur Mettre à jour)");
        });
    }

    /* ===================== SEARCH ===================== */
    private void wireSearch() {
        searchField.textProperty().addListener((obs, old, value) -> {
            String q = value == null ? "" : value.trim().toLowerCase();

            filtered.setPredicate(p -> {
                if (q.isEmpty()) return true;
                return p.getNom() != null && p.getNom().toLowerCase().contains(q);
            });
        });
    }

    /* ===================== ACTIONS ===================== */
    private void ajouterProduit() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String nom = nomField.getText().trim();
            double prix = Double.parseDouble(prixField.getText().trim());
            int qte = Integer.parseInt(qteField.getText().trim());

            if (nom.isEmpty()) {
                status.setText("❌ Nom vide");
                return;
            }

            boolean exists = produits.stream().anyMatch(p -> p.getIdProduit() == id);
            if (exists) {
                status.setText("❌ ID déjà existant");
                return;
            }

            produits.add(new Produit(id, nom, prix, qte));
            status.setText("✅ Produit ajouté (pense à enregistrer)");

            resetForm();
        } catch (Exception e) {
            status.setText("❌ Données invalides (ID/Prix/Quantité)");
        }
    }

    private void updateProduit() {
        if (!editMode || editingProduit == null) {
            status.setText("⚠️ Sélectionne un produit à modifier");
            return;
        }

        try {
            // ID est figé
            int id = editingProduit.getIdProduit();
            String nom = nomField.getText().trim();
            double prix = Double.parseDouble(prixField.getText().trim());
            int qte = Integer.parseInt(qteField.getText().trim());

            if (nom.isEmpty()) {
                status.setText("❌ Nom vide");
                return;
            }

            // On remplace l'objet dans la liste (sans setters)
            int index = produits.indexOf(editingProduit);
            if (index == -1) {
                status.setText("❌ Produit introuvable dans la liste");
                resetForm();
                return;
            }

            Produit updated = new Produit(id, nom, prix, qte);
            produits.set(index, updated);

            // Très important : remettre la sélection pour continuité UX
            table.getSelectionModel().select(updated);
            table.refresh();

            status.setText("✅ Produit mis à jour (pense à enregistrer)");
            resetForm();
        } catch (Exception e) {
            status.setText("❌ Données invalides (Prix/Quantité)");
        }
    }

    private void supprimerProduit() {
        Produit selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            status.setText("⚠️ Sélectionne un produit");
            return;
        }
        produits.remove(selected);
        status.setText("🗑 Produit supprimé (pense à enregistrer)");
        resetForm();
    }

    private void resetForm() {
        editMode = false;
        editingProduit = null;

        idField.clear();
        nomField.clear();
        prixField.clear();
        qteField.clear();

        idField.setDisable(false);
        addBtn.setDisable(false);

//        updateBtn.setDisable(true);
//        cancelEditBtn.setDisable(true);

        table.getSelectionModel().clearSelection();
    }

    /* ===================== FILE I/O ===================== */
    private void loadFromFile() {
        if (!Files.exists(filePath)) {
            status.setText("ℹ️ produits.txt introuvable (sera créé à l’enregistrement)");
            return;
        }

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;
            int count = 0;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                // id;nom;prix;quantite
                String[] parts = line.split(";");
                if (parts.length != 4) continue;

                int id = Integer.parseInt(parts[0].trim());
                String nom = parts[1].trim();
                double prix = Double.parseDouble(parts[2].trim());
                int qte = Integer.parseInt(parts[3].trim());

                produits.add(new Produit(id, nom, prix, qte));
                count++;
            }

            status.setText("✅ Chargé: " + count + " produit(s)");
        } catch (Exception e) {
            status.setText("❌ Erreur lecture produits.txt");
        }
    }

    private void saveToFile() {
        try (BufferedWriter bw = Files.newBufferedWriter(filePath)) {
            for (Produit p : produits) {
                bw.write(p.getIdProduit() + ";" + p.getNom() + ";" + p.getPrixUnitaire() + ";" + p.getQuantite());
                bw.newLine();
            }
            status.setText("✅ Enregistré dans produits.txt");
        } catch (IOException e) {
            status.setText("❌ Erreur écriture produits.txt");
        }
    }

    /* ===================== ROOT ===================== */
    public Parent getRoot() {
        return root;
    }
}
