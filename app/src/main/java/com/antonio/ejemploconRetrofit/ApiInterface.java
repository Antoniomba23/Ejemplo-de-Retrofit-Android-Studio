package com.antonio.ejemploconRetrofit;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiInterface {
    @GET("search.php")
    Call<RespuestaComida> obtenerComidasPorNombre(@Query("s") String name);
}
