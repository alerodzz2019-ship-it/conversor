/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myapp.conversor.com;

/**
 *
 * @author alejandrorodriguez
 */
public class ConversorTemperatura {
    

    public double convertir(double temperatura, String tipo) {

        if (tipo == null) return 0;

        switch (tipo) {

            case "CF": // Celsius a Fahrenheit
                return (temperatura * 9/5) + 32;

            case "FC": // Fahrenheit a Celsius
                return (temperatura - 32) * 5/9;

            case "CK": // Celsius a Kelvin
                return temperatura + 273.15;

            case "KC": // Kelvin a Celsius
                return temperatura - 273.15;

            default:
                return 0;
        }
    }
}