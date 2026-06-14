package io.bidmachine.media3.common;

import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class DeviceInfo {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DeviceInfo f57248e = new b(0).build();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f57249f = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f57250g = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f57251h = Util.intToStringMaxRadix(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f57252i = Util.intToStringMaxRadix(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f57256d;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f57257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f57258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f57259c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f57260d;

        public b(int i10) {
            this.f57257a = i10;
        }

        public DeviceInfo build() {
            Assertions.checkArgument(this.f57258b <= this.f57259c);
            return new DeviceInfo(this);
        }

        public b setMaxVolume(@IntRange(from = 0) int i10) {
            this.f57259c = i10;
            return this;
        }

        public b setMinVolume(@IntRange(from = 0) int i10) {
            this.f57258b = i10;
            return this;
        }

        public b setRoutingControllerId(@Nullable String str) {
            Assertions.checkArgument(this.f57257a != 0 || str == null);
            this.f57260d = str;
            return this;
        }
    }

    public static DeviceInfo fromBundle(Bundle bundle) {
        int i10 = bundle.getInt(f57249f, 0);
        int i11 = bundle.getInt(f57250g, 0);
        int i12 = bundle.getInt(f57251h, 0);
        return new b(i10).setMinVolume(i11).setMaxVolume(i12).setRoutingControllerId(bundle.getString(f57252i)).build();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        return this.f57253a == deviceInfo.f57253a && this.f57254b == deviceInfo.f57254b && this.f57255c == deviceInfo.f57255c && Objects.equals(this.f57256d, deviceInfo.f57256d);
    }

    public int hashCode() {
        int i10 = (((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f57253a) * 31) + this.f57254b) * 31) + this.f57255c) * 31;
        String str = this.f57256d;
        return i10 + (str == null ? 0 : str.hashCode());
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i10 = this.f57253a;
        if (i10 != 0) {
            bundle.putInt(f57249f, i10);
        }
        int i11 = this.f57254b;
        if (i11 != 0) {
            bundle.putInt(f57250g, i11);
        }
        int i12 = this.f57255c;
        if (i12 != 0) {
            bundle.putInt(f57251h, i12);
        }
        String str = this.f57256d;
        if (str != null) {
            bundle.putString(f57252i, str);
        }
        return bundle;
    }

    @Deprecated
    public DeviceInfo(int i10, @IntRange(from = 0) int i11, @IntRange(from = 0) int i12) {
        this(new b(i10).setMinVolume(i11).setMaxVolume(i12));
    }

    private DeviceInfo(b bVar) {
        this.f57253a = bVar.f57257a;
        this.f57254b = bVar.f57258b;
        this.f57255c = bVar.f57259c;
        this.f57256d = bVar.f57260d;
    }
}
