package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.WorkRequest;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyConstants;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class u1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u1 f53435c = new u1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f53436a = new h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f53437b;

    public final synchronized void a() {
        try {
            Context context = TapjoyConnectCore.getInstance().getContext();
            this.f53437b = context;
            SharedPreferences sharedPreferences = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
            String string = this.f53437b.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0).getString("configurations", null);
            if (string != null) {
                try {
                    if (s.f53415a == null) {
                        s.f53415a = v.f53438n;
                    }
                    v vVar = new v(new StringReader(string));
                    try {
                        LinkedHashMap linkedHashMapA = vVar.a();
                        vVar.close();
                        this.f53436a.a(linkedHashMapA);
                    } catch (Throwable th) {
                        vVar.close();
                        throw th;
                    }
                } catch (Exception unused) {
                    sharedPreferences.edit().remove("configurations").apply();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void a(Long l10) {
        try {
            HashMap map = new HashMap();
            map.put("placement_request_content_retry_timeout", l10);
            map.put("placement_request_content_retry_backoff", Arrays.asList(0L, 500L, Long.valueOf(WorkRequest.MIN_BACKOFF_MILLIS), Double.valueOf(2.0d)));
            this.f53436a.a(map);
            StringWriter stringWriter = new StringWriter();
            z zVar = new z(stringWriter);
            try {
                zVar.a(l10);
                try {
                    zVar.f53489a.flush();
                    this.f53437b.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0).edit().putString("configurations", stringWriter.toString()).apply();
                } catch (IOException e10) {
                    k1.a(e10, Error.class);
                    k1.a(e10, RuntimeException.class);
                    throw new RuntimeException(e10);
                }
            } catch (IOException e11) {
                k1.a(e11, Error.class);
                k1.a(e11, RuntimeException.class);
                throw new RuntimeException(e11);
            }
        } catch (Exception unused) {
        }
    }
}
