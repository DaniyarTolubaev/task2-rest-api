package pl.vistula.edu.task2restapi.product.api.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProductRequest {

    @JsonProperty("name")
    private String name;

    @JsonProperty("price")
    private Double price;

    public ProductRequest() {
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
