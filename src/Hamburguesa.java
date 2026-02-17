public class Hamburguesa {
    // estos dos pueden ser un enum por tipo de carne o tipo de pan pero de forma rapida se hace asi
    private String pan;
    private String carne;
    // estos ingrediente van a ser opcionales entonces con boolean
    private boolean queso;
    private boolean lechuga;
    private boolean tomate;
    private boolean cebolla;
    private boolean tocineta;
    private boolean salsaEspecial;
    private boolean dobleCarne;
    private boolean pepinillos;

    public Hamburguesa() {
    }

    public Hamburguesa(String pan, String carne, boolean queso,
                       boolean lechuga, boolean tomate, boolean cebolla,
                       boolean tocineta, boolean salsaEspecial, boolean dobleCarne,
                       boolean pepinillos) {
        this.pan = pan;
        this.carne = carne;
        this.queso = queso;
        this.lechuga = lechuga;
        this.tomate = tomate;
        this.cebolla = cebolla;
        this.tocineta = tocineta;
        this.salsaEspecial = salsaEspecial;
        this.dobleCarne = dobleCarne;
        this.pepinillos = pepinillos;
    }

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public String getCarne() {
        return carne;
    }

    public void setCarne(String carne) {
        this.carne = carne;
    }

    public boolean isQueso() {
        return queso;
    }

    public void setQueso(boolean queso) {
        this.queso = queso;
    }

    public boolean isLechuga() {
        return lechuga;
    }

    public void setLechuga(boolean lechuga) {
        this.lechuga = lechuga;
    }

    public boolean isTomate() {
        return tomate;
    }

    public void setTomate(boolean tomate) {
        this.tomate = tomate;
    }

    public boolean isCebolla() {
        return cebolla;
    }

    public void setCebolla(boolean cebolla) {
        this.cebolla = cebolla;
    }

    public boolean isTocineta() {
        return tocineta;
    }

    public void setTocineta(boolean tocineta) {
        this.tocineta = tocineta;
    }

    public boolean isSalsaEspecial() {
        return salsaEspecial;
    }

    public void setSalsaEspecial(boolean salsaEspecial) {
        this.salsaEspecial = salsaEspecial;
    }

    public boolean isDobleCarne() {
        return dobleCarne;
    }

    public void setDobleCarne(boolean dobleCarne) {
        this.dobleCarne = dobleCarne;
    }

    public boolean isPepinillos() {
        return pepinillos;
    }

    public void setPepinillos(boolean pepinillos) {
        this.pepinillos = pepinillos;
    }
}
