package com.ironsource;

import android.util.Log;
import com.ironsource.Xd;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.x8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3789x8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C3789x8 f39835b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private L5 f39836a;

    private C3789x8() {
    }

    private static C3789x8 a() {
        if (f39835b == null) {
            f39835b = new C3789x8();
        }
        return f39835b;
    }

    public static void a(F5 f52, C3755v8 c3755v8) {
        if (f52 != null) {
            try {
                a().f39836a = new L5(f52, c3755v8);
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }
    }

    public static void a(Xd.a aVar) {
        a(aVar, new HashMap());
    }

    public static void a(Xd.a aVar, Map<String, Object> map) {
        L5 l52 = a().f39836a;
        if (l52 == null) {
            Log.d(D5.f34568a, D5.U);
            return;
        }
        if (map != null) {
            map.put("eventid", Integer.valueOf(aVar.f36108b));
        }
        l52.a(aVar.f36107a, map);
    }
}
