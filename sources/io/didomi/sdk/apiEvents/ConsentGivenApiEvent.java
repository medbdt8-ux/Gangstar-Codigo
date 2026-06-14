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
public final class ConsentGivenApiEvent implements i {

    @Nullable
    private final ConsentGivenApiEventParameters parameters;
    private final float rate;

    @NotNull
    private final Source source;

    @NotNull
    private final String timestamp;

    @NotNull
    private final String type;

    @NotNull
    private final User user;

    public ConsentGivenApiEvent(@NotNull String type, @NotNull String timestamp, float f10, @NotNull User user, @NotNull Source source, @Nullable ConsentGivenApiEventParameters consentGivenApiEventParameters) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        this.type = type;
        this.timestamp = timestamp;
        this.rate = f10;
        this.user = user;
        this.source = source;
        this.parameters = consentGivenApiEventParameters;
    }

    public static /* synthetic */ ConsentGivenApiEvent copy$default(ConsentGivenApiEvent consentGivenApiEvent, String str, String str2, float f10, User user, Source source, ConsentGivenApiEventParameters consentGivenApiEventParameters, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = consentGivenApiEvent.type;
        }
        if ((i10 & 2) != 0) {
            str2 = consentGivenApiEvent.timestamp;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            f10 = consentGivenApiEvent.rate;
        }
        float f11 = f10;
        if ((i10 & 8) != 0) {
            user = consentGivenApiEvent.user;
        }
        User user2 = user;
        if ((i10 & 16) != 0) {
            source = consentGivenApiEvent.source;
        }
        Source source2 = source;
        if ((i10 & 32) != 0) {
            consentGivenApiEventParameters = consentGivenApiEvent.parameters;
        }
        return consentGivenApiEvent.copy(str, str3, f11, user2, source2, consentGivenApiEventParameters);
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
    public final ConsentGivenApiEventParameters component6() {
        return this.parameters;
    }

    @NotNull
    public final ConsentGivenApiEvent copy(@NotNull String type, @NotNull String timestamp, float f10, @NotNull User user, @NotNull Source source, @Nullable ConsentGivenApiEventParameters consentGivenApiEventParameters) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        return new ConsentGivenApiEvent(type, timestamp, f10, user, source, consentGivenApiEventParameters);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsentGivenApiEvent)) {
            return false;
        }
        ConsentGivenApiEvent consentGivenApiEvent = (ConsentGivenApiEvent) obj;
        return Intrinsics.areEqual(this.type, consentGivenApiEvent.type) && Intrinsics.areEqual(this.timestamp, consentGivenApiEvent.timestamp) && Float.compare(this.rate, consentGivenApiEvent.rate) == 0 && Intrinsics.areEqual(this.user, consentGivenApiEvent.user) && Intrinsics.areEqual(this.source, consentGivenApiEvent.source) && Intrinsics.areEqual(this.parameters, consentGivenApiEvent.parameters);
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
        ConsentGivenApiEventParameters consentGivenApiEventParameters = this.parameters;
        return iHashCode + (consentGivenApiEventParameters == null ? 0 : consentGivenApiEventParameters.hashCode());
    }

    @NotNull
    public String toString() {
        return "ConsentGivenApiEvent(type=" + this.type + ", timestamp=" + this.timestamp + ", rate=" + this.rate + ", user=" + this.user + ", source=" + this.source + ", parameters=" + this.parameters + ")";
    }

    @Nullable
    /* JADX INFO: renamed from: getParameters, reason: merged with bridge method [inline-methods] */
    public ConsentGivenApiEventParameters m8053getParameters() {
        return this.parameters;
    }

    public /* synthetic */ ConsentGivenApiEvent(String str, String str2, float f10, User user, Source source, ConsentGivenApiEventParameters consentGivenApiEventParameters, int i10, l lVar) {
        this((i10 & 1) != 0 ? "consent.given" : str, (i10 & 2) != 0 ? String.valueOf(d2.f65521a.b()) : str2, (i10 & 4) != 0 ? 1.0f : f10, user, source, consentGivenApiEventParameters);
    }
}
