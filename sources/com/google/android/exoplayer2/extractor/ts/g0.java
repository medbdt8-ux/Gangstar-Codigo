package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface g0 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f22600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f22601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f22602c;

        public a(String str, int i10, byte[] bArr) {
            this.f22600a = str;
            this.f22601b = i10;
            this.f22602c = bArr;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f22604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f22605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f22606d;

        public b(int i10, @Nullable String str, @Nullable List<a> list, byte[] bArr) {
            this.f22603a = i10;
            this.f22604b = str;
            this.f22605c = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f22606d = bArr;
        }
    }

    public interface c {
        SparseArray<g0> createInitialPayloadReaders();

        @Nullable
        g0 createPayloadReader(int i10, b bVar);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f22607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f22608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f22609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f22610d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f22611e;

        public d(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }

        private void a() {
            if (this.f22610d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void generateNewId() {
            int i10 = this.f22610d;
            this.f22610d = i10 == Integer.MIN_VALUE ? this.f22608b : i10 + this.f22609c;
            this.f22611e = this.f22607a + this.f22610d;
        }

        public String getFormatId() {
            a();
            return this.f22611e;
        }

        public int getTrackId() {
            a();
            return this.f22610d;
        }

        public d(int i10, int i11, int i12) {
            String str;
            if (i10 != Integer.MIN_VALUE) {
                str = i10 + "/";
            } else {
                str = "";
            }
            this.f22607a = str;
            this.f22608b = i11;
            this.f22609c = i12;
            this.f22610d = Integer.MIN_VALUE;
            this.f22611e = "";
        }
    }

    void consume(com.google.android.exoplayer2.util.q qVar, int i10) throws ParserException;

    void init(TimestampAdjuster timestampAdjuster, l2.h hVar, d dVar);

    void seek();
}
