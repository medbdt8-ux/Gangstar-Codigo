package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.tools.u0;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes7.dex */
public class p extends f implements a.InterfaceC0503a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f40438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JumpLoaderResult f40439c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f40441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f40442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.task.b f40443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.click.entity.a f40444h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f40440d = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f40445i = new Handler(Looper.getMainLooper());

    class a implements k {
        a() {
        }

        @Override // com.mbridge.msdk.click.k
        public void a(JumpLoaderResult jumpLoaderResult) {
            p.this.f40439c = jumpLoaderResult;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.this.f40438b != null) {
                if (p.this.f40439c.isSuccess()) {
                    p.this.f40438b.a(p.this.f40439c);
                } else {
                    p.this.f40438b.a(p.this.f40439c, p.this.f40439c.getMsg());
                }
            }
        }
    }

    private class c extends com.mbridge.msdk.foundation.same.task.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f40449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f40450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f40451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f40452e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CampaignEx f40453f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f40454g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f40455h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f40456i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Semaphore f40448a = new Semaphore(0);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private o.f f40457j = new a();

        public c(Context context, String str, String str2, String str3, CampaignEx campaignEx, boolean z10, boolean z11, int i10) {
            this.f40449b = context;
            this.f40450c = str;
            this.f40451d = str2;
            this.f40452e = str3;
            this.f40453f = campaignEx;
            this.f40454g = z10;
            this.f40455h = z11;
            this.f40456i = i10;
        }

        private boolean a(int i10) {
            return i10 == 200;
        }

        private boolean b(int i10) {
            return i10 == 301 || i10 == 302 || i10 == 307;
        }

        private boolean c(String str) {
            return str.startsWith("/");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d(String str) {
            return q.a(str, this.f40453f, p.this.f40439c);
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void cancelTask() {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void pauseTask(boolean z10) {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void runTask() {
            if (p.this.f40438b != null) {
                p.this.f40438b.b(null);
            }
            p.this.f40439c = new JumpLoaderResult();
            p.this.f40439c.setUrl(this.f40450c);
            p.this.f40439c = a(this.f40450c, this.f40454g, this.f40455h, this.f40453f, this.f40456i);
            if (!TextUtils.isEmpty(p.this.f40439c.getExceptionMsg())) {
                p.this.f40439c.setSuccess(true);
            }
            if (p.this.f40440d && p.this.f40439c.isSuccess()) {
                if (p.this.f40444h != null) {
                    p.this.f40439c.setStatusCode(p.this.f40444h.f40366f);
                }
                q.a(this.f40453f, p.this.f40439c, p.this.f40444h, this.f40451d, this.f40452e, this.f40449b, this.f40457j, this.f40448a);
            }
        }

        class a implements o.f {
            a() {
            }

            @Override // com.mbridge.msdk.click.o.f
            public boolean a(String str) {
                boolean zD = c.this.d(str);
                if (zD) {
                    a();
                }
                return zD;
            }

            @Override // com.mbridge.msdk.click.o.f
            public boolean b(String str) {
                return false;
            }

            @Override // com.mbridge.msdk.click.o.f
            public boolean c(String str) {
                boolean zD = c.this.d(str);
                if (zD) {
                    a();
                }
                return zD;
            }

            @Override // com.mbridge.msdk.click.o.f
            public void a(String str, boolean z10, String str2) {
                c.this.d(str);
                p.this.f40439c.setContent(str2);
                a();
            }

            @Override // com.mbridge.msdk.click.o.f
            public void a(int i10, String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    p.this.f40439c.setExceptionMsg(str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    p.this.f40439c.setContent(str3);
                }
                c.this.d(str);
                a();
            }

            private void a() {
                synchronized (p.this) {
                    p.this.f40439c.setSuccess(true);
                    c.this.a();
                }
            }
        }

        private boolean b(String str) {
            return !URLUtil.isNetworkUrl(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.f40448a.release();
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x0147, code lost:
        
            r4.setjumpDone(true);
            r4.setUrl(r8);
         */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x01fb A[EDGE_INSN: B:82:0x01fb->B:75:0x01fb BREAK  A[LOOP:0: B:23:0x0064->B:68:0x01a5], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private com.mbridge.msdk.click.entity.JumpLoaderResult a(java.lang.String r16, boolean r17, boolean r18, com.mbridge.msdk.foundation.entity.CampaignEx r19, int r20) {
            /*
                Method dump skipped, instruction units count: 508
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.p.c.a(java.lang.String, boolean, boolean, com.mbridge.msdk.foundation.entity.CampaignEx, int):com.mbridge.msdk.click.entity.JumpLoaderResult");
        }

        private boolean a(String str) {
            return u0.a.b(str);
        }
    }

    public p(Context context) {
        this.f40442f = context;
        this.f40443g = new com.mbridge.msdk.foundation.same.task.b(context, 2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void a(String str, g gVar, boolean z10, String str2, String str3, CampaignEx campaignEx, boolean z11, boolean z12, int i10) {
        com.mbridge.msdk.foundation.same.task.a cVar;
        this.f40438b = gVar;
        this.f40441e = z10;
        com.mbridge.msdk.click.entity.b bVar = new com.mbridge.msdk.click.entity.b();
        bVar.a(this.f40442f);
        bVar.c(str);
        bVar.b(z10);
        bVar.a(str2);
        bVar.b(str3);
        bVar.a(campaignEx);
        bVar.a(z11);
        bVar.c(z12);
        bVar.a(i10);
        if (str.startsWith("tcp")) {
            l lVar = new l(bVar);
            lVar.a(this.f40438b);
            lVar.a(new a());
            cVar = lVar;
        } else {
            cVar = new c(this.f40442f, str, str2, str3, campaignEx, z11, z12, i10);
        }
        this.f40443g.b(cVar, this);
    }

    @Override // com.mbridge.msdk.foundation.same.task.a.InterfaceC0503a
    public void a(a.b bVar) {
        if (bVar == a.b.FINISH && this.f40440d) {
            this.f40445i.post(new b());
        }
    }
}
