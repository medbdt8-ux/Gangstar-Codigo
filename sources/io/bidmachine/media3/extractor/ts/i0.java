package io.bidmachine.media3.extractor.ts;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface i0 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f62600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f62602c;

        public a(String str, int i10, byte[] bArr) {
            this.f62600a = str;
            this.f62601b = i10;
            this.f62602c = bArr;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f62604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f62605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f62606d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f62607e;

        public b(int i10, @Nullable String str, int i11, @Nullable List<a> list, byte[] bArr) {
            this.f62603a = i10;
            this.f62604b = str;
            this.f62605c = i11;
            this.f62606d = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f62607e = bArr;
        }

        public int getRoleFlags() {
            int i10 = this.f62605c;
            if (i10 != 2) {
                return i10 != 3 ? 0 : 512;
            }
            return 2048;
        }
    }

    public interface c {
        SparseArray<i0> createInitialPayloadReaders();

        @Nullable
        i0 createPayloadReader(int i10, b bVar);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f62608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f62609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f62610c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f62611d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f62612e;

        public d(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }

        private void a() {
            if (this.f62611d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void generateNewId() {
            int i10 = this.f62611d;
            this.f62611d = i10 == Integer.MIN_VALUE ? this.f62609b : i10 + this.f62610c;
            this.f62612e = this.f62608a + this.f62611d;
        }

        public String getFormatId() {
            a();
            return this.f62612e;
        }

        public int getTrackId() {
            a();
            return this.f62611d;
        }

        public d(int i10, int i11, int i12) {
            String str;
            if (i10 != Integer.MIN_VALUE) {
                str = i10 + "/";
            } else {
                str = "";
            }
            this.f62608a = str;
            this.f62609b = i11;
            this.f62610c = i12;
            this.f62611d = Integer.MIN_VALUE;
            this.f62612e = "";
        }
    }

    void consume(io.bidmachine.media3.common.util.v vVar, int i10) throws ParserException;

    void init(TimestampAdjuster timestampAdjuster, e8.g gVar, d dVar);

    void seek();
}
