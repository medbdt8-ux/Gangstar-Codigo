package com.moloco.sdk.acm.db;

import androidx.room.Entity;
import androidx.room.TypeConverters;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@TypeConverters({a.class})
@Entity(tableName = "events")
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f47710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f47712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f47713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f47714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f47715f;

    public b(long j10, @NotNull String name, long j11, @NotNull c eventType, @Nullable Long l10, @NotNull List<String> tags) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.f47710a = j10;
        this.f47711b = name;
        this.f47712c = j11;
        this.f47713d = eventType;
        this.f47714e = l10;
        this.f47715f = tags;
    }

    public final long a() {
        return this.f47710a;
    }

    @NotNull
    public final String b() {
        return this.f47711b;
    }

    public final long c() {
        return this.f47712c;
    }

    @NotNull
    public final c d() {
        return this.f47713d;
    }

    @Nullable
    public final Long e() {
        return this.f47714e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f47710a == bVar.f47710a && Intrinsics.areEqual(this.f47711b, bVar.f47711b) && this.f47712c == bVar.f47712c && this.f47713d == bVar.f47713d && Intrinsics.areEqual(this.f47714e, bVar.f47714e) && Intrinsics.areEqual(this.f47715f, bVar.f47715f);
    }

    @NotNull
    public final List<String> f() {
        return this.f47715f;
    }

    @Nullable
    public final Long g() {
        return this.f47714e;
    }

    @NotNull
    public final c h() {
        return this.f47713d;
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.f47710a) * 31) + this.f47711b.hashCode()) * 31) + Long.hashCode(this.f47712c)) * 31) + this.f47713d.hashCode()) * 31;
        Long l10 = this.f47714e;
        return ((iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31) + this.f47715f.hashCode();
    }

    public final long i() {
        return this.f47710a;
    }

    @NotNull
    public final String j() {
        return this.f47711b;
    }

    @NotNull
    public final List<String> k() {
        return this.f47715f;
    }

    public final long l() {
        return this.f47712c;
    }

    @NotNull
    public String toString() {
        return "EventEntity(id=" + this.f47710a + ", name=" + this.f47711b + ", timestamp=" + this.f47712c + ", eventType=" + this.f47713d + ", data=" + this.f47714e + ", tags=" + this.f47715f + ')';
    }

    @NotNull
    public final b a(long j10, @NotNull String name, long j11, @NotNull c eventType, @Nullable Long l10, @NotNull List<String> tags) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(tags, "tags");
        return new b(j10, name, j11, eventType, l10, tags);
    }

    public /* synthetic */ b(long j10, String str, long j11, c cVar, Long l10, List list, int i10, l lVar) {
        this((i10 & 1) != 0 ? 0L : j10, str, j11, cVar, (i10 & 16) != 0 ? null : l10, (i10 & 32) != 0 ? b0.emptyList() : list);
    }
}
