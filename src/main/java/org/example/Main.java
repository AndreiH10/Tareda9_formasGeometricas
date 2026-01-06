package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        List<Forma> formas = new ArrayList<>();

        formas.add(new Quadrado(40));
        formas.add(new Circulo(20));
        formas.add(new Retangulo(10,20));

        for(Forma f : formas){
            System.out.println("Area: "+ f.calcularArea());
        }
    }
}
