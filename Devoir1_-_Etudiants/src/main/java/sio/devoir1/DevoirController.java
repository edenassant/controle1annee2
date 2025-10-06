package sio.devoir1;

import javafx.collections.FXCollections;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import sio.devoir1.models.Plat;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ResourceBundle;

public class DevoirController implements Initializable {

    private HashMap<String, ArrayList<Plat>> lesPlats;
    private HashMap<String,HashMap<String, ArrayList<Plat>>> lesCartes;
    Alert alert;
    @FXML
    private ListView lvCategories;
    @FXML
    private ListView lvMenus;
    @FXML
    private ListView lvCartes;
    @FXML
    private TableColumn tcNomPlat;
    @FXML
    private TableView<Plat> tvPlats;
    @FXML
    private TableColumn tcPrixPlat;
    @FXML
    private Button btnAjouter;
    @FXML
    private TreeView<String> tvCartes;
    @FXML
    private ImageView img1;
    @FXML
    private ImageView img3;
    @FXML
    private ImageView img2;
    @FXML
    private Pane pane1;
    @FXML
    private Pane pane2;
    @FXML
    private Pane pane3;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // A ne pas effacer
        lesPlats = new HashMap<>();
        lesCartes = new HashMap<>();
        alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Choix incorrect");
        alert.setHeaderText("");
        // On charge les données
        downloadDatas();

        // Pour que les images prennent toute la largeur et hauteur de chaque Pane
        img1.fitWidthProperty().bind(pane1.widthProperty());
        img1.fitHeightProperty().bind(pane1.heightProperty());
        img1.setPreserveRatio(false);

        img2.fitWidthProperty().bind(pane2.widthProperty());
        img2.fitHeightProperty().bind(pane2.heightProperty());
        img2.setPreserveRatio(false);

        img3.fitWidthProperty().bind(pane3.widthProperty());
        img3.fitHeightProperty().bind(pane3.heightProperty());
        img3.setPreserveRatio(false);

        tcNomPlat.setCellValueFactory(new PropertyValueFactory<>("nom"));
        tcPrixPlat.setCellValueFactory(new PropertyValueFactory<>("prix"));

        lvCartes.getItems().addAll("Carte d'hiver","Carte de printemps","Carte de noël");
        lvMenus.getItems().addAll("Menu BIO","Menu VIP","Menu enfant","Menu végétarien");





        lvCategories.setItems(FXCollections.observableArrayList(lesPlats.keySet()));








        // A vous de jouer pour remplir le ListView avec les catégories
    }

    // Permet de charger les données dans la HashMap "lesPlats"
    public void downloadDatas()
    {
        // A ne pas effacer
        // Entrées
        ArrayList<Plat> entrees = new ArrayList<>();
        entrees.add(new Plat("Salade César", 5.50,"/Images/Image1.jpg"));
        entrees.add(new Plat("Soupe à l’oignon", 4.00,"/Images/Image2.jpg"));
        entrees.add(new Plat("Bruschetta", 3.80,"/Images/Image3.jpg"));
        entrees.add(new Plat("Carpaccio de bœuf", 6.50,"/Images/Image4.jpg"));
        entrees.add(new Plat("Assiette de charcuterie", 7.00,"/Images/Image5.jpg"));
        entrees.add(new Plat("Œufs mimosa", 4.20,"/Images/Image6.jpg"));
        entrees.add(new Plat("Salade de chèvre chaud", 5.90,"/Images/Image7.jpg"));
        entrees.add(new Plat("Tapenade avec toasts", 3.50,"/Images/Image8.jpg"));

        // Plats principaux
        ArrayList<Plat> plats = new ArrayList<>();
        plats.add(new Plat("Steak frites", 12.50,"/Images/Image9.jpg"));
        plats.add(new Plat("Poulet rôti", 11.00,"/Images/Image10.jpg"));
        plats.add(new Plat("Lasagnes", 10.50,"/Images/Image11.jpg"));
        plats.add(new Plat("Pizza Margherita", 9.90,"/Images/Image12.jpg"));
        plats.add(new Plat("Bœuf bourguignon", 13.50,"/Images/Image13.jpg"));
        plats.add(new Plat("Couscous royal", 14.00,"/Images/Image14.jpg"));
        plats.add(new Plat("Risotto aux champignons", 11.50,"/Images/Image15.jpg"));
        plats.add(new Plat("Poisson grillé", 12.80,"/Images/Image16.jpg"));

        // Desserts
        ArrayList<Plat> desserts = new ArrayList<>();
        desserts.add(new Plat("Tiramisu", 4.50,"/Images/Image17.jpg"));
        desserts.add(new Plat("Crème brûlée", 4.20,"/Images/Image18.jpg"));
        desserts.add(new Plat("Mousse au chocolat", 3.90,"/Images/Image19.jpg"));
        desserts.add(new Plat("Profiteroles", 5.20,"/Images/Image20.jpg"));
        desserts.add(new Plat("Île flottante", 4.00,"/Images/Image21.jpg"));
        desserts.add(new Plat("Tarte aux pommes", 4.80,"/Images/Image22.jpg"));
        desserts.add(new Plat("Fondant au chocolat", 5.50,"/Images/Image23.jpg"));
        desserts.add(new Plat("Panna cotta aux fruits rouges", 4.70,"/Images/Image24.jpg"));

        // Remplissage de la HashMap
        lesPlats.put("Entrées", entrees);
        lesPlats.put("Plats", plats);
        lesPlats.put("Desserts", desserts);
    }

    @FXML
    public void lvCategoriesClicked(Event event) {

        String categorie = (String) lvCategories.getSelectionModel().getSelectedItem();
        if (categorie != null) {
            tvPlats.setItems(FXCollections.observableArrayList(lesPlats.get(categorie)));
        }

    }

    @FXML
    public void btnAjouterClicked(Event event) {


        Alert alert = new Alert(Alert.AlertType.WARNING);

        if(tvPlats.getSelectionModel().getSelectedItem() != null) {
            alert.setTitle("Choix incorrect");
            alert.setContentText("Veuillez choisir un plat ");
            alert.showAndWait();
        }

        if(tvCartes.getSelectionModel().getSelectedItem() != null) {
            alert.setTitle("Choix incorrect");
            alert.setContentText("Veuillez choisir une carte ");
            alert.showAndWait();
        }
        if(lvMenus.getSelectionModel().getSelectedItem() != null) {
            alert.setTitle("Choix incorrect");
            alert.setContentText("Veuillez choisir un menu ");
            alert.showAndWait();
        }
        if(lvMenus.getSelectionModel().getSelectedItem().equals(3)) {
            alert.setTitle("Choix incorrect");
            alert.setContentText("Il existe deja 3 plats pour ce menu  ");
        }



        String   Carte = (String) lvCartes.getSelectionModel().getSelectedItem();
        String   Menu = (String) lvMenus.getSelectionModel().getSelectedItem();
        String Categorie = (String) lvCategories.getSelectionModel().getSelectedItem();

        Plat plat = tvPlats.getSelectionModel().getSelectedItem();


        if(!lesCartes.containsKey(Carte)) {
            lesCartes.put(Carte, new HashMap<>());
        }
        if(!lesCartes.get(Carte).containsKey(Menu)) {
            lesCartes.get(Carte).put(Menu, new ArrayList<>());
        }

        if(lesCartes.get(Carte).get(Menu).size() >=3 ){
            alert.setHeaderText("Choix incorrect");
            alert.setContentText("Il existe déjà 3 plats pour ce menu !");
            alert.showAndWait();

        }

        else{
            Alert alert2 = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setHeaderText("Choix correct");
            alert.showAndWait();
        }

        lesCartes.get(Carte).get(Menu).add(plat);

        afficherLesCartes();


    }

    public void afficherLesCartes()
    {

        TreeItem<String> racijne = new TreeItem<>("Les cartes");
        racijne.setExpanded(true);


        lesCartes.forEach((nomCarte, menus) -> {
            TreeItem<String> carteNode = new TreeItem<>(nomCarte);
            carteNode.setExpanded(true);

            menus.forEach((nomMenu,plats) -> {
                TreeItem<String> menuNode = new TreeItem<>(nomMenu);
                menuNode.setExpanded(true);


                plats.forEach(plat -> {
                    TreeItem<String> platNode = new TreeItem<>(plat.getNom() + "   " + plat.getPrix());
                    menuNode.getChildren().add(platNode);
                    platNode.setExpanded(true);
                });

                carteNode.getChildren().add(menuNode);


            });

            racijne.getChildren().add(carteNode);
    });
        tvCartes.setRoot(racijne);
    }
    @FXML
    public void tvCartesClicked(Event event) {

        TreeItem<String> selectedNode = tvCartes.getSelectionModel().getSelectedItem();


        if (selectedNode == null || selectedNode.getParent() == null || selectedNode.getParent().getParent() == null) {
            img1.setImage(null);
            img2.setImage(null);
            img3.setImage(null);
            return;
        }

        TreeItem<String> parentNode = selectedNode.getParent();
        TreeItem<String> grandParentNode = parentNode.getParent();


        if (grandParentNode != null && parentNode != null && parentNode.getParent() != null) { // selectedNode = Plat
            String nomCarte = parentNode.getParent().getValue();
            String nomMenu = parentNode.getValue();
            String nomPlat = selectedNode.getValue().split("   ")[0];


            ArrayList<Plat> plats = lesCartes.get(nomCarte).get(nomMenu);


            for (int i = 0; i < plats.size(); i++) {
                if (plats.get(i).getNom().equals(nomPlat)) {
                    plats.remove(i);

                }
            }



            ArrayList<Plat> platsMenu = lesCartes.get(nomCarte).get(nomMenu);
            double total = 0;
            for (Plat p : platsMenu) {
                total += p.getPrix();
            }
            double moyenne = platsMenu.isEmpty() ? 0 : total / platsMenu.size();
            parentNode.setValue(nomMenu + " - " + moyenne);



            if (plats.size() < 3) {
                img1.setImage(null);
                img2.setImage(null);
                img3.setImage(null);
            }
        }




    }
}