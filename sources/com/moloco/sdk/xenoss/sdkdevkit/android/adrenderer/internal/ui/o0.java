package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class o0 {

    public static final class a extends o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f50895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f50896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f50897c;

        public /* synthetic */ a(boolean z10, int i10, int i11, kotlin.jvm.internal.l lVar) {
            this(z10, i10, i11);
        }

        public final int a() {
            return this.f50897c;
        }

        public final boolean b() {
            return this.f50895a;
        }

        public final int c() {
            return this.f50896b;
        }

        public a(boolean z10, int i10, int i11) {
            super(null);
            this.f50895a = z10;
            this.f50896b = i10;
            this.f50897c = i11;
        }
    }

    public static final class b extends o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Painter f50898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f50899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f50900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Shape f50901d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f50902e;

        public /* synthetic */ b(Painter painter, String str, long j10, Shape shape, long j11, kotlin.jvm.internal.l lVar) {
            this(painter, str, j10, shape, j11);
        }

        public final long a() {
            return this.f50902e;
        }

        @NotNull
        public final Shape b() {
            return this.f50901d;
        }

        @Nullable
        public final String c() {
            return this.f50899b;
        }

        public final long d() {
            return this.f50900c;
        }

        @NotNull
        public final Painter e() {
            return this.f50898a;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Painter painter, String str, long j10, Shape backgroundShape, long j11) {
            super(null);
            Intrinsics.checkNotNullParameter(painter, "painter");
            Intrinsics.checkNotNullParameter(backgroundShape, "backgroundShape");
            this.f50898a = painter;
            this.f50899b = str;
            this.f50900c = j10;
            this.f50901d = backgroundShape;
            this.f50902e = j11;
        }
    }

    public static final class c extends o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f50903a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull String text) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.f50903a = text;
        }

        @NotNull
        public final String a() {
            return this.f50903a;
        }
    }

    public /* synthetic */ o0(kotlin.jvm.internal.l lVar) {
        this();
    }

    public o0() {
    }
}
