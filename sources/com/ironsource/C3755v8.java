package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.v8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3755v8 implements InterfaceC3619n7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Object> f39649a = new HashMap();

    /* JADX INFO: renamed from: com.ironsource.v8$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f39650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f39651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f39652c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Context f39653d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f39654e;

        a a(String str) {
            this.f39651b = str;
            return this;
        }

        a b(String str) {
            this.f39652c = str;
            return this;
        }

        a c(String str) {
            this.f39650a = str;
            return this;
        }

        a d(String str) {
            this.f39654e = str;
            return this;
        }

        a a(Context context) {
            this.f39653d = context;
            return this;
        }

        public C3755v8 a() {
            return new C3755v8(this);
        }
    }

    private void a(Context context) {
        f39649a.put(D5.f34572e, Y3.b(context));
        f39649a.put(D5.f34573f, Y3.d(context));
    }

    public static void b(String str) {
        f39649a.put(D5.f34573f, SDKUtils.encodeString(str));
    }

    private C3755v8(a aVar) {
        a(aVar);
        a(aVar.f39653d);
    }

    private void a(a aVar) {
        Context context = aVar.f39653d;
        Z4 z4B = Z4.b(context);
        f39649a.put(D5.f34577j, SDKUtils.encodeString(z4B.e()));
        f39649a.put(D5.f34578k, SDKUtils.encodeString(z4B.f()));
        f39649a.put(D5.f34579l, Integer.valueOf(z4B.a()));
        f39649a.put(D5.f34580m, SDKUtils.encodeString(z4B.d()));
        f39649a.put(D5.f34581n, SDKUtils.encodeString(z4B.c()));
        f39649a.put(D5.f34571d, SDKUtils.encodeString(context.getPackageName()));
        f39649a.put(D5.f34574g, SDKUtils.encodeString(aVar.f39651b));
        f39649a.put("sessionid", SDKUtils.encodeString(aVar.f39650a));
        f39649a.put(D5.f34569b, SDKUtils.encodeString(SDKUtils.getSDKVersion()));
        f39649a.put(D5.f34582o, D5.f34587t);
        f39649a.put("origin", "n");
        if (TextUtils.isEmpty(aVar.f39654e)) {
            return;
        }
        f39649a.put(D5.f34576i, SDKUtils.encodeString(aVar.f39654e));
    }

    @Override // com.ironsource.InterfaceC3619n7
    public Map<String, Object> a() {
        return f39649a;
    }

    public static void a(String str) {
        f39649a.put(D5.f34572e, SDKUtils.encodeString(str));
    }
}
