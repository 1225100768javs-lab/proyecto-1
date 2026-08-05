package mx.utng.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import mx.utng.dao.LibroDAO;
import mx.utng.model.Libro;


public class LibroController {


    @FXML
    private TextField txtISBN;

    @FXML
    private TextField txtTitulo;

    @FXML
    private TextField txtAutor;

    @FXML
    private TextField txtEditorial;

    @FXML
    private TextField txtAnio;

    @FXML
    private TextField txtExistencias;

    @FXML
    private TextField txtDisponibles;

    @FXML
    private TextField txtBuscar;

    //tabView
    @FXML
    private TableView<Libro> tblLibros;

    @FXML
    private TableColumn<Libro,Integer> colId;

    @FXML
    private TableColumn<Libro,String> colTitulo;

    @FXML
    private TableColumn<Libro,String> colAutor;

    @FXML
    private TableColumn<Libro,String> colEditorial;

    @FXML
    private TableColumn<Libro,Integer> colAnio;

    @FXML
    private TableColumn<Libro,Integer> colExistencias;


    private LibroDAO dao = new LibroDAO();




    @FXML
    private void nuevo() {

        txtISBN.clear();
        txtTitulo.clear();
        txtAutor.clear();
        txtEditorial.clear();
        txtAnio.clear();
        txtExistencias.clear();
        txtDisponibles.clear();

    }

    @FXML
    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colAutor.setCellValueFactory(new PropertyValueFactory<>("autor"));
        colEditorial.setCellValueFactory(new PropertyValueFactory<>("editorial"));
        colAnio.setCellValueFactory(new PropertyValueFactory<>("anio"));
        colExistencias.setCellValueFactory(new PropertyValueFactory<>("existencias"));

        cargarLibros();
    }

    private void cargarLibros(){

        ObservableList<Libro> lista =
                FXCollections.observableArrayList(
                        dao.listar()
                );

        // aquí conectaremos el TableView
                tblLibros.setItems(lista);      //<---
    }





    @FXML
    private void guardarLibro(){

        Libro libro = new Libro();

        libro.setIsbn(txtISBN.getText());
        libro.setTitulo(txtTitulo.getText());
        libro.setAutor(txtAutor.getText());
        libro.setEditorial(txtEditorial.getText());

        libro.setAnio(
            Integer.parseInt(txtAnio.getText())
        );

        libro.setExistencias(
            Integer.parseInt(txtExistencias.getText())
        );

        libro.setDisponibles(
            Integer.parseInt(txtDisponibles.getText())
        );


        if(dao.insertar(libro)){

            mostrarMensaje("Libro guardado correctamente");
            limpiar();
            cargarLibros();

        }

        //<---
        mostrarTabla();
    }


    @FXML
    private void actualizar(){
        System.out.println("Actualizando...");
        Libro libro=new Libro();
        String sql = "UPDATE tb_libros SET  isbn=?,titulo=?,autor=?,editorial=?,anio=?,existencias=?,disponibles=? WERE=id";
        libro.setIsbn(txtISBN.getText());
        libro.setAutor(txtAutor.getText());
        libro.setTitulo(txtAutor.getText());
        libro.setAnio(Integer.parseInt(txtAnio.getText()));
        libro.setEditorial(txtEditorial.getText());
        libro.setDisponibles(Integer.parseInt(txtDisponibles.getText()));
        libro.setExistencias(Integer.parseInt(txtExistencias.getText()));
        libro.setId(Integer.parseInt(txtBuscar.getText()));
        if (dao.actualizar(libro)){
            mostrarMensaje("libro actializado correctamente...");
            limpiar();
            cargarLibros();
        }else{
            mostrarMensaje("Error al actualizar el libro!..");
        }
        

    }

    @FXML
    private void eliminar(){
        System.out.println("Eliminando...");
        int id = Integer.parseInt(txtBuscar.getText());
        if (dao.eliminar(id)){
            mostrarMensaje("libro eliminado .....");
            limpiar();
            cargarLibros();
        }else{
            mostrarMensaje("libro no encontrado....");
        }
    }

    @FXML
    private void limpiar(){

        txtISBN.clear();
        txtTitulo.clear();
        txtAutor.clear();
        txtEditorial.clear();
        txtAnio.clear();
        txtExistencias.clear();
        txtDisponibles.clear();

    }

    @FXML
    private void buscar(){
        System.out.println("Buscando...");
        Libro libro = new Libro();

        libro= dao.buscar(Integer.parseInt(txtBuscar.getText()));

        if(libro!=null){
            txtISBN.setText(libro.getIsbn());
            txtTitulo.setText(libro.getTitulo());
            txtAutor.setText(libro.getAutor());
            txtEditorial.setText(libro.getEditorial());
            txtAnio.setText("" + libro.getAnio());
            txtExistencias.setText("" + libro.getExistencias());
            txtDisponibles.setText("" + libro.getDisponibles());
        }else{
            mostrarMensaje("Libro No encontrado!!");
        }
    }


    private void mostrarMensaje(String mensaje){

        Alert alerta =
                new Alert(Alert.AlertType.INFORMATION);

        alerta.setContentText(mensaje);
        alerta.show();

    }

    public void mostrarTabla() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colAutor.setCellValueFactory(new PropertyValueFactory<>("autor"));
        colEditorial.setCellValueFactory(new PropertyValueFactory<>("editorial"));
        colAnio.setCellValueFactory(new PropertyValueFactory<>("anio"));
        colExistencias.setCellValueFactory(new PropertyValueFactory<>("existencias"));

        cargarLibros();
    }
    

}
