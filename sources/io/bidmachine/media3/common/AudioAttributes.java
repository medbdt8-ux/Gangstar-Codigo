package io.bidmachine.media3.common;

import android.media.AudioAttributes;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class AudioAttributes {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AudioAttributes f57202g = new c().build();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f57203h = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f57204i = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f57205j = Util.intToStringMaxRadix(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f57206k = Util.intToStringMaxRadix(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f57207l = Util.intToStringMaxRadix(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f57213f;

    @RequiresApi(29)
    private static final class Api29 {
        public static void setAllowedCapturePolicy(AudioAttributes.Builder builder, int i10) {
            builder.setAllowedCapturePolicy(i10);
        }
    }

    @RequiresApi(32)
    private static final class Api32 {
        public static void setSpatializationBehavior(AudioAttributes.Builder builder, int i10) {
            builder.setSpatializationBehavior(i10);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.media.AudioAttributes f57214a;

        private b(AudioAttributes audioAttributes) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(audioAttributes.f57208a).setFlags(audioAttributes.f57209b).setUsage(audioAttributes.f57210c);
            int i10 = Util.f58026a;
            if (i10 >= 29) {
                Api29.setAllowedCapturePolicy(usage, audioAttributes.f57211d);
            }
            if (i10 >= 32) {
                Api32.setSpatializationBehavior(usage, audioAttributes.f57212e);
            }
            this.f57214a = usage.build();
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f57215a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f57216b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f57217c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f57218d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f57219e = 0;

        public AudioAttributes build() {
            return new AudioAttributes(this.f57215a, this.f57216b, this.f57217c, this.f57218d, this.f57219e);
        }

        public c setAllowedCapturePolicy(int i10) {
            this.f57218d = i10;
            return this;
        }

        public c setContentType(int i10) {
            this.f57215a = i10;
            return this;
        }

        public c setFlags(int i10) {
            this.f57216b = i10;
            return this;
        }

        public c setSpatializationBehavior(int i10) {
            this.f57219e = i10;
            return this;
        }

        public c setUsage(int i10) {
            this.f57217c = i10;
            return this;
        }
    }

    public static AudioAttributes fromBundle(Bundle bundle) {
        c cVar = new c();
        String str = f57203h;
        if (bundle.containsKey(str)) {
            cVar.setContentType(bundle.getInt(str));
        }
        String str2 = f57204i;
        if (bundle.containsKey(str2)) {
            cVar.setFlags(bundle.getInt(str2));
        }
        String str3 = f57205j;
        if (bundle.containsKey(str3)) {
            cVar.setUsage(bundle.getInt(str3));
        }
        String str4 = f57206k;
        if (bundle.containsKey(str4)) {
            cVar.setAllowedCapturePolicy(bundle.getInt(str4));
        }
        String str5 = f57207l;
        if (bundle.containsKey(str5)) {
            cVar.setSpatializationBehavior(bundle.getInt(str5));
        }
        return cVar.build();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AudioAttributes.class != obj.getClass()) {
            return false;
        }
        AudioAttributes audioAttributes = (AudioAttributes) obj;
        return this.f57208a == audioAttributes.f57208a && this.f57209b == audioAttributes.f57209b && this.f57210c == audioAttributes.f57210c && this.f57211d == audioAttributes.f57211d && this.f57212e == audioAttributes.f57212e;
    }

    public b getAudioAttributesV21() {
        if (this.f57213f == null) {
            this.f57213f = new b();
        }
        return this.f57213f;
    }

    public int getStreamType() {
        if ((this.f57209b & 1) == 1) {
            return 1;
        }
        switch (this.f57210c) {
        }
        return 1;
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f57208a) * 31) + this.f57209b) * 31) + this.f57210c) * 31) + this.f57211d) * 31) + this.f57212e;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f57203h, this.f57208a);
        bundle.putInt(f57204i, this.f57209b);
        bundle.putInt(f57205j, this.f57210c);
        bundle.putInt(f57206k, this.f57211d);
        bundle.putInt(f57207l, this.f57212e);
        return bundle;
    }

    private AudioAttributes(int i10, int i11, int i12, int i13, int i14) {
        this.f57208a = i10;
        this.f57209b = i11;
        this.f57210c = i12;
        this.f57211d = i13;
        this.f57212e = i14;
    }
}
