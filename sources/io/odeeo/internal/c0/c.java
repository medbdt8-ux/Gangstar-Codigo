package io.odeeo.internal.c0;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.i.l f70460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.i.h f70461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.i.i f70462c;

    public c(io.odeeo.internal.i.l lVar) {
        this.f70460a = lVar;
    }

    @Override // io.odeeo.internal.c0.y
    public void disableSeekingOnMp3Streams() {
        io.odeeo.internal.i.h hVar = this.f70461b;
        if (hVar instanceof io.odeeo.internal.o.d) {
            ((io.odeeo.internal.o.d) hVar).disableSeeking();
        }
    }

    @Override // io.odeeo.internal.c0.y
    public long getCurrentInputPosition() {
        io.odeeo.internal.i.i iVar = this.f70462c;
        if (iVar != null) {
            return iVar.getPosition();
        }
        return -1L;
    }

    @Override // io.odeeo.internal.c0.y
    public void init(io.odeeo.internal.r0.g gVar, Uri uri, Map<String, List<String>> map, long j10, long j11, io.odeeo.internal.i.j jVar) throws IOException {
        io.odeeo.internal.i.e eVar = new io.odeeo.internal.i.e(gVar, j10, j11);
        this.f70462c = eVar;
        if (this.f70461b != null) {
            return;
        }
        io.odeeo.internal.i.h[] hVarArrCreateExtractors = this.f70460a.createExtractors(uri, map);
        if (hVarArrCreateExtractors.length == 1) {
            this.f70461b = hVarArrCreateExtractors[0];
        } else {
            int length = hVarArrCreateExtractors.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                io.odeeo.internal.i.h hVar = hVarArrCreateExtractors[i10];
                try {
                    if (hVar.sniff(eVar)) {
                        this.f70461b = hVar;
                        io.odeeo.internal.s0.a.checkState(true);
                        eVar.resetPeekPosition();
                        break;
                    }
                    io.odeeo.internal.s0.a.checkState(this.f70461b != null || eVar.getPosition() == j10);
                    eVar.resetPeekPosition();
                } catch (EOFException unused) {
                    io.odeeo.internal.s0.a.checkState(this.f70461b != null || eVar.getPosition() == j10);
                    eVar.resetPeekPosition();
                } catch (Throwable th) {
                    io.odeeo.internal.s0.a.checkState(this.f70461b != null || eVar.getPosition() == j10);
                    eVar.resetPeekPosition();
                    throw th;
                }
                i10++;
            }
            if (this.f70461b == null) {
                throw new m0("None of the available extractors (" + io.odeeo.internal.s0.g0.getCommaDelimitedSimpleClassNames(hVarArrCreateExtractors) + ") could read the stream.", (Uri) io.odeeo.internal.s0.a.checkNotNull(uri));
            }
        }
        this.f70461b.init(jVar);
    }

    @Override // io.odeeo.internal.c0.y
    public int read(io.odeeo.internal.i.u uVar) throws IOException {
        return ((io.odeeo.internal.i.h) io.odeeo.internal.s0.a.checkNotNull(this.f70461b)).read((io.odeeo.internal.i.i) io.odeeo.internal.s0.a.checkNotNull(this.f70462c), uVar);
    }

    @Override // io.odeeo.internal.c0.y
    public void release() {
        io.odeeo.internal.i.h hVar = this.f70461b;
        if (hVar != null) {
            hVar.release();
            this.f70461b = null;
        }
        this.f70462c = null;
    }

    @Override // io.odeeo.internal.c0.y
    public void seek(long j10, long j11) {
        ((io.odeeo.internal.i.h) io.odeeo.internal.s0.a.checkNotNull(this.f70461b)).seek(j10, j11);
    }
}
