package awesomecucumber.customtypes;

import awesomecucumber.domainobjects.Product;
import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;

import java.util.Map;

public class CustomParameterTypes {
    @ParameterType(".*")
    public Product product(String name){
        return new Product(name.replace("\"", ""));
    }

}

