import java.util.Scanner;

public class ArenaPertarungan2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Musuh2[] gelombangMonster = new Musuh2[4];

        gelombangMonster[0] = new Slime2();
        gelombangMonster[1] = new Naga2();
        gelombangMonster[2] = new Slime2();
        gelombangMonster[3] = new Zombie2();

        System.out.println("=====================================");
        System.out.println("ARENA RPG: GELOMBANG MONSTER");
        System.out.println("=====================================\n");

        System.out.println("AWAS! Sekelompok monster menghadang Anda!");

        boolean isBermain = true;

        while (isBermain) {

            System.out.println("\n--- STATUS MONSTER ---");

            for (int i = 0; i < gelombangMonster.length; i++) {
                if (gelombangMonster[i].healthPoint > 0) {
                    System.out.println((i + 1) + ". "
                            + gelombangMonster[i].namaMusuh
                            + " (HP: "
                            + gelombangMonster[i].healthPoint + ")");
                } else {
                    System.out.println((i + 1) + ". "
                            + gelombangMonster[i].namaMusuh
                            + " [TEWAS]");
                }
            }

            System.out.println("5. Kabur dari pertarungan");
            System.out.print("\nPilih target (1-4) atau 5 untuk kabur: ");

            try {

                int pilihanTarget = Integer.parseInt(input.nextLine());

                if (pilihanTarget == 5) {
                    System.out.println("Anda lari dari arena...");
                    break;
                }

                if (pilihanTarget < 1 || pilihanTarget > 4) {
                    throw new Exception("Pilihan tidak valid!");
                }

                int indeksMonster = pilihanTarget - 1;

                if (gelombangMonster[indeksMonster].healthPoint <= 0) {
                    throw new TargetMatiException(
                            "Tindakan Ilegal: Tidak bisa menyerang monster yang sudah mati!");
                }

                System.out.print("Masukkan kekuatan serangan Anda (10-100): ");
                int power = Integer.parseInt(input.nextLine());

                if (power < 10 || power > 100) {
                    throw new SeranganTidakValidException(
                            "Kekuatan serangan harus antara 10 dan 100!");
                }

                System.out.println("\n>>> HASIL SERANGAN ANDA <<<");
                gelombangMonster[indeksMonster].terimaDamage(power);

                if (gelombangMonster[indeksMonster].healthPoint == 0) {
                    System.out.println(
                            gelombangMonster[indeksMonster].namaMusuh + " telah dikalahkan!");

                    if (gelombangMonster[indeksMonster] instanceof BisaLoot) {
                        BisaLoot monsterLoot = (BisaLoot) gelombangMonster[indeksMonster];
                        monsterLoot.jatuhkanItem();
                    }
                }

                System.out.println("\n<<< MONSTER MEMBALAS >>>");

                for (int i = 0; i < gelombangMonster.length; i++) {

                    if (gelombangMonster[i].healthPoint > 0) {

                        Musuh2 monsterAktif = gelombangMonster[i];
                        monsterAktif.suaraKhas();

                        if (monsterAktif instanceof BisaTerbang) {
                            System.out.println("[PERINGATAN! SERANGAN UDARA]");
                            BisaTerbang monsterTerbang = (BisaTerbang) monsterAktif;
                            monsterTerbang.lepasLandas();
                            monsterTerbang.seranganUdara();
                        } else {
                            monsterAktif.serangPemain();
                        }
                    }
                }

            } 

            catch (TargetMatiException e) {
                System.out.println("ERROR: " + e.getMessage());
                System.out.println("Tekan ENTER untuk lanjut...");
                input.nextLine();
            }

            catch (SeranganTidakValidException e) {
                System.out.println("KESALAHAN GAME: " + e.getMessage());
                System.out.println("Tekan ENTER untuk lanjut...");
                input.nextLine();
            }
        
            catch (NumberFormatException e) {
                System.out.println("INPUT HARUS ANGKA!");
                System.out.println("Tekan ENTER untuk lanjut...");
                input.nextLine();
            } 
        
            catch (Exception e) {
                System.out.println("ERROR UMUM: " + e.getMessage());
                System.out.println("Tekan ENTER untuk lanjut...");
                input.nextLine();
            } 
        
            finally {
                System.out.println("[SISTEM] Giliran selesai diproses.\n");
            }
        }

        boolean semuaMati = true;
        for (int i = 0; i < gelombangMonster.length; i++) {
            if (gelombangMonster[i].healthPoint > 0) {
                semuaMati = false;
                break;
            }
        }

        if (semuaMati) {
            System.out.println("\nSELAMAT! Anda telah menyapu bersih semua monster!");
        }

        input.close();
        System.out.println("\nPermainan Berakhir.");
    }
}