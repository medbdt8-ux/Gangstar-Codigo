package com.unity3d.ironsourceads;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.gameloft.adsmanager.JavaUtils;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class AdSize {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f53872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f53873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f53874c;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final AdSize banner() {
            return new AdSize(320, 50, com.ironsource.mediationsdk.l.f38098a, null);
        }

        @NotNull
        public final AdSize large() {
            return new AdSize(320, 90, com.ironsource.mediationsdk.l.f38099b, null);
        }

        @NotNull
        public final AdSize leaderboard() {
            return new AdSize(JavaUtils.Constants.TABLET_WIDTH_DP, 90, com.ironsource.mediationsdk.l.f38101d, null);
        }

        @NotNull
        public final AdSize mediumRectangle() {
            return new AdSize(300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, com.ironsource.mediationsdk.l.f38104g, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ AdSize(int i10, int i11, String str, l lVar) {
        this(i10, i11, str);
    }

    @NotNull
    public static final AdSize banner() {
        return Companion.banner();
    }

    @NotNull
    public static final AdSize large() {
        return Companion.large();
    }

    @NotNull
    public static final AdSize leaderboard() {
        return Companion.leaderboard();
    }

    @NotNull
    public static final AdSize mediumRectangle() {
        return Companion.mediumRectangle();
    }

    public final int getHeight() {
        return this.f53873b;
    }

    @NotNull
    public final String getSizeDescription() {
        return this.f53874c;
    }

    public final int getWidth() {
        return this.f53872a;
    }

    private AdSize(int i10, int i11, String str) {
        this.f53872a = i10;
        this.f53873b = i11;
        this.f53874c = str;
    }
}
