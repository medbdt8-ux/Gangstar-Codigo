package io.bidmachine.media3.common;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f57793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57795c;

    /* JADX INFO: renamed from: io.bidmachine.media3.common.a$a, reason: collision with other inner class name */
    public static final class C0827a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f57796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f57797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f57798c;

        public C0827a(View view, int i10) {
            this.f57796a = view;
            this.f57797b = i10;
        }

        public a build() {
            return new a(this.f57796a, this.f57797b, this.f57798c);
        }

        public C0827a setDetailedReason(@Nullable String str) {
            this.f57798c = str;
            return this;
        }
    }

    @Deprecated
    public a(View view, int i10) {
        this(view, i10, null);
    }

    @Deprecated
    public a(View view, int i10, @Nullable String str) {
        this.f57793a = view;
        this.f57794b = i10;
        this.f57795c = str;
    }
}
