package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.compose.foundation.text.selection.TextSelectionMouseDetectorKt;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class w2 extends g3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g.a f25630c = new g.a() { // from class: com.google.android.exoplayer2.v2
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return w2.e(bundle);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f25631b;

    public w2() {
        this.f25631b = -1.0f;
    }

    private static String c(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static w2 e(Bundle bundle) {
        Assertions.checkArgument(bundle.getInt(c(0), -1) == 1);
        float f10 = bundle.getFloat(c(1), -1.0f);
        return f10 == -1.0f ? new w2() : new w2(f10);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof w2) && this.f25631b == ((w2) obj).f25631b;
    }

    public float getPercent() {
        return this.f25631b;
    }

    public int hashCode() {
        return Objects.hashCode(Float.valueOf(this.f25631b));
    }

    @Override // com.google.android.exoplayer2.g3
    public boolean isRated() {
        return this.f25631b != -1.0f;
    }

    @Override // com.google.android.exoplayer2.g3, com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(c(0), 1);
        bundle.putFloat(c(1), this.f25631b);
        return bundle;
    }

    public w2(@FloatRange(from = 0.0d, to = TextSelectionMouseDetectorKt.ClicksSlop) float f10) {
        Assertions.checkArgument(f10 >= 0.0f && f10 <= 100.0f, "percent must be in the range of [0, 100]");
        this.f25631b = f10;
    }
}
