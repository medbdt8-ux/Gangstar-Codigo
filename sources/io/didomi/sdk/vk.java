package io.didomi.sdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class vk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f68243a;

    public vk() {
        this(false, 1, null);
    }

    public final boolean a() {
        return this.f68243a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vk) && this.f68243a == ((vk) obj).f68243a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f68243a);
    }

    @NotNull
    public String toString() {
        return "UIStateRepository(noticeWasHidden=" + this.f68243a + ")";
    }

    public vk(boolean z10) {
        this.f68243a = z10;
    }

    public final void a(boolean z10) {
        this.f68243a = z10;
    }

    public /* synthetic */ vk(boolean z10, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? false : z10);
    }
}
