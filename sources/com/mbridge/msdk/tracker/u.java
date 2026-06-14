package com.mbridge.msdk.tracker;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile u f45893g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f45894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x f45895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f45896c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45897d = 30000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, String> f45898e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Handler f45899f = new a(Looper.getMainLooper());

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            try {
                u.this.b();
                u.this.f45899f.removeMessages(1);
                u.this.d();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    private u() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            this.f45899f.sendEmptyMessageDelayed(1, this.f45897d);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a A[Catch: Exception -> 0x0058, TRY_LEAVE, TryCatch #0 {Exception -> 0x0058, blocks: (B:5:0x0008, B:7:0x000d, B:9:0x001b, B:12:0x002e, B:15:0x003a, B:20:0x005a, B:25:0x00a6, B:22:0x0072), top: B:29:0x0008, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b() {
        /*
            r14 = this;
            com.mbridge.msdk.tracker.m[] r0 = com.mbridge.msdk.tracker.m.b()
            int r1 = r0.length
            if (r1 != 0) goto L8
            return
        L8:
            int r1 = r0.length     // Catch: java.lang.Exception -> L58
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r1) goto Lb0
            r4 = r0[r3]     // Catch: java.lang.Exception -> L58
            java.lang.String r5 = r4.f()     // Catch: java.lang.Exception -> L58
            java.lang.String r6 = "monitor"
            boolean r6 = r6.equals(r5)     // Catch: java.lang.Exception -> L58
            if (r6 != 0) goto La9
            java.lang.String r6 = r4.d()     // Catch: java.lang.Exception -> L58
            long[] r4 = r4.e()     // Catch: java.lang.Exception -> L58
            r7 = 1
            r8 = r4[r7]     // Catch: java.lang.Exception -> L58
            r10 = 0
            int r10 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r10 != 0) goto L2e
            goto La9
        L2e:
            r10 = r4[r2]     // Catch: java.lang.Exception -> L58
            java.util.HashMap<java.lang.String, java.lang.String> r4 = r14.f45898e     // Catch: java.lang.Exception -> L58
            boolean r4 = r4.containsKey(r5)     // Catch: java.lang.Exception -> L58
            java.lang.String r12 = ""
            if (r4 == 0) goto L5a
            java.util.HashMap<java.lang.String, java.lang.String> r4 = r14.f45898e     // Catch: java.lang.Exception -> L58
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Exception -> L58
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L58
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L58
            r13.<init>()     // Catch: java.lang.Exception -> L58
            r13.append(r10)     // Catch: java.lang.Exception -> L58
            r13.append(r12)     // Catch: java.lang.Exception -> L58
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Exception -> L58
            boolean r4 = r13.equals(r4)     // Catch: java.lang.Exception -> L58
            if (r4 == 0) goto L5a
            goto La9
        L58:
            r0 = move-exception
            goto Lad
        L5a:
            java.util.HashMap<java.lang.String, java.lang.String> r4 = r14.f45898e     // Catch: java.lang.Exception -> L58
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L58
            r13.<init>()     // Catch: java.lang.Exception -> L58
            r13.append(r10)     // Catch: java.lang.Exception -> L58
            r13.append(r12)     // Catch: java.lang.Exception -> L58
            java.lang.String r12 = r13.toString()     // Catch: java.lang.Exception -> L58
            r4.put(r5, r12)     // Catch: java.lang.Exception -> L58
            com.mbridge.msdk.tracker.m r4 = r14.f45894a     // Catch: java.lang.Exception -> L58
            if (r4 == 0) goto La9
            com.mbridge.msdk.tracker.e r4 = new com.mbridge.msdk.tracker.e     // Catch: java.lang.Exception -> La5
            java.lang.String r12 = "event_lib_monitor"
            r4.<init>(r12)     // Catch: java.lang.Exception -> La5
            r4.a(r7)     // Catch: java.lang.Exception -> La5
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Exception -> La5
            r7.<init>()     // Catch: java.lang.Exception -> La5
            java.lang.String r12 = "key"
            java.lang.String r13 = "m_report_rate"
            r7.put(r12, r13)     // Catch: java.lang.Exception -> La5
            java.lang.String r12 = "task_name"
            r7.put(r12, r5)     // Catch: java.lang.Exception -> La5
            java.lang.String r5 = "task_count"
            r7.put(r5, r8)     // Catch: java.lang.Exception -> La5
            java.lang.String r5 = "task_session_id"
            r7.put(r5, r6)     // Catch: java.lang.Exception -> La5
            java.lang.String r5 = "task_ts"
            r7.put(r5, r10)     // Catch: java.lang.Exception -> La5
            r4.a(r7)     // Catch: java.lang.Exception -> La5
            com.mbridge.msdk.tracker.m r5 = r14.f45894a     // Catch: java.lang.Exception -> La5
            r5.d(r4)     // Catch: java.lang.Exception -> La5
            goto La9
        La5:
            r4 = move-exception
            r4.printStackTrace()     // Catch: java.lang.Exception -> L58
        La9:
            int r3 = r3 + 1
            goto Lb
        Lad:
            r0.printStackTrace()
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.tracker.u.b():void");
    }

    public synchronized void c() {
        if (this.f45896c) {
            return;
        }
        this.f45896c = true;
        d();
    }

    public void a(Context context, x xVar, int i10, JSONObject jSONObject) {
        this.f45895b = xVar;
        this.f45897d = i10;
        m mVarB = m.b("monitor", context, xVar);
        this.f45894a = mVarB;
        if (mVarB != null) {
            mVarB.a(jSONObject);
            this.f45894a.h();
        }
        c();
    }

    public static u a() {
        if (f45893g == null) {
            synchronized (u.class) {
                try {
                    if (f45893g == null) {
                        f45893g = new u();
                    }
                } finally {
                }
            }
        }
        return f45893g;
    }
}
