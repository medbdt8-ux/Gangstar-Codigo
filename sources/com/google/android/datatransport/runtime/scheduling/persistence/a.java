package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.c;

/* JADX INFO: loaded from: classes5.dex */
final class a extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f20947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f20948f;

    static final class b extends c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f20949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f20950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f20951c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f20952d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f20953e;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.c.a
        c a() {
            String str = "";
            if (this.f20949a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f20950b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f20951c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f20952d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f20953e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new a(this.f20949a.longValue(), this.f20950b.intValue(), this.f20951c.intValue(), this.f20952d.longValue(), this.f20953e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.c.a
        c.a b(int i10) {
            this.f20951c = Integer.valueOf(i10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.c.a
        c.a c(long j10) {
            this.f20952d = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.c.a
        c.a d(int i10) {
            this.f20950b = Integer.valueOf(i10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.c.a
        c.a e(int i10) {
            this.f20953e = Integer.valueOf(i10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.c.a
        c.a f(long j10) {
            this.f20949a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    int b() {
        return this.f20946d;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    long c() {
        return this.f20947e;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    int d() {
        return this.f20945c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    int e() {
        return this.f20948f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f20944b == cVar.f() && this.f20945c == cVar.d() && this.f20946d == cVar.b() && this.f20947e == cVar.c() && this.f20948f == cVar.e();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    long f() {
        return this.f20944b;
    }

    public int hashCode() {
        long j10 = this.f20944b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f20945c) * 1000003) ^ this.f20946d) * 1000003;
        long j11 = this.f20947e;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f20948f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f20944b + ", loadBatchSize=" + this.f20945c + ", criticalSectionEnterTimeoutMs=" + this.f20946d + ", eventCleanUpAge=" + this.f20947e + ", maxBlobByteSizePerRow=" + this.f20948f + "}";
    }

    private a(long j10, int i10, int i11, long j11, int i12) {
        this.f20944b = j10;
        this.f20945c = i10;
        this.f20946d = i11;
        this.f20947e = j11;
        this.f20948f = i12;
    }
}
