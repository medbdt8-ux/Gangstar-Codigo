package com.audiomob.sdk.managers;

import com.audiomob.sdk.data.models.InternalAudioAd;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CacheResult {

    public static final class Failure extends CacheResult {

        @NotNull
        private final String adUnit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(@NotNull String adUnit) {
            super(null);
            Intrinsics.checkNotNullParameter(adUnit, "adUnit");
            this.adUnit = adUnit;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = failure.adUnit;
            }
            return failure.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.adUnit;
        }

        @NotNull
        public final Failure copy(@NotNull String adUnit) {
            Intrinsics.checkNotNullParameter(adUnit, "adUnit");
            return new Failure(adUnit);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Failure) && Intrinsics.areEqual(this.adUnit, ((Failure) obj).adUnit);
        }

        @NotNull
        public final String getAdUnit() {
            return this.adUnit;
        }

        public int hashCode() {
            return this.adUnit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(adUnit=" + this.adUnit + ')';
        }
    }

    public static final class FrequencyCapReached extends CacheResult {

        @NotNull
        private final String adUnit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FrequencyCapReached(@NotNull String adUnit) {
            super(null);
            Intrinsics.checkNotNullParameter(adUnit, "adUnit");
            this.adUnit = adUnit;
        }

        public static /* synthetic */ FrequencyCapReached copy$default(FrequencyCapReached frequencyCapReached, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = frequencyCapReached.adUnit;
            }
            return frequencyCapReached.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.adUnit;
        }

        @NotNull
        public final FrequencyCapReached copy(@NotNull String adUnit) {
            Intrinsics.checkNotNullParameter(adUnit, "adUnit");
            return new FrequencyCapReached(adUnit);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FrequencyCapReached) && Intrinsics.areEqual(this.adUnit, ((FrequencyCapReached) obj).adUnit);
        }

        @NotNull
        public final String getAdUnit() {
            return this.adUnit;
        }

        public int hashCode() {
            return this.adUnit.hashCode();
        }

        @NotNull
        public String toString() {
            return "FrequencyCapReached(adUnit=" + this.adUnit + ')';
        }
    }

    public static final class Success extends CacheResult {

        @NotNull
        private final String adUnit;

        @Nullable
        private final List<InternalAudioAd> audioAds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull String adUnit, @Nullable List<InternalAudioAd> list) {
            super(null);
            Intrinsics.checkNotNullParameter(adUnit, "adUnit");
            this.adUnit = adUnit;
            this.audioAds = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, String str, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = success.adUnit;
            }
            if ((i10 & 2) != 0) {
                list = success.audioAds;
            }
            return success.copy(str, list);
        }

        @NotNull
        public final String component1() {
            return this.adUnit;
        }

        @Nullable
        public final List<InternalAudioAd> component2() {
            return this.audioAds;
        }

        @NotNull
        public final Success copy(@NotNull String adUnit, @Nullable List<InternalAudioAd> list) {
            Intrinsics.checkNotNullParameter(adUnit, "adUnit");
            return new Success(adUnit, list);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            Success success = (Success) obj;
            return Intrinsics.areEqual(this.adUnit, success.adUnit) && Intrinsics.areEqual(this.audioAds, success.audioAds);
        }

        @NotNull
        public final String getAdUnit() {
            return this.adUnit;
        }

        @Nullable
        public final List<InternalAudioAd> getAudioAds() {
            return this.audioAds;
        }

        public int hashCode() {
            int iHashCode = this.adUnit.hashCode() * 31;
            List<InternalAudioAd> list = this.audioAds;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Success(adUnit=" + this.adUnit + ", audioAds=" + this.audioAds + ')';
        }
    }

    public /* synthetic */ CacheResult(kotlin.jvm.internal.l lVar) {
        this();
    }

    private CacheResult() {
    }
}
