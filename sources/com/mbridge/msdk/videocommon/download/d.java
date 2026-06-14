package com.mbridge.msdk.videocommon.download;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import android.webkit.URLUtil;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static d f47075h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<String> f47076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentMap<String, Object> f47077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f47078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f47079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f47080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f47081f = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f47082g = "down_type";

    private d() {
        this.f47080e = false;
        try {
            this.f47078c = i.a();
            this.f47079d = f.a();
            this.f47076a = new CopyOnWriteArrayList<>();
            this.f47077b = new ConcurrentHashMap();
            com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
            if (gVarD != null) {
                this.f47080e = gVarD.b(1);
            }
        } catch (Throwable th) {
            q0.b("H5DownLoadManager", th.getMessage(), th);
        }
    }

    public static synchronized d a() {
        try {
            if (f47075h == null) {
                f47075h = new d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f47075h;
    }

    private String b(String str) {
        f fVar = this.f47079d;
        return fVar != null ? fVar.b(str) : str;
    }

    public String c(String str) {
        i iVar = this.f47078c;
        if (iVar != null) {
            return iVar.a(str);
        }
        return null;
    }

    public String a(String str) {
        try {
            if (Patterns.WEB_URL.matcher(str).matches() || URLUtil.isValidUrl(str)) {
                Uri uri = Uri.parse(str);
                String path = uri.getPath();
                if (TextUtils.isEmpty(path) || !TextUtils.isEmpty(uri.getQueryParameter("urlDebug"))) {
                    return str;
                }
                if (path.toLowerCase().endsWith(".zip")) {
                    return c(str);
                }
                return b(str);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return str;
    }
}
