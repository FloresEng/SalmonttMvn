package com.salmonttmvn.model;

/**
* Clase que representa los distintos tipo de salmón, su peso disponible, el centro de producción y
* el lugar de origen. Es usado por GestorDatos para almacenar la información.
*/
public class Salmones {

    private String tipoSalmon;
    private int kg;
    private String criadero;
    private String provincia;

/**
 * Constructor de objeto salmones con atributos inicializados.
 * @param tipoSalmon indica nombre del salmón.
 * @param kg indica cantidad disponible de un salmón en específico.
 * @param criadero indica el centro de cultivo del salmón.
 * @param provincia indica lugar de procedencia.
 */

    public Salmones(String tipoSalmon, int kg, String criadero, String provincia) {
        setTipoSalmon(tipoSalmon);
        setKg(kg);
        setCriadero(criadero);
        setProvincia(provincia);
    }
    //getters
    public String getTipoSalmon() {
        return tipoSalmon;
    }

    public int getKg() {
        return kg;
    }

    public String getCriadero() {
        return criadero;
    }

    public String getProvincia() {
        return provincia;
    }

    //setters con validaciones
    public void setTipoSalmon(String tipoSalmon) {
        if (tipoSalmon == null || tipoSalmon.trim().isEmpty()){
            throw new IllegalArgumentException("Tipo de Salmon no puede estar vacio");
        }
        this.tipoSalmon = tipoSalmon;
    }

    public void setKg(int kg) {
        if (kg <= 0){
            throw new IllegalArgumentException("Peso debe ser un numero entero positivo");
        }
        this.kg = kg;
    }

    public void setCriadero(String criadero) {
        if (criadero == null || criadero.trim().isEmpty()){
            throw new IllegalArgumentException("Debe especificar centro de cultivo");
        }
        this.criadero = criadero;
    }

    public void setProvincia(String provincia) {
        if (provincia == null || provincia.trim().isEmpty()){
            throw new IllegalArgumentException("Debe indicar lugar de procedencia");
        }
        this.provincia = provincia;
    }

    //toString para imprimar correctamente los valores

    @Override
    public String toString() {
        return
                "Nombre de Salmon: " + tipoSalmon +
                ". Cantidad disponible: " + kg +" Kg"+
                ". Centro de cultivo: " + criadero +
                ". Provincia de origen: " + provincia;
    }
}
