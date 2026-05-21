import java.io.*;
import java.util.ArrayList;

public class SistemPenyimpanan {

    private static final String NAMA_FILE = "savegame_rpg.dat";

    public static void simpanGame(ArrayList<Musuh2> dataMonster) {

        try {

            FileOutputStream fileOut = new FileOutputStream(NAMA_FILE);

            ObjectOutputStream objectOut = new ObjectOutputStream(fileOut);

            objectOut.writeObject(dataMonster);

            objectOut.close();
            fileOut.close();

            System.out.println("[SISTEM] Progress permainan berhasil disimpan!");

        } catch (IOException e) {

            System.out.println("[ERROR] Gagal menyimpan game: " + e.getMessage());
        }
    }

    public static ArrayList<Musuh2> loadGame() {
        ArrayList<Musuh2> dataTermuat = new ArrayList<>();

        try {
            FileInputStream fileIn = new FileInputStream(NAMA_FILE);
            ObjectInputStream objectIn = new ObjectInputStream(fileIn);

            dataTermuat = (ArrayList<Musuh2>) objectIn.readObject();

            objectIn.close();
            fileIn.close();
            System.out.println("[SISTEM] Progress permainan berhasil dimuat!");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("[SISTEM] Tidak ada save data. Memulai game baru: ");
        }

        return dataTermuat;
    }
}