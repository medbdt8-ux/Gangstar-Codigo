package io.odeeo.internal.r0;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.s0.g0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes10.dex */
public final class s extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public RandomAccessFile f74735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Uri f74736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f74737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f74738h;

    @RequiresApi(21)
    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        @DoNotInline
        public static boolean b(@Nullable Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    public static class b extends j {
        @Deprecated
        public b(Exception exc) {
            super(exc, 2000);
        }

        @Deprecated
        public b(String str, IOException iOException) {
            super(str, iOException, 2000);
        }

        public b(Throwable th, int i10) {
            super(th, i10);
        }

        public b(@Nullable String str, @Nullable Throwable th, int i10) {
            super(str, th, i10);
        }
    }

    public s() {
        super(false);
    }

    public static RandomAccessFile a(Uri uri) throws b {
        try {
            return new RandomAccessFile((String) io.odeeo.internal.s0.a.checkNotNull(uri.getPath()), "r");
        } catch (FileNotFoundException e10) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new b(e10, (g0.f74881a < 21 || !a.b(e10.getCause())) ? 2005 : 2006);
            }
            throw new b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e10, 1004);
        } catch (SecurityException e11) {
            throw new b(e11, 2006);
        } catch (RuntimeException e12) {
            throw new b(e12, 2000);
        }
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public void close() throws b {
        this.f74736f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f74735e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e10) {
                throw new b(e10, 2000);
            }
        } finally {
            this.f74735e = null;
            if (this.f74738h) {
                this.f74738h = false;
                a();
            }
        }
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    @Nullable
    public Uri getUri() {
        return this.f74736f;
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public long open(m mVar) throws b {
        Uri uri = mVar.f74640a;
        this.f74736f = uri;
        a(mVar);
        RandomAccessFile randomAccessFileA = a(uri);
        this.f74735e = randomAccessFileA;
        try {
            randomAccessFileA.seek(mVar.f74646g);
            long length = mVar.f74647h;
            if (length == -1) {
                length = this.f74735e.length() - mVar.f74646g;
            }
            this.f74737g = length;
            if (length < 0) {
                throw new b(null, null, 2008);
            }
            this.f74738h = true;
            b(mVar);
            return this.f74737g;
        } catch (IOException e10) {
            throw new b(e10, 2000);
        }
    }

    @Override // io.odeeo.internal.r0.i, io.odeeo.internal.r0.g
    public int read(byte[] bArr, int i10, int i11) throws b {
        if (i11 == 0) {
            return 0;
        }
        if (this.f74737g == 0) {
            return -1;
        }
        try {
            int i12 = ((RandomAccessFile) g0.castNonNull(this.f74735e)).read(bArr, i10, (int) Math.min(this.f74737g, i11));
            if (i12 > 0) {
                this.f74737g -= (long) i12;
                a(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new b(e10, 2000);
        }
    }
}
