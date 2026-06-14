package androidx.activity;

import android.content.res.Resources;
import androidx.annotation.ColorInt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class SystemBarStyle {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int darkScrim;

    @NotNull
    private final oc.l detectDarkMode;
    private final int lightScrim;
    private final int nightMode;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        public static /* synthetic */ SystemBarStyle auto$default(Companion companion, int i10, int i11, oc.l lVar, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                lVar = new oc.l() { // from class: androidx.activity.SystemBarStyle$Companion$auto$1
                    @Override // oc.l
                    public final Boolean invoke(Resources resources) {
                        Intrinsics.checkNotNullParameter(resources, "resources");
                        return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
                    }
                };
            }
            return companion.auto(i10, i11, lVar);
        }

        @NotNull
        public final SystemBarStyle auto(@ColorInt int i10, @ColorInt int i11) {
            return auto$default(this, i10, i11, null, 4, null);
        }

        @NotNull
        public final SystemBarStyle dark(@ColorInt int i10) {
            return new SystemBarStyle(i10, i10, 2, new oc.l() { // from class: androidx.activity.SystemBarStyle$Companion$dark$1
                @Override // oc.l
                public final Boolean invoke(Resources resources) {
                    Intrinsics.checkNotNullParameter(resources, "<anonymous parameter 0>");
                    return Boolean.TRUE;
                }
            }, null);
        }

        @NotNull
        public final SystemBarStyle light(@ColorInt int i10, @ColorInt int i11) {
            return new SystemBarStyle(i10, i11, 1, new oc.l() { // from class: androidx.activity.SystemBarStyle$Companion$light$1
                @Override // oc.l
                public final Boolean invoke(Resources resources) {
                    Intrinsics.checkNotNullParameter(resources, "<anonymous parameter 0>");
                    return Boolean.FALSE;
                }
            }, null);
        }

        private Companion() {
        }

        @NotNull
        public final SystemBarStyle auto(@ColorInt int i10, @ColorInt int i11, @NotNull oc.l detectDarkMode) {
            Intrinsics.checkNotNullParameter(detectDarkMode, "detectDarkMode");
            return new SystemBarStyle(i10, i11, 0, detectDarkMode, null);
        }
    }

    public /* synthetic */ SystemBarStyle(int i10, int i11, int i12, oc.l lVar, kotlin.jvm.internal.l lVar2) {
        this(i10, i11, i12, lVar);
    }

    @NotNull
    public static final SystemBarStyle auto(@ColorInt int i10, @ColorInt int i11) {
        return Companion.auto(i10, i11);
    }

    @NotNull
    public static final SystemBarStyle dark(@ColorInt int i10) {
        return Companion.dark(i10);
    }

    @NotNull
    public static final SystemBarStyle light(@ColorInt int i10, @ColorInt int i11) {
        return Companion.light(i10, i11);
    }

    public final int getDarkScrim$activity_release() {
        return this.darkScrim;
    }

    @NotNull
    public final oc.l getDetectDarkMode$activity_release() {
        return this.detectDarkMode;
    }

    public final int getNightMode$activity_release() {
        return this.nightMode;
    }

    public final int getScrim$activity_release(boolean z10) {
        return z10 ? this.darkScrim : this.lightScrim;
    }

    public final int getScrimWithEnforcedContrast$activity_release(boolean z10) {
        if (this.nightMode == 0) {
            return 0;
        }
        return z10 ? this.darkScrim : this.lightScrim;
    }

    private SystemBarStyle(int i10, int i11, int i12, oc.l lVar) {
        this.lightScrim = i10;
        this.darkScrim = i11;
        this.nightMode = i12;
        this.detectDarkMode = lVar;
    }

    @NotNull
    public static final SystemBarStyle auto(@ColorInt int i10, @ColorInt int i11, @NotNull oc.l lVar) {
        return Companion.auto(i10, i11, lVar);
    }
}
