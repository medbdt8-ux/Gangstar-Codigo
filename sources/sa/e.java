package sa;

import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f82541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f82542c;

    public e(@NotNull String key, @NotNull l serialize, @NotNull l deserialize) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(serialize, "serialize");
        Intrinsics.checkNotNullParameter(deserialize, "deserialize");
        this.f82540a = key;
        this.f82541b = serialize;
        this.f82542c = deserialize;
    }

    @NotNull
    public final l getDeserialize$ktor_utils() {
        return this.f82542c;
    }

    @NotNull
    public final String getKey$ktor_utils() {
        return this.f82540a;
    }

    @NotNull
    public final l getSerialize$ktor_utils() {
        return this.f82541b;
    }
}
