package com.example.modc.network

import com.example.modc.models.ApiResponse
import com.example.modc.models.LoginRequest
import com.example.modc.models.LoginResponse
import com.example.modc.models.RegisterRequest
import com.example.modc.models.SaveCouponRequest
import com.example.modc.models.CouponsResponse
import com.example.modc.models.CouponByBrandResponse

import retrofit2.Call

import retrofit2.http.GET
import retrofit2.http.Query

import retrofit2.http.DELETE
import retrofit2.http.Path

import retrofit2.http.Body
import retrofit2.http.POST

interface CouponApi {

    @POST("api/auth/login")
    fun login(
        @Body request: LoginRequest
    ): Call<LoginResponse>


    @POST("api/auth/register")
    fun register(
        @Body request: RegisterRequest
    ): Call<ApiResponse>


    @POST("api/coupons/save")
    fun saveCoupon(
        @Body request: SaveCouponRequest
    ): Call<ApiResponse>


    @GET("api/coupons/myCoupons")
    fun getMyCoupons(
        @Query("userId")
        userId: String
    ): Call<CouponsResponse>


    @GET("api/coupons/byBrand")
    fun getCouponByBrand(

        @Query("userId")
        userId: String,

        @Query("brand")
        brand: String

    ): Call<CouponByBrandResponse>


    @DELETE("api/coupons/delete/{id}")
    fun deleteCoupon(
        @Path("id")
        id: String
    ): Call<ApiResponse>

}