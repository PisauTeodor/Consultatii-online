package Proiect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Medic extends Utilizator {

    private String specializare;

    public Medic() {}

    public Medic(int id, String nume, String prenume, String email, String tel, Date data, String pass, String gen, String spec) {
        super(id, nume, prenume, email, tel, data.toString(), pass, gen);
        this.specializare = spec;
    }

    public Medic[] listaMedici() {

        List<Medic> lista = new ArrayList<>();

        String sql = "SELECT * FROM medici";

        try (Connection con = DBConnection.getConn();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Medic(
                        rs.getInt("id"),
                        rs.getString("nume"),
                        rs.getString("prenume"),
                        rs.getString("email"),
                        rs.getString("nrTelefon"),
                        rs.getDate("dataNasterii"),
                        null,
                        rs.getString("gen"),
                        rs.getString("specializare")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista.toArray(new Medic[0]);
    }

    public String getSpecializare() {
        return specializare;
    }
}