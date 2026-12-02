/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package meat_your_friends;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import outils.SingletonJDBC;

public class AffichageJoueurs {

    private final String pseudo;
    private final double latitude;
    private final double longitude;

    public AffichageJoueurs(String pseudo, double latitude, double longitude) {
        this.pseudo = pseudo;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getPseudo() {
        return pseudo;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public static List<AffichageJoueurs> recupererAutresJoueurs(String monPseudo) {
        List<AffichageJoueurs> resultat = new ArrayList<>();
        if (monPseudo == null || monPseudo.trim().isEmpty()) {
            return resultat;
        }

        String sql = "SELECT pseudo, latitude, longitude FROM Joueurs WHERE pseudo <> ?";
        try (PreparedStatement ps = SingletonJDBC.getInstance().getConnection().prepareStatement(sql)) {
            ps.setString(1, monPseudo.trim());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    resultat.add(new AffichageJoueurs(
                        rs.getString("pseudo"),
                        rs.getDouble("latitude"),
                        rs.getDouble("longitude")
                    ));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return resultat;
    }

    public static void dessinerJoueurs(Graphics2D g2d, List<AffichageJoueurs> joueurs, BufferedImage sprite) {
        for (AffichageJoueurs j : joueurs) {
            int px = (int) j.getLatitude();
            int py = (int) j.getLongitude();

            if (sprite != null) {
                g2d.drawImage(sprite, px, py, null);
            } else {
                g2d.setColor(Color.BLUE);
                g2d.fillOval(px, py, 24, 24);
            }

            g2d.setColor(Color.WHITE);
            g2d.drawString(j.getPseudo(), px, py - 5);
        }
    }
}
