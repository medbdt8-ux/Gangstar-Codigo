package io.ktor.sse;

import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ra.a;

/* JADX INFO: loaded from: classes10.dex */
public final class TypedServerSentEvent<T> implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f69800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f69801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f69802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f69803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f69804e;

    public TypedServerSentEvent() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TypedServerSentEvent copy$default(TypedServerSentEvent typedServerSentEvent, Object obj, String str, String str2, Long l10, String str3, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = typedServerSentEvent.f69800a;
        }
        if ((i10 & 2) != 0) {
            str = typedServerSentEvent.f69801b;
        }
        String str4 = str;
        if ((i10 & 4) != 0) {
            str2 = typedServerSentEvent.f69802c;
        }
        String str5 = str2;
        if ((i10 & 8) != 0) {
            l10 = typedServerSentEvent.f69803d;
        }
        Long l11 = l10;
        if ((i10 & 16) != 0) {
            str3 = typedServerSentEvent.f69804e;
        }
        return typedServerSentEvent.copy(obj, str4, str5, l11, str3);
    }

    @Nullable
    public final T component1() {
        return (T) this.f69800a;
    }

    @Nullable
    public final String component2() {
        return this.f69801b;
    }

    @Nullable
    public final String component3() {
        return this.f69802c;
    }

    @Nullable
    public final Long component4() {
        return this.f69803d;
    }

    @Nullable
    public final String component5() {
        return this.f69804e;
    }

    @NotNull
    public final TypedServerSentEvent<T> copy(@Nullable T t10, @Nullable String str, @Nullable String str2, @Nullable Long l10, @Nullable String str3) {
        return new TypedServerSentEvent<>(t10, str, str2, l10, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypedServerSentEvent)) {
            return false;
        }
        TypedServerSentEvent typedServerSentEvent = (TypedServerSentEvent) obj;
        return Intrinsics.areEqual(this.f69800a, typedServerSentEvent.f69800a) && Intrinsics.areEqual(this.f69801b, typedServerSentEvent.f69801b) && Intrinsics.areEqual(this.f69802c, typedServerSentEvent.f69802c) && Intrinsics.areEqual(this.f69803d, typedServerSentEvent.f69803d) && Intrinsics.areEqual(this.f69804e, typedServerSentEvent.f69804e);
    }

    @Override // ra.a
    @Nullable
    public String getComments() {
        return this.f69804e;
    }

    @Override // ra.a
    @Nullable
    public T getData() {
        return (T) this.f69800a;
    }

    @Override // ra.a
    @Nullable
    public String getEvent() {
        return this.f69801b;
    }

    @Override // ra.a
    @Nullable
    public String getId() {
        return this.f69802c;
    }

    @Override // ra.a
    @Nullable
    public Long getRetry() {
        return this.f69803d;
    }

    public int hashCode() {
        Object obj = this.f69800a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        String str = this.f69801b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f69802c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l10 = this.f69803d;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str3 = this.f69804e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TypedServerSentEvent(data=" + this.f69800a + ", event=" + this.f69801b + ", id=" + this.f69802c + ", retry=" + this.f69803d + ", comments=" + this.f69804e + ')';
    }

    public TypedServerSentEvent(@Nullable T t10, @Nullable String str, @Nullable String str2, @Nullable Long l10, @Nullable String str3) {
        this.f69800a = t10;
        this.f69801b = str;
        this.f69802c = str2;
        this.f69803d = l10;
        this.f69804e = str3;
    }

    @NotNull
    public final String toString(@NotNull l serializer) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        T data = getData();
        return ServerSentEventKt.b(data != null ? (String) serializer.invoke(data) : null, getEvent(), getId(), getRetry(), getComments());
    }

    public /* synthetic */ TypedServerSentEvent(Object obj, String str, String str2, Long l10, String str3, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : str3);
    }
}
