package io.bidmachine.media3.common;

import android.os.Bundle;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public class Label {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f57351c = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f57352d = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f57354b;

    public Label(@Nullable String str, String str2) {
        this.f57353a = Util.normalizeLanguageCode(str);
        this.f57354b = str2;
    }

    public static Label fromBundle(Bundle bundle) {
        return new Label(bundle.getString(f57351c), (String) Assertions.checkNotNull(bundle.getString(f57352d)));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Label label = (Label) obj;
        return Objects.equals(this.f57353a, label.f57353a) && Objects.equals(this.f57354b, label.f57354b);
    }

    public int hashCode() {
        int iHashCode = this.f57354b.hashCode() * 31;
        String str = this.f57353a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        String str = this.f57353a;
        if (str != null) {
            bundle.putString(f57351c, str);
        }
        bundle.putString(f57352d, this.f57354b);
        return bundle;
    }
}
