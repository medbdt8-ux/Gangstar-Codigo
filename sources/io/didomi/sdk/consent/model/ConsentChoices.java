package io.didomi.sdk.consent.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.ironsource.X1;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class ConsentChoices {

    @SerializedName(X1.f36027e)
    @Nullable
    private final Collection<String> disabled;

    @SerializedName("enabled")
    @Nullable
    private final Collection<String> enabled;

    public ConsentChoices(@Nullable Collection<String> collection, @Nullable Collection<String> collection2) {
        this.enabled = collection;
        this.disabled = collection2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConsentChoices copy$default(ConsentChoices consentChoices, Collection collection, Collection collection2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            collection = consentChoices.enabled;
        }
        if ((i10 & 2) != 0) {
            collection2 = consentChoices.disabled;
        }
        return consentChoices.copy(collection, collection2);
    }

    @Nullable
    public final Collection<String> component1() {
        return this.enabled;
    }

    @Nullable
    public final Collection<String> component2() {
        return this.disabled;
    }

    @NotNull
    public final ConsentChoices copy(@Nullable Collection<String> collection, @Nullable Collection<String> collection2) {
        return new ConsentChoices(collection, collection2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsentChoices)) {
            return false;
        }
        ConsentChoices consentChoices = (ConsentChoices) obj;
        return Intrinsics.areEqual(this.enabled, consentChoices.enabled) && Intrinsics.areEqual(this.disabled, consentChoices.disabled);
    }

    @Nullable
    public final Collection<String> getDisabled() {
        return this.disabled;
    }

    @Nullable
    public final Collection<String> getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        Collection<String> collection = this.enabled;
        int iHashCode = (collection == null ? 0 : collection.hashCode()) * 31;
        Collection<String> collection2 = this.disabled;
        return iHashCode + (collection2 != null ? collection2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConsentChoices(enabled=" + this.enabled + ", disabled=" + this.disabled + ")";
    }
}
