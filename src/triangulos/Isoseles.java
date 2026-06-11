/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package triangulos;

/**
 *
 * @author Student
 */
public class Isoseles extends Triangulo{
    public Isoseles(double ladoAB,double ladoC){
        super(ladoAB,ladoAB,ladoC);
    }
    protected double calcularArea(){
        return ladoC*(Math.sqrt(4*Math.pow(ladoA,2)-Math.pow(ladoC,2))/4);
    }
    public String toString(){
        return "\nTriangulo Equilatero"+"\nLadoA"+ladoA+"\nLadoB"+ladoB+"LadoC"+ladoC+"\nPerimetro"+getPerimetro()+"\nArea"+getArea();
    }
}
