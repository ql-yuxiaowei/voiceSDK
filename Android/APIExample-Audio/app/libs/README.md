# Voice SDK

语音通话 SDK，封装了语音通话相关的 API 接口。

## 功能特性

- ✅ 开始语音通话
- ✅ 停止语音通话
- ✅ 自动处理业务错误码
- ✅ 线程安全回调

## 集成方式

### 方式一：模块依赖

在 `settings.gradle` 中添加：

```groovy
include ':voice-sdk'
```

在 `app/build.gradle` 中添加依赖：

```groovy
dependencies {
    implementation project(':voice-sdk')
}
```

### 方式二：AAR 文件集成

1. 构建 AAR 文件：
```bash
./gradlew :voice-sdk:assembleRelease
```

2. AAR 文件位置：
```
voice-sdk/build/outputs/aar/voice-sdk-release.aar
```

3. 将 AAR 文件复制到项目的 `libs` 目录，并在 `build.gradle` 中添加：
```groovy
dependencies {
    implementation files('libs/voice-sdk-release.aar')
}
```

## 使用方法

### 1. 初始化

```java
// 设置服务器地址
VoiceApiService.getInstance().setBaseUrl("https://your-server.com/api");
```

### 2. 开始语音通话

```java
VoiceApiService.getInstance().startVoiceCall(
    authorization,  // 授权令牌
    uid,            // 用户ID
    eqtTypeId,      // 设备类型ID
    new VoiceCallback() {
        @Override
        public void onSuccess(String responseBody) {
            // 解析响应获取 appId, token, lisenseKey
            JSONObject json = new JSONObject(responseBody);
            String appId = json.getString("appId");
            String token = json.getString("token");
            String lisenseKey = json.getString("lisenseKey");
        }
        
        @Override
        public void onFailure(int errorCode, String errorMessage) {
            // 处理错误
        }
    }
);
```

### 3. 停止语音通话

```java
VoiceApiService.getInstance().stopVoiceCall(
    authorization,  // 授权令牌
    uid,            // 用户ID
    eqtTypeId,      // 设备类型ID
    lisenseKey,     // 许可证密钥
    new VoiceCallback() {
        @Override
        public void onSuccess(String responseBody) {
            // 通话已停止
        }
        
        @Override
        public void onFailure(int errorCode, String errorMessage) {
            // 处理错误
        }
    }
);
```

## 错误码说明

| 错误码 | 说明 |
|--------|------|
| -1 | 网络请求失败 |
| -2 | 响应解析失败 |
| -3 | 请求异常 |
| 200 | 成功 |
| 其他 | 业务错误码 |

## 混淆配置

SDK 已内置混淆配置，无需额外配置。如需自定义，请参考 `proguard-rules.pro`。

## 版本历史

### v1.0.0
- 初始版本
- 支持开始/停止语音通话
- 自动处理业务错误码
