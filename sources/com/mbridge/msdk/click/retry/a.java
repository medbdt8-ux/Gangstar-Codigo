package com.mbridge.msdk.click.retry;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ironsource.C3411b4;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.f;
import com.mbridge.msdk.foundation.tools.c1;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f40460e = "mtg_retry_report=1";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f40461f = 10000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f40462g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f40463h = 50;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f40464i = 600000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static int f40465j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f40466k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f40467l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f40468m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f40469n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f40470o = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f40471p = 4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f40472q = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, com.mbridge.msdk.click.retry.b> f40473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.click.retry.c f40474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BroadcastReceiver f40475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f40476d;

    /* JADX INFO: renamed from: com.mbridge.msdk.click.retry.a$a, reason: collision with other inner class name */
    class C0476a extends BroadcastReceiver {
        C0476a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                a.this.f40476d.sendEmptyMessage(2);
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f40478a = new a(null);
    }

    private static class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                a.b().c();
            } else {
                Object obj = message.obj;
                if (obj instanceof String) {
                    a.b().a((String) obj, com.mbridge.msdk.click.retry.b.f40479k);
                }
            }
        }
    }

    /* synthetic */ a(C0476a c0476a) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.mbridge.msdk.click.retry.c cVar = this.f40474b;
        if (cVar != null) {
            Iterator<String> it = cVar.a().iterator();
            while (it.hasNext()) {
                a(it.next(), com.mbridge.msdk.click.retry.b.f40480l);
            }
        }
    }

    private a() {
        this.f40473a = new ConcurrentHashMap<>();
        this.f40474b = new com.mbridge.msdk.click.retry.c(f40463h);
        this.f40476d = new c(Looper.getMainLooper());
        g gVarB = h.b().b(com.mbridge.msdk.foundation.controller.c.n().b());
        f40462g = gVarB.e0();
        f40461f = gVarB.g0() * 1000;
        f40464i = gVarB.h0() * 1000;
        f40465j = gVarB.d0();
        f40466k = gVarB.f0();
        a();
    }

    public static a b() {
        return b.f40478a;
    }

    private boolean b(int i10) {
        return i10 == f40468m || i10 == f40469n;
    }

    public void a(String str, String str2, CampaignEx campaignEx, String str3, boolean z10, boolean z11, int i10) {
        if (!c(i10) || TextUtils.isEmpty(str)) {
            return;
        }
        String strReplace = str.replace("?" + f40460e, "").replace(C3411b4.j.f36698c + f40460e, "");
        if (this.f40473a == null) {
            this.f40473a = new ConcurrentHashMap<>();
        }
        com.mbridge.msdk.click.retry.b bVarRemove = this.f40473a.remove(strReplace);
        if (bVarRemove == null) {
            bVarRemove = new com.mbridge.msdk.click.retry.b(str, str2);
            bVarRemove.b(i10);
            bVarRemove.a(z10);
            bVarRemove.b(z11);
            bVarRemove.a(campaignEx);
            bVarRemove.b(str3);
        } else if (bVarRemove.d() != com.mbridge.msdk.click.retry.b.f40480l) {
            bVarRemove.a(str2);
        }
        if ((!a(i10) || f40465j == 0) && ((!b(i10) || f40466k == 0) && i10 != f40472q)) {
            a(bVarRemove);
            return;
        }
        if (System.currentTimeMillis() < bVarRemove.c() + ((long) f40464i)) {
            a(strReplace, bVarRemove);
            if (bVarRemove.d() == com.mbridge.msdk.click.retry.b.f40479k) {
                if (bVarRemove.e() <= f40462g) {
                    a(strReplace);
                    return;
                } else {
                    a(bVarRemove);
                    return;
                }
            }
            return;
        }
        if (bVarRemove.d() == com.mbridge.msdk.click.retry.b.f40479k) {
            a(bVarRemove);
        }
    }

    private boolean c(int i10) {
        return a(i10) || b(i10) || i10 == f40472q;
    }

    private void a(com.mbridge.msdk.click.retry.b bVar) {
        String str;
        String requestIdNotice;
        try {
            CampaignEx campaignExA = bVar.a();
            if (campaignExA != null) {
                String requestId = campaignExA.getRequestId();
                requestIdNotice = campaignExA.getRequestIdNotice();
                str = requestId;
            } else {
                str = "";
                requestIdNotice = str;
            }
            a(com.mbridge.msdk.foundation.controller.c.n().d(), bVar.b().toString(), bVar.g(), str, requestIdNotice, bVar.h());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private static void a(Context context, String str, String str2, String str3, String str4, int i10) {
        f.a().a(context, str, str2, str3, str4, i10);
    }

    private void a(String str, com.mbridge.msdk.click.retry.b bVar) {
        if (this.f40474b == null) {
            this.f40474b = new com.mbridge.msdk.click.retry.c(f40463h);
        }
        this.f40474b.a(str, bVar);
    }

    private void a(String str) {
        Message messageObtainMessage = this.f40476d.obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.obj = str;
        this.f40476d.sendMessageDelayed(messageObtainMessage, f40461f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i10) {
        String str2;
        com.mbridge.msdk.click.retry.c cVar = this.f40474b;
        if (cVar != null) {
            com.mbridge.msdk.click.retry.b bVarA = cVar.a(str);
            this.f40474b.b(str);
            if (bVarA == null) {
                com.mbridge.msdk.click.retry.b bVar = this.f40473a.get(str);
                if (bVar == null || System.currentTimeMillis() > bVar.c() + ((long) f40464i) || bVar.e() >= f40462g || i10 == com.mbridge.msdk.click.retry.b.f40480l) {
                    return;
                }
                a(str);
                return;
            }
            if (System.currentTimeMillis() <= bVarA.c() + ((long) f40464i)) {
                bVarA.a(i10);
                this.f40473a.put(str, bVarA);
                if (c1.c(str) == 0) {
                    str2 = str + "?" + f40460e;
                } else {
                    str2 = str + C3411b4.j.f36698c + f40460e;
                }
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.n().d(), bVarA.a(), bVarA.f(), str2, bVarA.i(), bVarA.j(), bVarA.h());
                return;
            }
            if (i10 != com.mbridge.msdk.click.retry.b.f40480l) {
                a(bVarA);
            }
        }
    }

    private void a() {
        try {
            if (this.f40475c == null) {
                this.f40475c = new C0476a();
                Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
                if (contextD != null) {
                    contextD.registerReceiver(this.f40475c, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private boolean a(int i10) {
        return i10 == f40471p || i10 == f40470o;
    }
}
