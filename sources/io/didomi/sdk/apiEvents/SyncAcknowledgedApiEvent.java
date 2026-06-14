package io.didomi.sdk.apiEvents;

import androidx.annotation.Keep;
import io.didomi.sdk.d2;
import io.didomi.sdk.i;
import io.didomi.sdk.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class SyncAcknowledgedApiEvent implements i {

    @Nullable
    private final k parameters;
    private final float rate;

    @NotNull
    private final Source source;

    @NotNull
    private final String timestamp;

    @NotNull
    private final String type;

    @NotNull
    private final User user;

    public SyncAcknowledgedApiEvent(@NotNull String type, @NotNull String timestamp, float f10, @NotNull User user, @NotNull Source source, @Nullable k kVar) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        this.type = type;
        this.timestamp = timestamp;
        this.rate = f10;
        this.user = user;
        this.source = source;
        this.parameters = kVar;
    }

    public static /* synthetic */ SyncAcknowledgedApiEvent copy$default(SyncAcknowledgedApiEvent syncAcknowledgedApiEvent, String str, String str2, float f10, User user, Source source, k kVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = syncAcknowledgedApiEvent.type;
        }
        if ((i10 & 2) != 0) {
            str2 = syncAcknowledgedApiEvent.timestamp;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            f10 = syncAcknowledgedApiEvent.rate;
        }
        float f11 = f10;
        if ((i10 & 8) != 0) {
            user = syncAcknowledgedApiEvent.user;
        }
        User user2 = user;
        if ((i10 & 16) != 0) {
            source = syncAcknowledgedApiEvent.source;
        }
        Source source2 = source;
        if ((i10 & 32) != 0) {
            kVar = syncAcknowledgedApiEvent.parameters;
        }
        return syncAcknowledgedApiEvent.copy(str, str3, f11, user2, source2, kVar);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.timestamp;
    }

    public final float component3() {
        return this.rate;
    }

    @NotNull
    public final User component4() {
        return this.user;
    }

    @NotNull
    public final Source component5() {
        return this.source;
    }

    @Nullable
    public final k component6() {
        return this.parameters;
    }

    @NotNull
    public final SyncAcknowledgedApiEvent copy(@NotNull String type, @NotNull String timestamp, float f10, @NotNull User user, @NotNull Source source, @Nullable k kVar) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        return new SyncAcknowledgedApiEvent(type, timestamp, f10, user, source, kVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SyncAcknowledgedApiEvent)) {
            return false;
        }
        SyncAcknowledgedApiEvent syncAcknowledgedApiEvent = (SyncAcknowledgedApiEvent) obj;
        return Intrinsics.areEqual(this.type, syncAcknowledgedApiEvent.type) && Intrinsics.areEqual(this.timestamp, syncAcknowledgedApiEvent.timestamp) && Float.compare(this.rate, syncAcknowledgedApiEvent.rate) == 0 && Intrinsics.areEqual(this.user, syncAcknowledgedApiEvent.user) && Intrinsics.areEqual(this.source, syncAcknowledgedApiEvent.source) && Intrinsics.areEqual(this.parameters, syncAcknowledgedApiEvent.parameters);
    }

    @Nullable
    public k getParameters() {
        return this.parameters;
    }

    @Override // io.didomi.sdk.i
    public float getRate() {
        return this.rate;
    }

    @NotNull
    public Source getSource() {
        return this.source;
    }

    @NotNull
    public String getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public String getType() {
        return this.type;
    }

    @Override // io.didomi.sdk.i
    @NotNull
    public User getUser() {
        return this.user;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.type.hashCode() * 31) + this.timestamp.hashCode()) * 31) + Float.hashCode(this.rate)) * 31) + this.user.hashCode()) * 31) + this.source.hashCode()) * 31;
        k kVar = this.parameters;
        return iHashCode + (kVar == null ? 0 : kVar.hashCode());
    }

    @NotNull
    public String toString() {
        return "SyncAcknowledgedApiEvent(type=" + this.type + ", timestamp=" + this.timestamp + ", rate=" + this.rate + ", user=" + this.user + ", source=" + this.source + ", parameters=" + this.parameters + ")";
    }

    public /* synthetic */ SyncAcknowledgedApiEvent(String str, String str2, float f10, User user, Source source, k kVar, int i10, l lVar) {
        this((i10 & 1) != 0 ? "sync.acknowledged" : str, (i10 & 2) != 0 ? String.valueOf(d2.f65521a.b()) : str2, (i10 & 4) != 0 ? 1.0f : f10, user, source, (i10 & 32) != 0 ? null : kVar);
    }
}
