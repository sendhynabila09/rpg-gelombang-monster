import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;

public class ArenaPertarungan2Dinamis {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Musuh2> gelombangMonster = new ArrayList<>();

        gelombangMonster.add(new Slime2());
        gelombangMonster.add(new Naga2());
        gelombangMonster.add(new Slime2());
        gelombangMonster.add(new Zombie2());

        System.out.println("=====================================");
        System.out.println("ARENA RPG: GELOMBANG MONSTER");
        System.out.println("=====================================\n");

        boolean isBermain = true;

        while (isBermain && !gelombangMonster.isEmpty()) {

            System.out.println("\n--- STATUS MONSTER ---");

            for (int i = 0; i < gelombangMonster.size(); i++) {

                Musuh2 m = gelombangMonster.get(i);

                System.out.println(
                        (i + 1)
                                + ". "
                                + m.namaMusuh
                                + " (HP: "
                                + m.healthPoint
                                + ")");
            }

            System.out.println("..................................");
            System.out.println("8. SAVE GAME");
            System.out.println("9. LOAD GAME");
            System.out.println("0. Kabur");

            System.out.print(
                    "\nPilih target monster: ");

            try {

                int pilihanTarget = input.nextInt();

                if (pilihanTarget == 0) {

                    System.out.println(
                            "Anda lari terbirit-birit...");

                    isBermain = false;
                    continue;
                }

                else if (pilihanTarget == 8) {

                    try (ObjectOutputStream oos =
                                 new ObjectOutputStream(
                                         new FileOutputStream(
                                                 "savegame_rpg.dat"))) {

                        oos.writeObject(gelombangMonster);

                        System.out.println(
                                ">>> SAVE BERHASIL <<<");

                    } catch (IOException e) {

                        System.out.println(
                                ">>> SAVE GAGAL <<<");
                    }

                    continue;
                }

                else if (pilihanTarget == 9) {

                    try (ObjectInputStream ois =
                                 new ObjectInputStream(
                                         new FileInputStream(
                                                 "savegame_rpg.dat"))) {

                        gelombangMonster =
                                (ArrayList<Musuh2>) ois.readObject();

                        System.out.println(
                                ">>> LOAD BERHASIL <<<");

                    } catch (FileNotFoundException e) {

                        System.out.println(
                                ">>> FILE SAVE TIDAK ADA <<<");

                    } catch (IOException | ClassNotFoundException e) {

                        System.out.println(
                                ">>> LOAD GAGAL <<<");
                    }

                    continue;
                }

                if (pilihanTarget < 1
                        || pilihanTarget > gelombangMonster.size()) {

                    System.out.println(
                            "Pilihan tidak valid!");

                    continue;
                }

                int indeksMonster = pilihanTarget - 1;

                Musuh2 target =
                        gelombangMonster.get(indeksMonster);

                System.out.print(
                        "Masukkan kekuatan serangan: ");

                int power = input.nextInt();

                System.out.println(
                        "\n>>> HASIL SERANGAN <<<");

                try {

                    target.terimaDamage(power);

                    if (target.healthPoint <= 0) {

                        System.out.println(
                                target.namaMusuh
                                        + " hancur!");

                        if (target instanceof BisaLoot) {

                            BisaLoot loot =
                                    (BisaLoot) target;

                            loot.jatuhkanItem();
                        }

                        gelombangMonster.remove(indeksMonster);
                    }

                } catch (Exception e) {

                    System.out.println(
                            "Input salah!");

                    input.nextLine();
                }

                System.out.println(
                        "\n<<< MONSTER MENYERANG >>>");

                for (int i = 0;
                     i < gelombangMonster.size();
                     i++) {

                    Musuh2 monsterAktif =
                            gelombangMonster.get(i);

                    if (monsterAktif.healthPoint > 0) {

                        monsterAktif.suaraKhas();

                        if (monsterAktif instanceof BisaTerbang) {

                            BisaTerbang monsterTerbang =
                                    (BisaTerbang) monsterAktif;

                            monsterTerbang.lepasLandas();

                            monsterTerbang.seranganUdara();

                        } else {

                            monsterAktif.serangPemain();
                        }
                    }
                }

            } catch (Exception e) {

                System.out.println(
                        "ERROR: " + e.getMessage());

                input.nextLine();

            } finally {

                System.out.println(
                        "[TURN SELESAI]\n");
            }
        }

        System.out.println(
                "\nGAME OVER");

        input.close();
    }
}