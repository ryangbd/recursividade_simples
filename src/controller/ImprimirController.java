package controller;

public class ImprimirController {

    public ImprimirController() {
    }

    public void imprimir(int numero) {

        if (numero >= 10) {
            return;
        }

        System.out.println(numero);
        imprimir(++numero);
    }
}