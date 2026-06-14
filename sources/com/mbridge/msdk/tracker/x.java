package com.mbridge.msdk.tracker;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;

/* JADX INFO: loaded from: classes8.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f45907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f45908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f45909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f45910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f45911g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f45912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f45913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f45914j;

    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p f45918d;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d f45922h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private w f45923i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private f f45924j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f45915a = 50;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f45916b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f45917c = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f45919e = 2;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f45920f = 50;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f45921g = 604800000;

        public b a(int i10, p pVar) {
            this.f45917c = i10;
            this.f45918d = pVar;
            return this;
        }

        public b b(int i10) {
            if (i10 <= 0) {
                this.f45915a = 50;
            } else {
                this.f45915a = i10;
            }
            return this;
        }

        public b c(int i10) {
            if (i10 < 0) {
                this.f45916b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
            } else {
                this.f45916b = i10;
            }
            return this;
        }

        public b d(int i10) {
            if (i10 < 0) {
                this.f45920f = 50;
            } else {
                this.f45920f = i10;
            }
            return this;
        }

        public b e(int i10) {
            if (i10 <= 0) {
                this.f45919e = 2;
            } else {
                this.f45919e = i10;
            }
            return this;
        }

        public b a(int i10) {
            if (i10 < 0) {
                this.f45921g = 604800000;
            } else {
                this.f45921g = i10;
            }
            return this;
        }

        public b a(d dVar) {
            this.f45922h = dVar;
            return this;
        }

        public b a(w wVar) {
            this.f45923i = wVar;
            return this;
        }

        public b a(f fVar) {
            this.f45924j = fVar;
            return this;
        }

        public x a() {
            if (y.b(this.f45922h) && com.mbridge.msdk.tracker.a.f45661a) {
                Log.e("TrackManager", "decorate can not be null");
            }
            if (y.b(this.f45923i) && com.mbridge.msdk.tracker.a.f45661a) {
                Log.e("TrackManager", "responseHandler can not be null");
            }
            if ((y.b(this.f45918d) || y.b(this.f45918d.b())) && com.mbridge.msdk.tracker.a.f45661a) {
                Log.e("TrackManager", "networkStackConfig or stack can not be null");
            }
            return new x(this);
        }
    }

    private x(b bVar) {
        this.f45905a = bVar.f45915a;
        this.f45906b = bVar.f45916b;
        this.f45907c = bVar.f45917c;
        this.f45908d = bVar.f45919e;
        this.f45909e = bVar.f45920f;
        this.f45910f = bVar.f45921g;
        this.f45911g = bVar.f45918d;
        this.f45912h = bVar.f45922h;
        this.f45913i = bVar.f45923i;
        this.f45914j = bVar.f45924j;
    }
}
