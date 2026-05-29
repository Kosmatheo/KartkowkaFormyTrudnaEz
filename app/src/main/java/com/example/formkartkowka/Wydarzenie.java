package com.example.formkartkowka;

public class Wydarzenie {
    private String przedmiot;
    private String rodzaj;
    private boolean czyLiczone;
    private int waga;
    private String DataDni;
    private String DataMies;

    public Wydarzenie(String przedmiot, String rodzaj, boolean czyLiczone, int waga, String dataDni, String dataMies) {
        this.przedmiot = przedmiot;
        this.rodzaj = rodzaj;
        this.czyLiczone = czyLiczone;
        this.waga = waga;
        DataDni = dataDni;
        DataMies = dataMies;
    }

    public String getPrzedmiot() {
        return przedmiot;
    }

    public void setPrzedmiot(String przedmiot) {
        this.przedmiot = przedmiot;
    }

    public String getRodzaj() {
        return rodzaj;
    }

    public void setRodzaj(String rodzaj) {
        this.rodzaj = rodzaj;
    }

    public boolean isCzyLiczone() {
        return czyLiczone;
    }

    public void setCzyLiczone(boolean czyLiczone) {
        this.czyLiczone = czyLiczone;
    }

    public int getWaga() {
        return waga;
    }

    public void setWaga(int waga) {
        this.waga = waga;
    }

    public String getDataDni() {
        return DataDni;
    }

    public void setDataDni(String dataDni) {
        DataDni = dataDni;
    }

    public String getDataMies() {
        return DataMies;
    }

    public void setDataMies(String dataMies) {
        DataMies = dataMies;
    }

    @Override
    public String toString() {
        return "Wydarzenie{" +
                "przedmiot='" + przedmiot + '\'' +
                ", rodzaj='" + rodzaj + '\'' +
                ", czyLiczone=" + czyLiczone +
                ", waga=" + waga +
                ", DataDni='" + DataDni + '\'' +
                ", DataMies='" + DataMies + '\'' +
                '}';
    }
}
