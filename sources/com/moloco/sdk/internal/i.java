package com.moloco.sdk.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.gameloft.adsmanager.JavaUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f48013b;

    @StabilityInferred(parameters = 1)
    public static final class a extends i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f48014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f48015d;

        public a(int i10, int i11) {
            super(i10, i11, null);
            this.f48014c = i10;
            this.f48015d = i11;
        }

        @NotNull
        public final a a(int i10, int i11) {
            return new a(i10, i11);
        }

        @Override // com.moloco.sdk.internal.i
        public int b() {
            return this.f48014c;
        }

        public final int c() {
            return this.f48014c;
        }

        public final int d() {
            return this.f48015d;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f48014c == aVar.f48014c && this.f48015d == aVar.f48015d;
        }

        public int hashCode() {
            return (Integer.hashCode(this.f48014c) * 31) + Integer.hashCode(this.f48015d);
        }

        @NotNull
        public String toString() {
            return "Custom(wDp=" + this.f48014c + ", hDp=" + this.f48015d + ')';
        }

        public static /* synthetic */ a a(a aVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = aVar.f48014c;
            }
            if ((i12 & 2) != 0) {
                i11 = aVar.f48015d;
            }
            return aVar.a(i10, i11);
        }

        @Override // com.moloco.sdk.internal.i
        public int a() {
            return this.f48015d;
        }
    }

    public static final class b extends i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f48016c = new b();

        public b() {
            super(300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, null);
        }
    }

    public static final class c extends i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f48017c = new c();

        public c() {
            super(320, 50, null);
        }
    }

    public static final class d extends i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f48018c = new d();

        public d() {
            super(JavaUtils.Constants.TABLET_WIDTH_DP, 90, null);
        }
    }

    public /* synthetic */ i(int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(i10, i11);
    }

    public int a() {
        return this.f48013b;
    }

    public int b() {
        return this.f48012a;
    }

    public i(int i10, int i11) {
        this.f48012a = i10;
        this.f48013b = i11;
    }
}
