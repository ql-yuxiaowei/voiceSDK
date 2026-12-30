package io.agora.api.example.common;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import org.json.JSONObject;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class VoiceApiService {
    private static final String TAG = "VoiceApiService";
    private static final String BASE_URL = "https://qinglanst.com/prod-api";
    private static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    
    private OkHttpClient okHttpClient;
    private Handler mainHandler;
    
    public interface VoiceApiCallback {
        void onSuccess(String responseBody);
        void onFailure(String errorMessage);
    }
    
    private static VoiceApiService instance;
    
    private VoiceApiService() {
        okHttpClient = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build();
        mainHandler = new Handler(Looper.getMainLooper());
    }
    
    public static synchronized VoiceApiService getInstance() {
        if (instance == null) {
            instance = new VoiceApiService();
        }
        return instance;
    }
    
    public void startVoiceCall(String authorization, String uid, String eqtTypeId, VoiceApiCallback callback) {
        try {
            Log.e(TAG, "startVoiceCall 开始: " + BASE_URL);
            JSONObject jsonBody = new JSONObject();
            jsonBody.put("uid", uid);
            jsonBody.put("eqtTypeId", eqtTypeId);
            
            RequestBody body = RequestBody.create(jsonBody.toString(), JSON);
            Request request = new Request.Builder()
                    .url(BASE_URL + "/push/startVoice")
                    .addHeader("Authorization", "Bearer " + authorization)
                    .addHeader("Content-Type", "application/json")
                    .post(body)
                    .build();
            
            okHttpClient.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    Log.e(TAG, "startVoiceCall 失败: " + e.getMessage());
                    mainHandler.post(() -> callback.onFailure(e.getMessage()));
                }
                
                @Override
                public void onResponse(Call call, Response response) throws IOException {
                    String responseBody = response.body() != null ? response.body().string() : "";
                    if (response.isSuccessful()) {
                        Log.i(TAG, "startVoiceCall 成功: " + responseBody);
                        mainHandler.post(() -> callback.onSuccess(responseBody));
                    } else {
                        Log.e(TAG, "startVoiceCall 失败: " + response.code());
                        mainHandler.post(() -> callback.onFailure("HTTP " + response.code() + ": " + responseBody));
                    }
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "startVoiceCall 异常: " + e.getMessage());
            callback.onFailure(e.getMessage());
        }
    }
    
    public void stopVoiceCall(String authorization, String uid, String eqtTypeId, String lisenseKey, VoiceApiCallback callback) {
        try {
            JSONObject jsonBody = new JSONObject();
            jsonBody.put("uid", uid);
            jsonBody.put("eqtTypeId", eqtTypeId);
            jsonBody.put("lisenseKey", lisenseKey);
            
            RequestBody body = RequestBody.create(jsonBody.toString(), JSON);
            Request request = new Request.Builder()
                    .url(BASE_URL + "/push/stopVoice")
                    .addHeader("Authorization", "Bearer " + authorization)
                    .addHeader("Content-Type", "application/json")
                    .post(body)
                    .build();
            
            okHttpClient.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    Log.e(TAG, "stopVoiceCall 失败: " + e.getMessage());
                    mainHandler.post(() -> callback.onFailure(e.getMessage()));
                }
                
                @Override
                public void onResponse(Call call, Response response) throws IOException {
                    String responseBody = response.body() != null ? response.body().string() : "";
                    if (response.isSuccessful()) {
                        Log.i(TAG, "stopVoiceCall 成功: " + responseBody);
                        mainHandler.post(() -> callback.onSuccess(responseBody));
                    } else {
                        Log.e(TAG, "stopVoiceCall 失败: " + response.code());
                        mainHandler.post(() -> callback.onFailure("HTTP " + response.code() + ": " + responseBody));
                    }
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "stopVoiceCall 异常: " + e.getMessage());
            callback.onFailure(e.getMessage());
        }
    }
}
