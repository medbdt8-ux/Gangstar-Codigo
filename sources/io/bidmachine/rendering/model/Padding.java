package io.bidmachine.rendering.model;

import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class Padding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f64646e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f64647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f64648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f64649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f64650d;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final Padding parse(@Nullable String str) {
            List listSplit$default = str != null ? j.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null) : null;
            if (listSplit$default == null || listSplit$default.size() < 4) {
                return null;
            }
            try {
                return new Padding(Float.parseFloat(j.trim((String) listSplit$default.get(0)).toString()), Float.parseFloat(j.trim((String) listSplit$default.get(1)).toString()), Float.parseFloat(j.trim((String) listSplit$default.get(2)).toString()), Float.parseFloat(j.trim((String) listSplit$default.get(3)).toString()));
            } catch (Exception unused) {
                return null;
            }
        }

        public final void setPadding(@NotNull View view, @Nullable Padding padding) {
            Intrinsics.checkNotNullParameter(view, "view");
            PaddingKt.setPadding(view, padding);
        }

        private a() {
        }
    }

    public Padding(float f10, float f11, float f12, float f13) {
        this.f64647a = f10;
        this.f64648b = f11;
        this.f64649c = f12;
        this.f64650d = f13;
    }

    @Nullable
    public static final Padding parse(@Nullable String str) {
        return f64646e.parse(str);
    }

    public static final void setPadding(@NotNull View view, @Nullable Padding padding) {
        f64646e.setPadding(view, padding);
    }

    public final float getBottomDp() {
        return this.f64650d;
    }

    public final float getLeftDp() {
        return this.f64647a;
    }

    public final float getRightDp() {
        return this.f64649c;
    }

    public final float getTopDp() {
        return this.f64648b;
    }

    public final boolean isZero() {
        return this.f64647a == 0.0f && this.f64648b == 0.0f && this.f64649c == 0.0f && this.f64650d == 0.0f;
    }
}
