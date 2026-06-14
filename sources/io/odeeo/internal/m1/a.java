package io.odeeo.internal.m1;

import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface a {

    /* JADX INFO: renamed from: io.odeeo.internal.m1.a$a, reason: collision with other inner class name */
    public static final class C0989a implements a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0990a f73404b = new C0990a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.h1.a f73405a;

        /* JADX INFO: renamed from: io.odeeo.internal.m1.a$a$a, reason: collision with other inner class name */
        public static final class C0990a {
            public C0990a() {
            }

            public /* synthetic */ C0990a(l lVar) {
                this();
            }
        }

        public C0989a(@NotNull io.odeeo.internal.h1.a configManager) {
            Intrinsics.checkNotNullParameter(configManager, "configManager");
            this.f73405a = configManager;
        }

        @Override // io.odeeo.internal.m1.a
        public void applyParams(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        }

        @Override // io.odeeo.internal.m1.a
        public int getAdMarkMarginDp() {
            return 3;
        }

        @Override // io.odeeo.internal.m1.a
        public int getAdMarkSizeDp() {
            return 14;
        }

        @Override // io.odeeo.internal.m1.a
        public int getBannerHeightDp() {
            return 50;
        }

        @Override // io.odeeo.internal.m1.a
        public int getBannerWidthDp() {
            return 320;
        }

        @Override // io.odeeo.internal.m1.a
        public int getMaxRetries() {
            return this.f73405a.getGlobalConfig().getSdkRequestRetriesTTL();
        }

        @Override // io.odeeo.internal.m1.a
        public int getTTL() {
            return this.f73405a.getGlobalConfig().getDisplayCachedIntervalMs();
        }
    }

    void applyParams(@NotNull View view);

    int getAdMarkMarginDp();

    int getAdMarkSizeDp();

    int getBannerHeightDp();

    int getBannerWidthDp();

    int getMaxRetries();

    int getTTL();
}
