package com.example.praktik.modul8;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

    @GET("api/data")
    Call<ApiResponse> getData();

    @POST("api/data")
    Call<ApiResponse> sendData(@Body PostRequest request);
}
