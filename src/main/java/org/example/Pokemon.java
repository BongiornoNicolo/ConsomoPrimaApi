package org.example;

import java.util.List;

public record Pokemon(int id, String name, List<Types> types) {        //il nome dell'attributo deve essere = alla chiave del json
    @Override
    public String toString(){
        return id + " "+name+" " +types.toString();
    }


}
