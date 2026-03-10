/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kuispbo;

/**
 *
 * @author Lab Informatika
 */
public class MahasiswaBeasiswa extends Mahasiswa implements Penilaian {
    private int nilai[];
    public MahasiswaBeasiswa(int[] nilai){
        super();
        this.nilai = nilai;
    }
    public int[] getNilai() {
        return nilai;
    }
    public void setNilai(int[] nilai){
        this.nilai = nilai;
    }
    
    @Override
    public void tampilkanData(String nama){
        super.namaMahasiswa = nama;
        System.out.println("Nama mahasiswa :" + super.namaMahasiswa);
    }
    
    @Override
    public void inputNilai(int[] nilai, int data) throws InvalidInput{
        for(int i = 0; i < data; i ++){
            if(nilai[i] < 0 || nilai[i] > 100){
                throw new InvalidInput("Input nilai tidak valid : " + nilai[i]);
            } else {
                this.setNilai(nilai);
            }
        }
    }
    
    @Override
    public void hitungNilaiAkhir() {
    int nilaiAkhir = 0;
    int temp = 0;
    int[] addNilai = this.getNilai();
    for(int i = 0; i < this.getNilai().length; i ++){
        nilaiAkhir = addNilai[i];
    }
        System.out.println("Nilai akhir : " +nilaiAkhir);
    }
}
