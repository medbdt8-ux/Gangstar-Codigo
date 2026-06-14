package io.didomi.sdk;

import io.didomi.sdk.ob;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class pb implements ob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f67240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f67241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final List<a> f67242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f67243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final ob.a f67244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f67245f;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final CharSequence f67246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final w1 f67247b;

        public a(@NotNull CharSequence name, @NotNull w1 dataProcessing) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(dataProcessing, "dataProcessing");
            this.f67246a = name;
            this.f67247b = dataProcessing;
        }

        @NotNull
        public final w1 a() {
            return this.f67247b;
        }

        @NotNull
        public final CharSequence b() {
            return this.f67246a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f67246a, aVar.f67246a) && Intrinsics.areEqual(this.f67247b, aVar.f67247b);
        }

        public int hashCode() {
            return (this.f67246a.hashCode() * 31) + this.f67247b.hashCode();
        }

        @NotNull
        public String toString() {
            CharSequence charSequence = this.f67246a;
            return "DataProcessingItem(name=" + ((Object) charSequence) + ", dataProcessing=" + this.f67247b + ")";
        }
    }

    public pb(@NotNull String sectionDescription, @NotNull String dataProcessingAccessibilityAction, @NotNull List<a> dataProcessingList) {
        Intrinsics.checkNotNullParameter(sectionDescription, "sectionDescription");
        Intrinsics.checkNotNullParameter(dataProcessingAccessibilityAction, "dataProcessingAccessibilityAction");
        Intrinsics.checkNotNullParameter(dataProcessingList, "dataProcessingList");
        this.f67240a = sectionDescription;
        this.f67241b = dataProcessingAccessibilityAction;
        this.f67242c = dataProcessingList;
        this.f67243d = -4L;
        this.f67244e = ob.a.f67029a;
        this.f67245f = true;
    }

    @Override // io.didomi.sdk.ob
    @NotNull
    public ob.a a() {
        return this.f67244e;
    }

    @Override // io.didomi.sdk.ob
    public boolean c() {
        return this.f67245f;
    }

    @NotNull
    public final String d() {
        return this.f67241b;
    }

    @NotNull
    public final List<a> e() {
        return this.f67242c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb)) {
            return false;
        }
        pb pbVar = (pb) obj;
        return Intrinsics.areEqual(this.f67240a, pbVar.f67240a) && Intrinsics.areEqual(this.f67241b, pbVar.f67241b) && Intrinsics.areEqual(this.f67242c, pbVar.f67242c);
    }

    @NotNull
    public final String f() {
        return this.f67240a;
    }

    @Override // io.didomi.sdk.ob
    public long getId() {
        return this.f67243d;
    }

    public int hashCode() {
        return (((this.f67240a.hashCode() * 31) + this.f67241b.hashCode()) * 31) + this.f67242c.hashCode();
    }

    @NotNull
    public String toString() {
        return "PurposeDisplayAdditionalDataProcessing(sectionDescription=" + this.f67240a + ", dataProcessingAccessibilityAction=" + this.f67241b + ", dataProcessingList=" + this.f67242c + ")";
    }
}
