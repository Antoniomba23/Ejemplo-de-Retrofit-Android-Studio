package com.antonio.ejemploconRetrofit;

import com.google.gson.annotations.SerializedName;

public class Comida {
    @SerializedName("idMeal")
    public String id;

    @SerializedName("strMeal")
    public String nombre;

    @SerializedName("strMealThumb")
    public String imagen;
}
