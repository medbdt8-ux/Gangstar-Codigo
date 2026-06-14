package io.ktor.sse;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ra.a;

/* JADX INFO: loaded from: classes10.dex */
public final class ServerSentEvent implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f69795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f69796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f69797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f69798e;

    public ServerSentEvent() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ ServerSentEvent copy$default(ServerSentEvent serverSentEvent, String str, String str2, String str3, Long l10, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = serverSentEvent.f69794a;
        }
        if ((i10 & 2) != 0) {
            str2 = serverSentEvent.f69795b;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = serverSentEvent.f69796c;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            l10 = serverSentEvent.f69797d;
        }
        Long l11 = l10;
        if ((i10 & 16) != 0) {
            str4 = serverSentEvent.f69798e;
        }
        return serverSentEvent.copy(str, str5, str6, l11, str4);
    }

    @Nullable
    public final String component1() {
        return this.f69794a;
    }

    @Nullable
    public final String component2() {
        return this.f69795b;
    }

    @Nullable
    public final String component3() {
        return this.f69796c;
    }

    @Nullable
    public final Long component4() {
        return this.f69797d;
    }

    @Nullable
    public final String component5() {
        return this.f69798e;
    }

    @NotNull
    public final ServerSentEvent copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Long l10, @Nullable String str4) {
        return new ServerSentEvent(str, str2, str3, l10, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerSentEvent)) {
            return false;
        }
        ServerSentEvent serverSentEvent = (ServerSentEvent) obj;
        return Intrinsics.areEqual(this.f69794a, serverSentEvent.f69794a) && Intrinsics.areEqual(this.f69795b, serverSentEvent.f69795b) && Intrinsics.areEqual(this.f69796c, serverSentEvent.f69796c) && Intrinsics.areEqual(this.f69797d, serverSentEvent.f69797d) && Intrinsics.areEqual(this.f69798e, serverSentEvent.f69798e);
    }

    @Override // ra.a
    @Nullable
    public String getComments() {
        return this.f69798e;
    }

    @Override // ra.a
    @Nullable
    public String getEvent() {
        return this.f69795b;
    }

    @Override // ra.a
    @Nullable
    public String getId() {
        return this.f69796c;
    }

    @Override // ra.a
    @Nullable
    public Long getRetry() {
        return this.f69797d;
    }

    public int hashCode() {
        String str = this.f69794a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f69795b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f69796c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l10 = this.f69797d;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str4 = this.f69798e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return ServerSentEventKt.b(getData(), getEvent(), getId(), getRetry(), getComments());
    }

    public ServerSentEvent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Long l10, @Nullable String str4) {
        this.f69794a = str;
        this.f69795b = str2;
        this.f69796c = str3;
        this.f69797d = l10;
        this.f69798e = str4;
    }

    @Override // ra.a
    @Nullable
    public String getData() {
        return this.f69794a;
    }

    public /* synthetic */ ServerSentEvent(String str, String str2, String str3, Long l10, String str4, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : str4);
    }
}
