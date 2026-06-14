package io.didomi.sdk.apiEvents;

import androidx.annotation.Keep;
import io.didomi.sdk.d2;
import io.didomi.sdk.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class ConsentAskedApiEvent implements i {

    @Nullable
    private final ConsentAskedApiEventParameters parameters;
    private final float rate;

    @NotNull
    private final Source source;

    @NotNull
    private final String timestamp;

    @NotNull
    private final String type;

    @NotNull
    private final User user;

    public ConsentAskedApiEvent(@NotNull String type, @NotNull String timestamp, float f10, @NotNull User user, @NotNull Source source, @Nullable ConsentAskedApiEventParameters consentAskedApiEventParameters) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        this.type = type;
        this.timestamp = timestamp;
        this.rate = f10;
        this.user = user;
        this.source = source;
        this.parameters = consentAskedApiEventParameters;
    }

    public static /* synthetic */ ConsentAskedApiEvent copy$default(ConsentAskedApiEvent consentAskedApiEvent, String str, String str2, float f10, User user, Source source, ConsentAskedApiEventParameters consentAskedApiEventParameters, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = consentAskedApiEvent.type;
        }
        if ((i10 & 2) != 0) {
            str2 = consentAskedApiEvent.timestamp;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            f10 = consentAskedApiEvent.rate;
        }
        float f11 = f10;
        if ((i10 & 8) != 0) {
            user = consentAskedApiEvent.user;
        }
        User user2 = user;
        if ((i10 & 16) != 0) {
            source = consentAskedApiEvent.source;
        }
        Source source2 = source;
        if ((i10 & 32) != 0) {
            consentAskedApiEventParameters = consentAskedApiEvent.parameters;
        }
        return consentAskedApiEvent.copy(str, str3, f11, user2, source2, consentAskedApiEventParameters);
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
    public final ConsentAskedApiEventParameters component6() {
        return this.parameters;
    }

    @NotNull
    public final ConsentAskedApiEvent copy(@NotNull String type, @NotNull String timestamp, float f10, @NotNull User user, @NotNull Source source, @Nullable ConsentAskedApiEventParameters consentAskedApiEventParameters) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        return new ConsentAskedApiEvent(type, timestamp, f10, user, source, consentAskedApiEventParameters);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsentAskedApiEvent)) {
            return false;
        }
        ConsentAskedApiEvent consentAskedApiEvent = (ConsentAskedApiEvent) obj;
        return Intrinsics.areEqual(this.type, consentAskedApiEvent.type) && Intrinsics.areEqual(this.timestamp, consentAskedApiEvent.timestamp) && Float.compare(this.rate, consentAskedApiEvent.rate) == 0 && Intrinsics.areEqual(this.user, consentAskedApiEvent.user) && Intrinsics.areEqual(this.source, consentAskedApiEvent.source) && Intrinsics.areEqual(this.parameters, consentAskedApiEvent.parameters);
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
        ConsentAskedApiEventParameters consentAskedApiEventParameters = this.parameters;
        return iHashCode + (consentAskedApiEventParameters == null ? 0 : consentAskedApiEventParameters.hashCode());
    }

    @NotNull
    public String toString() {
        return "ConsentAskedApiEvent(type=" + this.type + ", timestamp=" + this.timestamp + ", rate=" + this.rate + ", user=" + this.user + ", source=" + this.source + ", parameters=" + this.parameters + ")";
    }

    @Nullable
    /* JADX INFO: renamed from: getParameters, reason: merged with bridge method [inline-methods] */
    public ConsentAskedApiEventParameters m8052getParameters() {
        return this.parameters;
    }

    public /* synthetic */ ConsentAskedApiEvent(String str, String str2, float f10, User user, Source source, ConsentAskedApiEventParameters consentAskedApiEventParameters, int i10, l lVar) {
        this((i10 & 1) != 0 ? "consent.asked" : str, (i10 & 2) != 0 ? String.valueOf(d2.f65521a.b()) : str2, (i10 & 4) != 0 ? 0.2f : f10, user, source, consentAskedApiEventParameters);
    }
}
