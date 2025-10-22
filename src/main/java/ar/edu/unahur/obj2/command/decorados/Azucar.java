package ar.edu.unahur.obj2.command.decorados;

public class Azucar  extends Decorator{

    private Double precio;

    @Override
    protected String doDisplay() {
       return "Azucar";
    }

    @Override
    protected Double precioExtra() {
        return precio;
    }

    public Azucar(Double precio, IDecorable decorado) {
        super(decorado);
        this.precio = precio;
    }

    
}
