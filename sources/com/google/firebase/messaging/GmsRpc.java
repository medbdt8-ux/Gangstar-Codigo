package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import com.google.firebase.platforminfo.UserAgentPublisher;
import com.ironsource.N6;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes5.dex */
class GmsRpc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FirebaseApp f29905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Metadata f29906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rpc f29907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f29908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f29909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FirebaseInstallationsApi f29910f;

    GmsRpc(FirebaseApp firebaseApp, Metadata metadata, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi) {
        this(firebaseApp, metadata, new Rpc(firebaseApp.getApplicationContext()), provider, provider2, firebaseInstallationsApi);
    }

    private static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private Task d(Task task) {
        return task.continueWith(new androidx.media3.exoplayer.offline.a(), new Continuation() { // from class: com.google.firebase.messaging.z
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return this.f30120a.j(task2);
            }
        });
    }

    private String e() {
        try {
            return b(MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(this.f29905a.getName().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String h(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean i(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String j(Task task) {
        return h((Bundle) task.getResult(IOException.class));
    }

    private void k(String str, String str2, Bundle bundle) {
        HeartBeatInfo.HeartBeat heartBeatCode;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f29905a.getOptions().getApplicationId());
        bundle.putString("gmsv", Integer.toString(this.f29906b.d()));
        bundle.putString(N6.G, Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f29906b.a());
        bundle.putString("app_ver_name", this.f29906b.b());
        bundle.putString("firebase-app-name-hash", e());
        try {
            String token = ((InstallationTokenResult) Tasks.await(this.f29910f.getToken(false))).getToken();
            if (TextUtils.isEmpty(token)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", token);
            }
        } catch (InterruptedException e10) {
            e = e10;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e11) {
            e = e11;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(this.f29910f.getId()));
        bundle.putString("cliv", "fcm-24.1.0");
        HeartBeatInfo heartBeatInfo = (HeartBeatInfo) this.f29909e.get();
        UserAgentPublisher userAgentPublisher = (UserAgentPublisher) this.f29908d.get();
        if (heartBeatInfo == null || userAgentPublisher == null || (heartBeatCode = heartBeatInfo.getHeartBeatCode("fire-iid")) == HeartBeatInfo.HeartBeat.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(heartBeatCode.getCode()));
        bundle.putString("Firebase-Client", userAgentPublisher.getUserAgent());
    }

    private Task m(String str, String str2, Bundle bundle) {
        try {
            k(str, str2, bundle);
            return this.f29907c.send(bundle);
        } catch (InterruptedException | ExecutionException e10) {
            return Tasks.forException(e10);
        }
    }

    Task c() {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return d(m(Metadata.c(this.f29905a), ProxyConfig.MATCH_ALL_SCHEMES, bundle));
    }

    Task f() {
        return this.f29907c.getProxiedNotificationData();
    }

    Task g() {
        return d(m(Metadata.c(this.f29905a), ProxyConfig.MATCH_ALL_SCHEMES, new Bundle()));
    }

    Task l(boolean z10) {
        return this.f29907c.setRetainProxiedNotifications(z10);
    }

    Task n(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return d(m(str, "/topics/" + str2, bundle));
    }

    Task o(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return d(m(str, "/topics/" + str2, bundle));
    }

    GmsRpc(FirebaseApp firebaseApp, Metadata metadata, Rpc rpc, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi) {
        this.f29905a = firebaseApp;
        this.f29906b = metadata;
        this.f29907c = rpc;
        this.f29908d = provider;
        this.f29909e = provider2;
        this.f29910f = firebaseInstallationsApi;
    }
}
