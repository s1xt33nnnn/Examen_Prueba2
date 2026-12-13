public class Butaca {
    private int fila;
    private int numero;
    private boolean ocupada;

    public Butaca(int fila, int numero, boolean ocupada) {
        this.fila = fila;
        this.numero = numero;
        this.ocupada = ocupada;
    }

    public int getFila() {
        return fila;
    }

    public int getNumero() {
        return numero;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    @Override
    public String toString() {
        String s = "";
        if (ocupada){
            s = "ocupada";
        }else {
            s = "libre";
        }

        return "F" + fila + "-N" + numero + "("+ s +")";
    }
}
