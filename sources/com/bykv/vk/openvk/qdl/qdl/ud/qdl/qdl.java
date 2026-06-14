package com.bykv.vk.openvk.qdl.qdl.ud.qdl;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import q0.a;
import q0.c;

/* JADX INFO: loaded from: classes4.dex */
public class qdl extends MediaDataSource {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f11589f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f11590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f11591b = -2147483648L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f11592c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final lnr f11593e;

    public qdl(Context context, lnr lnrVar) {
        this.f11592c = context;
        this.f11593e = lnrVar;
        this.f11590a = new c(context, lnrVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f11593e.jtx();
        a aVar = this.f11590a;
        if (aVar != null) {
            aVar.ud();
        }
        f11589f.remove(this.f11593e.yt());
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if (this.f11591b == -2147483648L) {
            if (this.f11592c == null || TextUtils.isEmpty(this.f11593e.jtx())) {
                return -1L;
            }
            this.f11591b = this.f11590a.lnr();
        }
        return this.f11591b;
    }

    public lnr qdl() {
        return this.f11593e;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j10, byte[] bArr, int i10, int i11) throws IOException {
        int iQdl = this.f11590a.qdl(j10, bArr, i10, i11);
        int length = bArr.length;
        Objects.toString(Thread.currentThread());
        return iQdl;
    }

    public static qdl qdl(Context context, lnr lnrVar) {
        qdl qdlVar = new qdl(context, lnrVar);
        f11589f.put(lnrVar.yt(), qdlVar);
        return qdlVar;
    }
}
