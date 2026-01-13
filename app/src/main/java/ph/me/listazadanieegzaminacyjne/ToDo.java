package ph.me.listazadanieegzaminacyjne;

public class ToDo {
    private String nazwa;
    private boolean wykonane;
    private byte priorytet;

    public ToDo(String nazwa, byte priorytet) {
        this.nazwa = nazwa;
        this.priorytet = priorytet;
        wykonane = false;
    }

    public String getNazwa() {
        return nazwa;
    }

    public byte getPriorytet() {
        return priorytet;
    }

    public boolean isWykonane() {
        return wykonane;
    }

    public void setWykonane(boolean wykonane) {
        this.wykonane = wykonane;
    }

    @Override
    public String toString() {
        return nazwa + " | priorytet: " + priorytet;
    }
}
