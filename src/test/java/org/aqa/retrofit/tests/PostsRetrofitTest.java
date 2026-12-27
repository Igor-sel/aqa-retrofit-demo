package org.aqa.retrofit.tests;

import org.aqa.retrofit.api.JsonPlaceholderApi;
import org.aqa.retrofit.client.RetrofitClient;
import org.aqa.retrofit.dto.PostDto;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class PostsRetrofitTest {

    private JsonPlaceholderApi api;

    @BeforeClass
    public void setUp() {
        api = RetrofitClient.getInstance().api();
    }

    @Test(description = "GET /posts — список постов")
    public void shouldGetAllPosts() throws IOException {
        Response<List<PostDto>> response = api.getPosts().execute();

        assertThat(response.isSuccessful()).isTrue();
        assertThat(response.code()).isEqualTo(200);
        assertThat(response.body())
            .isNotNull()
            .isNotEmpty()
            .hasSize(100);
    }

    @Test(description = "GET /posts/{id} — пост по ID")
    public void shouldGetPostById() throws IOException {
        Response<PostDto> response = api.getPostById(1).execute();

        assertThat(response.isSuccessful()).isTrue();
        PostDto post = response.body();
        assertThat(post).isNotNull();
        assertThat(post.id()).isEqualTo(1);
        assertThat(post.title()).isNotBlank();
    }

    @Test(description = "POST /posts — создание поста")
    public void shouldCreatePost() throws IOException {
        PostDto request = new PostDto(10, "Retrofit Post", "Created via Retrofit + TestNG");

        Response<PostDto> response = api.createPost(request).execute();

        assertThat(response.isSuccessful()).isTrue();
        assertThat(response.code()).isEqualTo(201);
        PostDto created = response.body();
        assertThat(created).isNotNull();
        assertThat(created.id()).isNotNull().isPositive();
        assertThat(created.title()).isEqualTo(request.title());
        assertThat(created.body()).isEqualTo(request.body());
        assertThat(created.userId()).isEqualTo(request.userId());
    }

    @Test(description = "PUT /posts/{id} — обновление поста")
    public void shouldUpdatePost() throws IOException {
        PostDto update = new PostDto(1, "Updated Title", "Updated Body");

        Response<PostDto> response = api.updatePost(1, update).execute();

        assertThat(response.isSuccessful()).isTrue();
        assertThat(response.code()).isEqualTo(200);
        assertThat(response.body()).isNotNull();
        assertThat(response.body().title()).isEqualTo("Updated Title");
        assertThat(response.body().body()).isEqualTo("Updated Body");
    }

    @Test(description = "DELETE /posts/{id} — удаление поста")
    public void shouldDeletePost() throws IOException {
        Response<Void> response = api.deletePost(1).execute();

        assertThat(response.isSuccessful()).isTrue();
        assertThat(response.code()).isEqualTo(200);
    }

    @DataProvider(name = "userIds")
    public Object[][] userIds() {
        return new Object[][] {
            {1}, {2}, {3}
        };
    }

    @Test(dataProvider = "userIds", description = "GET /posts?userId=N — фильтрация по пользователю")
    public void shouldFilterPostsByUser(int userId) throws IOException {
        Response<List<PostDto>> response = api.getPostsByUser(userId).execute();

        assertThat(response.isSuccessful()).isTrue();
        assertThat(response.body())
            .isNotEmpty()
            .allSatisfy(p -> assertThat(p.userId()).isEqualTo(userId));
    }
}
