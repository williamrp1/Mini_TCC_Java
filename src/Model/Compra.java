/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author LABINFO
 */
public class Compra {

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return the cod_cli
     */
    public int getCod_cli() {
        return cod_cli;
    }

    /**
     * @param cod_cli the cod_cli to set
     */
    public void setCod_cli(int cod_cli) {
        this.cod_cli = cod_cli;
    }

    /**
     * @return the data_comp
     */
    public int getData_comp() {
        return data_comp;
    }

    /**
     * @param data_comp the data_comp to set
     */
    public void setData_comp(int data_comp) {
        this.data_comp = data_comp;
    }

    /**
     * @return the hora_comp
     */
    public int getHora_comp() {
        return hora_comp;
    }

    /**
     * @param hora_comp the hora_comp to set
     */
    public void setHora_comp(int hora_comp) {
        this.hora_comp = hora_comp;
    }

    private int id;
    private int cod_cli;
    private int data_comp;
    private int hora_comp;
}
