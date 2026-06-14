package r0;

import android.content.Context;
import com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr;
import com.bykv.vk.openvk.qdl.qdl.ud.mml.ud;
import com.bytedance.sdk.component.ud.qdl.fs;
import com.bytedance.sdk.component.ud.qdl.rq;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import n0.a;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f82095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private lnr f82096b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f82098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f82099e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f82097c = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f82100f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f82101g = false;

    public b(Context context, lnr lnrVar) {
        this.f82098d = null;
        this.f82099e = null;
        this.f82095a = context;
        this.f82096b = lnrVar;
        this.f82098d = ud.ud(lnrVar.mzz(), lnrVar.yt());
        this.f82099e = ud.lnr(lnrVar.mzz(), lnrVar.yt());
    }

    private void a() {
        rq.qdl qdlVarUd = com.bykv.vk.openvk.qdl.qdl.qdl.lnr.mml() != null ? com.bykv.vk.openvk.qdl.qdl.qdl.lnr.mml().ud() : new rq.qdl("v_preload");
        long jExc = this.f82096b.exc();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        qdlVarUd.qdl(jExc, timeUnit).ud(this.f82096b.aaj(), timeUnit).lnr(this.f82096b.jyq(), timeUnit);
        rq rqVarQdl = qdlVarUd.qdl();
        fs.qdl qdlVar = new fs.qdl();
        long length = this.f82098d.length();
        int iMo = this.f82096b.mo();
        boolean zExu = this.f82096b.exu();
        int iMml = this.f82096b.mml();
        if (iMml > 0) {
            if (iMml >= this.f82096b.fs()) {
                zExu = true;
            } else {
                iMo = iMml;
            }
        }
        qdlVar.qdl("videoPreload").qdl(6);
        if (zExu) {
            qdlVar.qdl("RANGE", "bytes=" + length + "-").ud(this.f82096b.jtx()).qdl().ud();
        } else {
            qdlVar.qdl("RANGE", "bytes=" + length + "-" + iMo).ud(this.f82096b.jtx()).qdl().ud();
        }
        rqVarQdl.qdl(qdlVar.ud()).qdl(new a(length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            this.f82099e.delete();
            this.f82098d.delete();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            if (this.f82098d.renameTo(this.f82099e)) {
                return;
            }
            throw new IOException("Error renaming file " + this.f82098d + " to " + this.f82099e + " for completion!");
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(lnr lnrVar, int i10) {
        synchronized (a.InterfaceC1090a.class) {
            try {
                for (a.InterfaceC1090a interfaceC1090a : this.f82100f) {
                    if (interfaceC1090a != null) {
                        interfaceC1090a.qdl(lnrVar, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(lnr lnrVar, int i10, String str) {
        synchronized (a.InterfaceC1090a.class) {
            try {
                for (a.InterfaceC1090a interfaceC1090a : this.f82100f) {
                    if (interfaceC1090a != null) {
                        interfaceC1090a.qdl(lnrVar, i10, str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(lnr lnrVar, int i10) {
        synchronized (a.InterfaceC1090a.class) {
            try {
                for (a.InterfaceC1090a interfaceC1090a : this.f82100f) {
                    if (interfaceC1090a != null) {
                        interfaceC1090a.ud(lnrVar, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean q() {
        if (this.f82099e.exists()) {
            return true;
        }
        if (!this.f82096b.exu()) {
            if (this.f82098d.length() >= this.f82096b.mo()) {
                return true;
            }
            if (this.f82096b.mml() > 0 && this.f82098d.length() >= this.f82096b.mml()) {
                return true;
            }
        }
        return false;
    }

    public void qdl(a.InterfaceC1090a interfaceC1090a) {
        if (this.f82101g) {
            synchronized (a.InterfaceC1090a.class) {
                this.f82100f.add(interfaceC1090a);
            }
            return;
        }
        this.f82100f.add(interfaceC1090a);
        if (q()) {
            this.f82096b.jpc(1);
            h(this.f82096b, 200);
            com.bykv.vk.openvk.qdl.qdl.ud.qdl.ud.lnr.qdl(this.f82096b);
        } else {
            this.f82101g = true;
            this.f82096b.jpc(0);
            a();
        }
    }

    class a implements com.bytedance.sdk.component.ud.qdl.lnr {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f82102a;

        a(long j10) {
            this.f82102a = j10;
        }

        @Override // com.bytedance.sdk.component.ud.qdl.lnr
        public void qdl(com.bytedance.sdk.component.ud.qdl.ud udVar, IOException iOException) {
            b bVar = b.this;
            bVar.i(bVar.f82096b, 601, iOException.getMessage());
            com.bykv.vk.openvk.qdl.qdl.ud.qdl.ud.lnr.qdl(b.this.f82096b);
        }

        /* JADX WARN: Removed duplicated region for block: B:65:0x0159 A[Catch: all -> 0x015e, TryCatch #6 {all -> 0x015e, blocks: (B:63:0x014c, B:65:0x0159, B:68:0x0160), top: B:83:0x014c }] */
        @Override // com.bytedance.sdk.component.ud.qdl.lnr
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void qdl(com.bytedance.sdk.component.ud.qdl.ud r18, com.bytedance.sdk.component.ud.qdl.rdp r19) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 419
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: r0.b.a.qdl(com.bytedance.sdk.component.ud.qdl.ud, com.bytedance.sdk.component.ud.qdl.rdp):void");
        }
    }

    public lnr qdl() {
        return this.f82096b;
    }

    public void qdl(boolean z10) {
        this.f82097c = z10;
    }
}
