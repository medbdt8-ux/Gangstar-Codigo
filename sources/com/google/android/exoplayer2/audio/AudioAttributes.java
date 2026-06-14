package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
public final class AudioAttributes implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AudioAttributes f21425h = new c().build();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g.a f21426i = new g.a() { // from class: com.google.android.exoplayer2.audio.a
        @Override // com.google.android.exoplayer2.g.a
        public final com.google.android.exoplayer2.g fromBundle(Bundle bundle) {
            return AudioAttributes.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21429c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f21432g;

    @RequiresApi(29)
    private static final class Api29 {
        @DoNotInline
        public static void setAllowedCapturePolicy(AudioAttributes.Builder builder, int i10) {
            builder.setAllowedCapturePolicy(i10);
        }
    }

    @RequiresApi(32)
    private static final class Api32 {
        @DoNotInline
        public static void setSpatializationBehavior(AudioAttributes.Builder builder, int i10) {
            builder.setSpatializationBehavior(i10);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.media.AudioAttributes f21433a;

        private b(AudioAttributes audioAttributes) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(audioAttributes.f21427a).setFlags(audioAttributes.f21428b).setUsage(audioAttributes.f21429c);
            int i10 = Util.f25287a;
            if (i10 >= 29) {
                Api29.setAllowedCapturePolicy(usage, audioAttributes.f21430e);
            }
            if (i10 >= 32) {
                Api32.setSpatializationBehavior(usage, audioAttributes.f21431f);
            }
            this.f21433a = usage.build();
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f21434a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21435b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f21436c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f21437d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f21438e = 0;

        public AudioAttributes build() {
            return new AudioAttributes(this.f21434a, this.f21435b, this.f21436c, this.f21437d, this.f21438e);
        }

        public c setAllowedCapturePolicy(int i10) {
            this.f21437d = i10;
            return this;
        }

        public c setContentType(int i10) {
            this.f21434a = i10;
            return this;
        }

        public c setFlags(int i10) {
            this.f21435b = i10;
            return this;
        }

        public c setSpatializationBehavior(int i10) {
            this.f21438e = i10;
            return this;
        }

        public c setUsage(int i10) {
            this.f21436c = i10;
            return this;
        }
    }

    private static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AudioAttributes c(Bundle bundle) {
        c cVar = new c();
        if (bundle.containsKey(b(0))) {
            cVar.setContentType(bundle.getInt(b(0)));
        }
        if (bundle.containsKey(b(1))) {
            cVar.setFlags(bundle.getInt(b(1)));
        }
        if (bundle.containsKey(b(2))) {
            cVar.setUsage(bundle.getInt(b(2)));
        }
        if (bundle.containsKey(b(3))) {
            cVar.setAllowedCapturePolicy(bundle.getInt(b(3)));
        }
        if (bundle.containsKey(b(4))) {
            cVar.setSpatializationBehavior(bundle.getInt(b(4)));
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
        return this.f21427a == audioAttributes.f21427a && this.f21428b == audioAttributes.f21428b && this.f21429c == audioAttributes.f21429c && this.f21430e == audioAttributes.f21430e && this.f21431f == audioAttributes.f21431f;
    }

    @RequiresApi(21)
    public b getAudioAttributesV21() {
        if (this.f21432g == null) {
            this.f21432g = new b();
        }
        return this.f21432g;
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f21427a) * 31) + this.f21428b) * 31) + this.f21429c) * 31) + this.f21430e) * 31) + this.f21431f;
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(b(0), this.f21427a);
        bundle.putInt(b(1), this.f21428b);
        bundle.putInt(b(2), this.f21429c);
        bundle.putInt(b(3), this.f21430e);
        bundle.putInt(b(4), this.f21431f);
        return bundle;
    }

    private AudioAttributes(int i10, int i11, int i12, int i13, int i14) {
        this.f21427a = i10;
        this.f21428b = i11;
        this.f21429c = i12;
        this.f21430e = i13;
        this.f21431f = i14;
    }
}
