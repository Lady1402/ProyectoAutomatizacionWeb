package com.co.choucair.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.datatable.DataTable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class DataCheckout {

    String firstname;
    String lastname;
    String codepost;

    public static List<DataCheckout> setData(DataTable table){
        List<DataCheckout> data = new ArrayList<>();
        List<Map<String, String>> mapList = table.asMaps();
        for (Map<String, String> map : mapList) {
            data.add(new ObjectMapper().convertValue(map, DataCheckout.class));
        }
        return data;
    }

    public String getFirstname(){return firstname ; }
    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname(){return lastname; }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getCodepost(){return codepost; }
    public void setCodepost(String codepost){
        this.codepost = codepost;
    }
}
