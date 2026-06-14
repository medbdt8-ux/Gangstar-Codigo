package androidx.privacysandbox.ads.adservices.appsetid;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AppSetId {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int SCOPE_APP = 1;
    public static final int SCOPE_DEVELOPER = 2;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NotNull
    private final String f4433id;
    private final int scope;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    public AppSetId(@NotNull String id2, int i10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.f4433id = id2;
        this.scope = i10;
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException("Scope undefined.");
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppSetId)) {
            return false;
        }
        AppSetId appSetId = (AppSetId) obj;
        return Intrinsics.areEqual(this.f4433id, appSetId.f4433id) && this.scope == appSetId.scope;
    }

    @NotNull
    public final String getId() {
        return this.f4433id;
    }

    public final int getScope() {
        return this.scope;
    }

    public int hashCode() {
        return (this.f4433id.hashCode() * 31) + Integer.hashCode(this.scope);
    }

    @NotNull
    public String toString() {
        return "AppSetId: id=" + this.f4433id + ", scope=" + (this.scope == 1 ? "SCOPE_APP" : "SCOPE_DEVELOPER");
    }
}
