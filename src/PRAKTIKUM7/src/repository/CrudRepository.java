package repository;

import javafx.collections.ObservableList;
import java.sql.SQLException;

public interface CrudRepository<T> {
    ObservableList<T> ambilSemua() throws SQLException;
    void simpan(T data) throws SQLException;
    void ubah(T data) throws SQLException;
    void hapus(int id) throws SQLException;
}