package io.ktor.http;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class CacheControl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Visibility f69252a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Visibility {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Visibility f69253a = new Visibility("Public", 0, "public");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Visibility f69254b = new Visibility("Private", 1, "private");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ Visibility[] f69255c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ kc.a f69256e;

        @NotNull
        private final String headerValue;

        static {
            Visibility[] visibilityArrD = d();
            f69255c = visibilityArrD;
            f69256e = EnumEntriesKt.enumEntries(visibilityArrD);
        }

        private Visibility(String str, int i10, String str2) {
            this.headerValue = str2;
        }

        private static final /* synthetic */ Visibility[] d() {
            return new Visibility[]{f69253a, f69254b};
        }

        @NotNull
        public static kc.a getEntries() {
            return f69256e;
        }

        public static Visibility valueOf(String str) {
            return (Visibility) Enum.valueOf(Visibility.class, str);
        }

        public static Visibility[] values() {
            return (Visibility[]) f69255c.clone();
        }

        @NotNull
        public final String getHeaderValue$ktor_http() {
            return this.headerValue;
        }
    }

    public CacheControl(@Nullable Visibility visibility) {
        this.f69252a = visibility;
    }

    @Nullable
    public final Visibility getVisibility() {
        return this.f69252a;
    }
}
