package com.tapjoy;

import android.content.Context;
import androidx.webkit.ProxyConfig;
import com.tapjoy.TapjoyCache;
import com.tapjoy.internal.d2;
import com.tapjoy.internal.e2;
import com.vungle.ads.internal.model.AdPayload;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class TapjoyCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f53166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f53167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Vector f53168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExecutorService f53169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.f f53170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d2 f53171f;

    public TapjoyCache(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f53166a = context;
        File file = new File(context.getFilesDir(), TapjoyCacheKt.CACHE_DIRECTORY_NAME);
        this.f53167b = file;
        this.f53168c = new Vector();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f53169d = executorServiceNewSingleThreadExecutor;
        this.f53170e = kotlin.g.lazy(new oc.a() { // from class: q5.g0
            @Override // oc.a
            public final Object invoke() {
                return TapjoyCache.a(this.f81861a);
            }
        });
        this.f53171f = new d2();
        file.mkdirs();
        a();
    }

    public static /* synthetic */ void cacheUrl$default(TapjoyCache tapjoyCache, String str, String str2, long j10, oc.l lVar, int i10, Object obj) {
        String str3 = (i10 & 2) != 0 ? null : str2;
        if ((i10 & 4) != 0) {
            j10 = TapjoyCacheKt.DEFAULT_TIME_TO_LIVE;
        }
        tapjoyCache.cacheUrl(str, str3, j10, (i10 & 8) != 0 ? null : lVar);
    }

    public final TapjoyCacheData a(String str) {
        String string = ((TJKeyValueStorage) this.f53170e.getValue()).getString(str, null);
        if (string == null) {
            return null;
        }
        TapjoyCacheData tapjoyCacheDataFromJson = TapjoyCacheData.Companion.fromJson(string);
        if (tapjoyCacheDataFromJson != null && !tapjoyCacheDataFromJson.isExpired() && new File(tapjoyCacheDataFromJson.getLocalFilePath()).exists()) {
            return tapjoyCacheDataFromJson;
        }
        removeUrlCache(str);
        return null;
    }

    public final void cacheUrl(@Nullable final String str, @Nullable final String str2, final long j10, @Nullable final oc.l lVar) {
        if (str == null || str.length() == 0) {
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (this.f53168c.contains(str)) {
            TapjoyLog.d("URL is already being downloaded: " + str);
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        if (a(str) == null) {
            this.f53168c.add(str);
            this.f53169d.submit(new Runnable() { // from class: q5.i0
                @Override // java.lang.Runnable
                public final void run() {
                    TapjoyCache.a(this.f81865a, str, lVar, j10, str2);
                }
            });
            return;
        }
        TapjoyLog.d("URL is already cached and valid: " + str);
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }

    public final void cacheUrlGroup(@Nullable final JSONArray jSONArray, @NotNull final TJTaskHandler<Boolean> tapjoyCacheListener) {
        Intrinsics.checkNotNullParameter(tapjoyCacheListener, "tapjoyCacheListener");
        if (jSONArray == null || jSONArray.length() == 0) {
            tapjoyCacheListener.onComplete(Boolean.FALSE);
        } else {
            this.f53169d.submit(new Runnable() { // from class: q5.h0
                @Override // java.lang.Runnable
                public final void run() {
                    TapjoyCache.a(jSONArray, this, tapjoyCacheListener);
                }
            });
        }
    }

    @NotNull
    public final String cachedAssetsToJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map<String, ?> all = ((TJKeyValueStorage) this.f53170e.getValue()).getAll();
        if (all != null) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                TapjoyCacheData tapjoyCacheDataFromJson = TapjoyCacheData.Companion.fromJson(String.valueOf(value));
                if (tapjoyCacheDataFromJson != null && !tapjoyCacheDataFromJson.isExpired() && new File(tapjoyCacheDataFromJson.getLocalFilePath()).exists()) {
                    jSONObject.put(key, new JSONObject(String.valueOf(value)));
                }
            }
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void clearUrlCache() {
        TapjoyLog.d("Cleaning Tapjoy cache!");
        a(this.f53167b);
        if (this.f53167b.mkdirs()) {
            TapjoyLog.d("Created new cache directory at: " + this.f53167b.getPath());
        }
        ((TJKeyValueStorage) this.f53170e.getValue()).reset();
    }

    @Nullable
    public final TapjoyCacheData getCachedDataForURL(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return a(url);
    }

    @Nullable
    public final String getPathOfCachedURL(@NotNull String url) {
        String localFilePath;
        Intrinsics.checkNotNullParameter(url, "url");
        TapjoyLog.d("getPathOfCachedURL -- key: " + url);
        TapjoyCacheData tapjoyCacheDataA = a(url);
        if (tapjoyCacheDataA == null || (localFilePath = tapjoyCacheDataA.getLocalFilePath()) == null) {
            return null;
        }
        return AdPayload.FILE_SCHEME + localFilePath;
    }

    public final boolean removeUrlCache(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() == 0 || !((TJKeyValueStorage) this.f53170e.getValue()).contains(url)) {
            return false;
        }
        String string = ((TJKeyValueStorage) this.f53170e.getValue()).getString(url, "");
        if (string != null && string.length() != 0) {
            a(new File(string));
        }
        ((TJKeyValueStorage) this.f53170e.getValue()).remove(url);
        TapjoyLog.d("removeUrlCache -- key: " + url);
        return true;
    }

    public final void a() {
        String localFilePath;
        Map<String, ?> all = ((TJKeyValueStorage) this.f53170e.getValue()).getAll();
        if (all != null) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                TapjoyCacheData tapjoyCacheDataFromJson = TapjoyCacheData.Companion.fromJson(String.valueOf(entry.getValue()));
                File file = (tapjoyCacheDataFromJson == null || (localFilePath = tapjoyCacheDataFromJson.getLocalFilePath()) == null) ? null : new File(localFilePath);
                if (tapjoyCacheDataFromJson == null || file == null || !file.exists() || tapjoyCacheDataFromJson.isExpired() || !kotlin.text.j.startsWith$default(key, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
                    if (file != null) {
                        file.delete();
                    }
                    ((TJKeyValueStorage) this.f53170e.getValue()).remove(key);
                    TapjoyLog.d("Removed invalid or expired cache entry for key: " + key);
                }
            }
        }
    }

    public static final TJKeyValueStorage a(TapjoyCache tapjoyCache) {
        return new TJKeyValueStorage(tapjoyCache.f53166a, TapjoyCacheKt.PREF_TAPJOY_CACHE);
    }

    public static final void a(JSONArray jSONArray, TapjoyCache tapjoyCache, TJTaskHandler tJTaskHandler) {
        try {
            TapjoyLog.d("Starting to cache asset group size of " + jSONArray.length());
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    cacheUrl$default(tapjoyCache, jSONObject.getString("url"), jSONObject.optString(TapjoyConstants.TJC_PLACEMENT_OFFER_ID, null), jSONObject.optLong("ttl", TapjoyCacheKt.DEFAULT_TIME_TO_LIVE), null, 8, null);
                } catch (Exception e10) {
                    TapjoyLog.w("Failed to parse asset at index " + i10 + " in group - " + e10.getMessage());
                }
            }
            tJTaskHandler.onComplete(Boolean.TRUE);
        } catch (Exception e11) {
            TapjoyLog.w("Invalid JSON array string for group caching. - " + e11.getMessage());
            tJTaskHandler.onComplete(Boolean.FALSE);
        }
    }

    public static final void a(TapjoyCache tapjoyCache, String url, oc.l lVar, long j10, String str) {
        e2 e2VarA;
        File file = new File(tapjoyCache.f53167b, UUID.randomUUID() + ".txt");
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e10) {
                TapjoyLog.d("Failed to create new cache file: " + e10.getMessage());
            }
        }
        try {
            try {
                TapjoyLog.d("Downloading URL to cache: " + url);
                d2 d2Var = tapjoyCache.f53171f;
                Map mapEmptyMap = kotlin.collections.o0.emptyMap();
                d2Var.getClass();
                Intrinsics.checkNotNullParameter(url, "url");
                e2VarA = d2.a(url, d2.a(mapEmptyMap), null, null, null);
            } catch (Exception e11) {
                TapjoyLog.e("Failed to cache URL: " + url + " " + e11.getMessage());
                file.delete();
                if (lVar != null) {
                    lVar.invoke(Boolean.FALSE);
                }
            }
            if (e2VarA.f53289a != 200) {
                tapjoyCache.f53168c.remove(url);
                if (lVar != null) {
                    lVar.invoke(Boolean.FALSE);
                }
                return;
            }
            String str2 = e2VarA.f53290b;
            if (str2 != null) {
                byte[] bytes = str2.getBytes(kotlin.text.c.f78271b);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        ByteStreamsKt.copyTo$default(byteArrayInputStream, fileOutputStream, 0, 2, null);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(byteArrayInputStream, null);
                    } finally {
                    }
                } finally {
                }
            }
            if (j10 == 0) {
                j10 = TapjoyCacheKt.DEFAULT_TIME_TO_LIVE;
            }
            long jCurrentTimeMillis = (j10 * ((long) 1000)) + System.currentTimeMillis();
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            ((TJKeyValueStorage) tapjoyCache.f53170e.getValue()).setValue(url, new TapjoyCacheData(url, absolutePath, jCurrentTimeMillis, str).toJson());
            TapjoyLog.d("Successfully cached URL: " + url + " with offerId: " + str);
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        } finally {
            tapjoyCache.f53168c.remove(url);
        }
    }

    public static void a(File file) {
        File[] fileArrListFiles;
        if (file == null) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                a((File) it.next());
            }
        }
        TapjoyLog.d("deleteFileOrDirectory: " + file.getAbsolutePath());
        file.delete();
    }
}
