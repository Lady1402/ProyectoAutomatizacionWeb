package com.co.choucair.models;

public class BuscarUsuarioModel {

    private String NombreDeUsuario;
    private String rolDeUsuario;
    private String nombreDeEmpleado;
    private String estado;

    public BuscarUsuarioModel(){
    }
        public String getNombreDeUsuario(){ return this.NombreDeUsuario; }

        public String getrolDeUsuario(){ return this.rolDeUsuario; }

        public String getnombreDeEmpleado (){ return this.nombreDeEmpleado; }

        public String getestado (){ return this.estado; }
}
