package io.bidmachine.analytics.internal.g;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f55940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f55941c;

    public enum a {
        UNKNOWN,
        MONITOR_INVALID,
        MONITOR_NO_CONTENT,
        MONITOR_BAD_CONTENT,
        READER_INVALID,
        READER_NO_CONTENT,
        READER_BAD_CONTENT,
        READER_NO_ACCESS
    }

    public e(String str, a aVar, String str2) {
        this.f55939a = str;
        this.f55940b = aVar;
        this.f55941c = str2;
    }

    public final String a() {
        return this.f55939a;
    }

    public final String b() {
        return this.f55941c;
    }

    public final a c() {
        return this.f55940b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f55939a, eVar.f55939a) && this.f55940b == eVar.f55940b && Intrinsics.areEqual(this.f55941c, eVar.f55941c);
    }

    public int hashCode() {
        return (((this.f55939a.hashCode() * 31) + this.f55940b.hashCode()) * 31) + this.f55941c.hashCode();
    }

    public String toString() {
        return "TrackerError(name=" + this.f55939a + ", type=" + this.f55940b + ", reason=" + this.f55941c + ')';
    }

    public /* synthetic */ e(String str, a aVar, String str2, int i10, l lVar) {
        this(str, aVar, (i10 & 4) != 0 ? "" : str2);
    }
}
