package ar.edu.unahur.obj2.command.decorados;

public abstract class Decorator implements IDecorable {

    private IDecorable decorado;

    public Decorator(IDecorable decorado) {
        this.decorado = decorado;
    }

    @Override
    public String display() {
        return decorado.display() + "-" + doDisplay();
    }

    protected abstract String doDisplay();

    @Override
    public Double precio() {
       return decorado.precio() + this.precioExtra();
    }

    protected abstract Double precioExtra();
    
       
}
