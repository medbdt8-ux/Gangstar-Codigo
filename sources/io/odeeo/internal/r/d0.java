package io.odeeo.internal.r;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.g0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface d0 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f74306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f74308c;

        public a(String str, int i10, byte[] bArr) {
            this.f74306a = str;
            this.f74307b = i10;
            this.f74308c = bArr;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f74309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f74310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<a> f74311c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f74312d;

        public b(int i10, @Nullable String str, @Nullable List<a> list, byte[] bArr) {
            this.f74309a = i10;
            this.f74310b = str;
            this.f74311c = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f74312d = bArr;
        }
    }

    public interface c {
        SparseArray<d0> createInitialPayloadReaders();

        @Nullable
        d0 createPayloadReader(int i10, b bVar);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f74313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f74315c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f74316d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f74317e;

        public d(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }

        public final void a() {
            if (this.f74316d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void generateNewId() {
            int i10 = this.f74316d;
            this.f74316d = i10 == Integer.MIN_VALUE ? this.f74314b : i10 + this.f74315c;
            this.f74317e = this.f74313a + this.f74316d;
        }

        public String getFormatId() {
            a();
            return this.f74317e;
        }

        public int getTrackId() {
            a();
            return this.f74316d;
        }

        public d(int i10, int i11, int i12) {
            String str;
            if (i10 != Integer.MIN_VALUE) {
                str = i10 + "/";
            } else {
                str = "";
            }
            this.f74313a = str;
            this.f74314b = i11;
            this.f74315c = i12;
            this.f74316d = Integer.MIN_VALUE;
            this.f74317e = "";
        }
    }

    void consume(io.odeeo.internal.s0.x xVar, int i10) throws g0;

    void init(io.odeeo.internal.s0.e0 e0Var, io.odeeo.internal.i.j jVar, d dVar);

    void seek();
}
