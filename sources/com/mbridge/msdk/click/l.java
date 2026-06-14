package com.mbridge.msdk.click;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.task.a;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes7.dex */
public class l extends com.mbridge.msdk.foundation.same.task.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f40390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f40391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f40392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f40393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CampaignEx f40394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f40395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f40396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f40397i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f40398j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.mbridge.msdk.click.entity.a f40399k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private JumpLoaderResult f40400l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private g f40401m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k f40402n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Semaphore f40389a = new Semaphore(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final o.f f40403o = new a();

    public l(com.mbridge.msdk.click.entity.b bVar) {
        this.f40390b = bVar.c();
        this.f40391c = bVar.e();
        this.f40392d = bVar.b();
        this.f40393e = bVar.d();
        this.f40394f = bVar.a();
        this.f40395g = bVar.g();
        this.f40396h = bVar.i();
        this.f40397i = bVar.f();
        this.f40398j = bVar.h();
    }

    @Override // com.mbridge.msdk.foundation.same.task.a
    public void cancelTask() {
    }

    @Override // com.mbridge.msdk.foundation.same.task.a
    public void pauseTask(boolean z10) {
    }

    @Override // com.mbridge.msdk.foundation.same.task.a
    public void runTask() {
        JumpLoaderResult jumpLoaderResult;
        g gVar = this.f40401m;
        if (gVar != null) {
            gVar.b(null);
        }
        JumpLoaderResult jumpLoaderResult2 = new JumpLoaderResult();
        this.f40400l = jumpLoaderResult2;
        jumpLoaderResult2.setUrl(this.f40391c);
        JumpLoaderResult jumpLoaderResultC = c(this.f40391c);
        this.f40400l = jumpLoaderResultC;
        if (jumpLoaderResultC != null && !TextUtils.isEmpty(jumpLoaderResultC.getExceptionMsg())) {
            this.f40400l.setSuccess(true);
        }
        if (this.mState != a.b.RUNNING) {
            k kVar = this.f40402n;
            if (kVar != null) {
                kVar.a(this.f40400l);
                return;
            }
            return;
        }
        JumpLoaderResult jumpLoaderResult3 = this.f40400l;
        if (jumpLoaderResult3 != null && !jumpLoaderResult3.isSuccess()) {
            k kVar2 = this.f40402n;
            if (kVar2 != null) {
                kVar2.a(this.f40400l);
                return;
            }
            return;
        }
        com.mbridge.msdk.click.entity.a aVar = this.f40399k;
        if (aVar != null && (jumpLoaderResult = this.f40400l) != null) {
            jumpLoaderResult.setStatusCode(aVar.f40366f);
        }
        m.a(this.f40394f, this.f40400l, this.f40399k, this.f40392d, this.f40393e, this.f40390b, this.f40403o, this.f40402n, this.f40389a);
    }

    class a implements o.f {
        a() {
        }

        @Override // com.mbridge.msdk.click.o.f
        public boolean a(String str) {
            boolean zB = l.this.b(str);
            if (zB) {
                a();
            }
            return zB;
        }

        @Override // com.mbridge.msdk.click.o.f
        public boolean b(String str) {
            return false;
        }

        @Override // com.mbridge.msdk.click.o.f
        public boolean c(String str) {
            boolean zB = l.this.b(str);
            if (zB) {
                a();
            }
            return zB;
        }

        @Override // com.mbridge.msdk.click.o.f
        public void a(String str, boolean z10, String str2) {
            l.this.b(str);
            l.this.f40400l.setContent(str2);
            a();
        }

        private void a() {
            synchronized (this) {
                try {
                    l.this.f40400l.setSuccess(true);
                    if (l.this.f40402n != null) {
                        l.this.f40402n.a(l.this.f40400l);
                    }
                    l.this.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.mbridge.msdk.click.o.f
        public void a(int i10, String str, String str2, String str3) {
            if (!TextUtils.isEmpty(str2)) {
                l.this.f40400l.setExceptionMsg(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                l.this.f40400l.setContent(str3);
            }
            l.this.b(str);
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        return m.a(str, this.f40394f, this.f40400l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x014f, code lost:
    
        r0.setjumpDone(true);
        r0.setUrl(r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0163 A[LOOP:0: B:15:0x003e->B:65:0x0163, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x016b A[EDGE_INSN: B:71:0x016b->B:66:0x016b BREAK  A[LOOP:0: B:15:0x003e->B:65:0x0163], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.mbridge.msdk.click.entity.JumpLoaderResult c(java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.l.c(java.lang.String):com.mbridge.msdk.click.entity.JumpLoaderResult");
    }

    public void a(g gVar) {
        this.f40401m = gVar;
    }

    public void a(k kVar) {
        this.f40402n = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.f40389a.release();
    }

    private String a(String str) {
        if (this.f40398j) {
            String strA = com.mbridge.msdk.setting.b.a(this.f40390b, str);
            if (!TextUtils.isEmpty(strA)) {
                str = str + strA;
            }
        }
        return com.mbridge.msdk.util.b.a() ? m.a(this.f40394f, str) : str;
    }
}
