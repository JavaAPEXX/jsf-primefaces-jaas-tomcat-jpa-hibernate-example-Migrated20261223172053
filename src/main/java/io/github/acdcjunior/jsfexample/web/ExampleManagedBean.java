package io.github.acdcjunior.jsfexample.web;

import java.io.Serializable;
import jakarta.inject.Named;
import jakarta.faces.view.ViewScoped;
@Named
@ViewScoped
public class ExampleManagedBean implements Serializable {

    private int actionCounter = 0;

    private String exampleProperty = "Property Value";

    public String getExampleProperty() {
        return exampleProperty;
    }

    public void exampleAction() {
        this.exampleProperty += "######" + actionCounter++;
    }

}