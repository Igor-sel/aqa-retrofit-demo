package org.aqa.retrofit.api;

import org.aqa.retrofit.dto.PostDto;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

import java.util.List;

public interface JsonPlaceholderApi {

    @GET("/posts")
    Call<List<PostDto>> getPosts();

    @GET("/posts")
    Call<List<PostDto>> getPostsByUser(@Query("userId") int userId);

    @GET("/posts/{id}")
    Call<PostDto> getPostById(@Path("id") int id);

    @POST("/posts")
    Call<PostDto> createPost(@Body PostDto post);

    @PUT("/posts/{id}")
    Call<PostDto> updatePost(@Path("id") int id, @Body PostDto post);

    @DELETE("/posts/{id}")
    Call<Void> deletePost(@Path("id") int id);
}