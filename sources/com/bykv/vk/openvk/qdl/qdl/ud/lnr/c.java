package com.bykv.vk.openvk.qdl.qdl.ud.lnr;

import android.media.PlaybackParams;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr;
import com.bykv.vk.openvk.qdl.qdl.ud.lnr.a;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a.d f11568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a.f f11569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a.e f11570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a.c f11571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a.g f11572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a.InterfaceC0168a f11573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a.b f11574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f11575h = false;

    protected final void a() {
        try {
            a.f fVar = this.f11569b;
            if (fVar != null) {
                fVar.qdl(this);
            }
        } catch (Throwable unused) {
        }
    }

    protected final void b() {
        try {
            a.c cVar = this.f11571d;
            if (cVar != null) {
                cVar.lnr(this);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ int bjy();

    protected final void c(int i10) {
        try {
            a.e eVar = this.f11570c;
            if (eVar != null) {
                eVar.qdl(this, i10);
            }
        } catch (Throwable unused) {
        }
    }

    protected final void d(int i10, int i11, int i12, int i13) {
        try {
            a.g gVar = this.f11572e;
            if (gVar != null) {
                gVar.qdl(this, i10, i11, i12, i13);
            }
        } catch (Throwable unused) {
        }
    }

    protected final boolean e(int i10, int i11) {
        try {
            a.InterfaceC0168a interfaceC0168a = this.f11573f;
            if (interfaceC0168a != null) {
                if (interfaceC0168a.qdl(this, i10, i11)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void exu() throws Throwable;

    protected final void f() {
        try {
            a.d dVar = this.f11568a;
            if (dVar != null) {
                dVar.ud(this);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void fs() throws Throwable;

    protected final boolean g(int i10, int i11) {
        try {
            a.b bVar = this.f11574g;
            if (bVar != null) {
                if (bVar.ud(this, i10, i11)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void jpc() throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void lnr(boolean z10) throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void mml(boolean z10) throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void mo() throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ PlaybackParams mzz();

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void qdl(long j10, int i10) throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void qdl(Surface surface) throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void qdl(SurfaceHolder surfaceHolder) throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void qdl(lnr lnrVar);

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public final void qdl(a.d dVar) {
        this.f11568a = dVar;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void qdl(FileDescriptor fileDescriptor) throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void qdl(String str) throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void qdl(k0.b bVar) throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ int rdp();

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ long rq() throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ long to() throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void tvp();

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void ud(boolean z10) throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public abstract /* synthetic */ void wd() throws Throwable;

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public final void qdl(a.f fVar) {
        this.f11569b = fVar;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public final void qdl(a.e eVar) {
        this.f11570c = eVar;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public final void qdl(a.c cVar) {
        this.f11571d = cVar;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public final void qdl(a.InterfaceC0168a interfaceC0168a) {
        this.f11573f = interfaceC0168a;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public final void qdl(a.b bVar) {
        this.f11574g = bVar;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public final void qdl(a.g gVar) {
        this.f11572e = gVar;
    }

    public void qdl() {
        this.f11568a = null;
        this.f11570c = null;
        this.f11569b = null;
        this.f11571d = null;
        this.f11572e = null;
        this.f11573f = null;
        this.f11574g = null;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void qdl(boolean z10) {
        this.f11575h = z10;
    }
}
