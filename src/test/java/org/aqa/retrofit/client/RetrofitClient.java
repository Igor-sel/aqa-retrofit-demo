package org.aqa.retrofit.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.aqa.retrofit.api.JsonPlaceholderApi;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

public final class RetrofitClient {

    private static final RetrofitClient INSTANCE = new RetrofitClient();
    private final JsonPlaceholderApi api;

    private RetrofitClient() {
        String baseUrl = loadBaseUrl();

        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BASIC);

        OkHttpClient httpClient = new OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .build();

        Retrofit retrofit = new Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(httpClient)
            .addConverterFactory(JacksonConverterFactory.create(new ObjectMapper()))
            .build();

        this.api = retrofit.create(JsonPlaceholderApi.class);
    }

    public static RetrofitClient getInstance() {
        return INSTANCE;
    }

    public JsonPlaceholderApi api() {
        return api;
    }

    private static String loadBaseUrl() {
        try (InputStream is = RetrofitClient.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (is == null) {
                throw new RuntimeException("config.properties not found in test resources");
            }
            Properties props = new Properties();
            props.load(is);
            String url = props.getProperty("api.base.url");
            if (url == null || url.isBlank()) {
                throw new RuntimeException("api.base.url is not set in config.properties");
            }
            return url;
        } catch (IOException e) {
            throw new RuntimeException("Failed to read config.properties", e);
        }
    }
}