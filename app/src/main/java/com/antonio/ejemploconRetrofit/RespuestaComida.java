package com.antonio.ejemploconRetrofit;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class RespuestaComida {
    @SerializedName("meals")
    public List<Comida> comidas;
}
