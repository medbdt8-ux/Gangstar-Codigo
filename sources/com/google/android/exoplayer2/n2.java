package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Objects;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class n2 implements g {
    public static final n2 H = new b().build();
    public static final g.a I = new g.a() { // from class: com.google.android.exoplayer2.m2
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return n2.b(bundle);
        }
    };
    public final CharSequence A;
    public final Integer B;
    public final Integer C;
    public final CharSequence D;
    public final CharSequence E;
    public final CharSequence F;
    public final Bundle G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f23263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f23264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f23265c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f23266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f23267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f23268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence f23269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g3 f23270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g3 f23271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f23272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f23273l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f23274m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f23275n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Integer f23276o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Integer f23277p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Boolean f23278q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Integer f23279r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Integer f23280s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Integer f23281t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Integer f23282u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Integer f23283v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Integer f23284w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Integer f23285x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CharSequence f23286y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final CharSequence f23287z;

    public static final class b {
        private Integer A;
        private CharSequence B;
        private CharSequence C;
        private CharSequence D;
        private Bundle E;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f23288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f23289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f23290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f23291d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f23292e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CharSequence f23293f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private CharSequence f23294g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private g3 f23295h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private g3 f23296i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte[] f23297j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Integer f23298k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Uri f23299l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Integer f23300m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Integer f23301n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Integer f23302o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Boolean f23303p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Integer f23304q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Integer f23305r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Integer f23306s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private Integer f23307t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Integer f23308u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Integer f23309v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private CharSequence f23310w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private CharSequence f23311x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private CharSequence f23312y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private Integer f23313z;

        public n2 build() {
            return new n2(this);
        }

        public b maybeSetArtworkData(byte[] bArr, int i10) {
            if (this.f23297j == null || Util.areEqual(Integer.valueOf(i10), 3) || !Util.areEqual(this.f23298k, 3)) {
                this.f23297j = (byte[]) bArr.clone();
                this.f23298k = Integer.valueOf(i10);
            }
            return this;
        }

        public b populate(@Nullable n2 n2Var) {
            if (n2Var == null) {
                return this;
            }
            CharSequence charSequence = n2Var.f23263a;
            if (charSequence != null) {
                setTitle(charSequence);
            }
            CharSequence charSequence2 = n2Var.f23264b;
            if (charSequence2 != null) {
                setArtist(charSequence2);
            }
            CharSequence charSequence3 = n2Var.f23265c;
            if (charSequence3 != null) {
                setAlbumTitle(charSequence3);
            }
            CharSequence charSequence4 = n2Var.f23266e;
            if (charSequence4 != null) {
                setAlbumArtist(charSequence4);
            }
            CharSequence charSequence5 = n2Var.f23267f;
            if (charSequence5 != null) {
                setDisplayTitle(charSequence5);
            }
            CharSequence charSequence6 = n2Var.f23268g;
            if (charSequence6 != null) {
                setSubtitle(charSequence6);
            }
            CharSequence charSequence7 = n2Var.f23269h;
            if (charSequence7 != null) {
                setDescription(charSequence7);
            }
            g3 g3Var = n2Var.f23270i;
            if (g3Var != null) {
                setUserRating(g3Var);
            }
            g3 g3Var2 = n2Var.f23271j;
            if (g3Var2 != null) {
                setOverallRating(g3Var2);
            }
            byte[] bArr = n2Var.f23272k;
            if (bArr != null) {
                setArtworkData(bArr, n2Var.f23273l);
            }
            Uri uri = n2Var.f23274m;
            if (uri != null) {
                setArtworkUri(uri);
            }
            Integer num = n2Var.f23275n;
            if (num != null) {
                setTrackNumber(num);
            }
            Integer num2 = n2Var.f23276o;
            if (num2 != null) {
                setTotalTrackCount(num2);
            }
            Integer num3 = n2Var.f23277p;
            if (num3 != null) {
                setFolderType(num3);
            }
            Boolean bool = n2Var.f23278q;
            if (bool != null) {
                setIsPlayable(bool);
            }
            Integer num4 = n2Var.f23279r;
            if (num4 != null) {
                setRecordingYear(num4);
            }
            Integer num5 = n2Var.f23280s;
            if (num5 != null) {
                setRecordingYear(num5);
            }
            Integer num6 = n2Var.f23281t;
            if (num6 != null) {
                setRecordingMonth(num6);
            }
            Integer num7 = n2Var.f23282u;
            if (num7 != null) {
                setRecordingDay(num7);
            }
            Integer num8 = n2Var.f23283v;
            if (num8 != null) {
                setReleaseYear(num8);
            }
            Integer num9 = n2Var.f23284w;
            if (num9 != null) {
                setReleaseMonth(num9);
            }
            Integer num10 = n2Var.f23285x;
            if (num10 != null) {
                setReleaseDay(num10);
            }
            CharSequence charSequence8 = n2Var.f23286y;
            if (charSequence8 != null) {
                setWriter(charSequence8);
            }
            CharSequence charSequence9 = n2Var.f23287z;
            if (charSequence9 != null) {
                setComposer(charSequence9);
            }
            CharSequence charSequence10 = n2Var.A;
            if (charSequence10 != null) {
                setConductor(charSequence10);
            }
            Integer num11 = n2Var.B;
            if (num11 != null) {
                setDiscNumber(num11);
            }
            Integer num12 = n2Var.C;
            if (num12 != null) {
                setTotalDiscCount(num12);
            }
            CharSequence charSequence11 = n2Var.D;
            if (charSequence11 != null) {
                setGenre(charSequence11);
            }
            CharSequence charSequence12 = n2Var.E;
            if (charSequence12 != null) {
                setCompilation(charSequence12);
            }
            CharSequence charSequence13 = n2Var.F;
            if (charSequence13 != null) {
                setStation(charSequence13);
            }
            Bundle bundle = n2Var.G;
            if (bundle != null) {
                setExtras(bundle);
            }
            return this;
        }

        public b populateFromMetadata(Metadata metadata) {
            for (int i10 = 0; i10 < metadata.length(); i10++) {
                metadata.get(i10).populateMediaMetadata(this);
            }
            return this;
        }

        public b setAlbumArtist(@Nullable CharSequence charSequence) {
            this.f23291d = charSequence;
            return this;
        }

        public b setAlbumTitle(@Nullable CharSequence charSequence) {
            this.f23290c = charSequence;
            return this;
        }

        public b setArtist(@Nullable CharSequence charSequence) {
            this.f23289b = charSequence;
            return this;
        }

        @Deprecated
        public b setArtworkData(@Nullable byte[] bArr) {
            return setArtworkData(bArr, null);
        }

        public b setArtworkUri(@Nullable Uri uri) {
            this.f23299l = uri;
            return this;
        }

        public b setCompilation(@Nullable CharSequence charSequence) {
            this.C = charSequence;
            return this;
        }

        public b setComposer(@Nullable CharSequence charSequence) {
            this.f23311x = charSequence;
            return this;
        }

        public b setConductor(@Nullable CharSequence charSequence) {
            this.f23312y = charSequence;
            return this;
        }

        public b setDescription(@Nullable CharSequence charSequence) {
            this.f23294g = charSequence;
            return this;
        }

        public b setDiscNumber(@Nullable Integer num) {
            this.f23313z = num;
            return this;
        }

        public b setDisplayTitle(@Nullable CharSequence charSequence) {
            this.f23292e = charSequence;
            return this;
        }

        public b setExtras(@Nullable Bundle bundle) {
            this.E = bundle;
            return this;
        }

        public b setFolderType(@Nullable Integer num) {
            this.f23302o = num;
            return this;
        }

        public b setGenre(@Nullable CharSequence charSequence) {
            this.B = charSequence;
            return this;
        }

        public b setIsPlayable(@Nullable Boolean bool) {
            this.f23303p = bool;
            return this;
        }

        public b setOverallRating(@Nullable g3 g3Var) {
            this.f23296i = g3Var;
            return this;
        }

        public b setRecordingDay(@IntRange(from = 1, to = 31) @Nullable Integer num) {
            this.f23306s = num;
            return this;
        }

        public b setRecordingMonth(@IntRange(from = 1, to = 12) @Nullable Integer num) {
            this.f23305r = num;
            return this;
        }

        public b setRecordingYear(@Nullable Integer num) {
            this.f23304q = num;
            return this;
        }

        public b setReleaseDay(@IntRange(from = 1, to = 31) @Nullable Integer num) {
            this.f23309v = num;
            return this;
        }

        public b setReleaseMonth(@IntRange(from = 1, to = 12) @Nullable Integer num) {
            this.f23308u = num;
            return this;
        }

        public b setReleaseYear(@Nullable Integer num) {
            this.f23307t = num;
            return this;
        }

        public b setStation(@Nullable CharSequence charSequence) {
            this.D = charSequence;
            return this;
        }

        public b setSubtitle(@Nullable CharSequence charSequence) {
            this.f23293f = charSequence;
            return this;
        }

        public b setTitle(@Nullable CharSequence charSequence) {
            this.f23288a = charSequence;
            return this;
        }

        public b setTotalDiscCount(@Nullable Integer num) {
            this.A = num;
            return this;
        }

        public b setTotalTrackCount(@Nullable Integer num) {
            this.f23301n = num;
            return this;
        }

        public b setTrackNumber(@Nullable Integer num) {
            this.f23300m = num;
            return this;
        }

        public b setUserRating(@Nullable g3 g3Var) {
            this.f23295h = g3Var;
            return this;
        }

        public b setWriter(@Nullable CharSequence charSequence) {
            this.f23310w = charSequence;
            return this;
        }

        @Deprecated
        public b setYear(@Nullable Integer num) {
            return setRecordingYear(num);
        }

        public b() {
        }

        public b setArtworkData(@Nullable byte[] bArr, @Nullable Integer num) {
            this.f23297j = bArr == null ? null : (byte[]) bArr.clone();
            this.f23298k = num;
            return this;
        }

        private b(n2 n2Var) {
            this.f23288a = n2Var.f23263a;
            this.f23289b = n2Var.f23264b;
            this.f23290c = n2Var.f23265c;
            this.f23291d = n2Var.f23266e;
            this.f23292e = n2Var.f23267f;
            this.f23293f = n2Var.f23268g;
            this.f23294g = n2Var.f23269h;
            this.f23295h = n2Var.f23270i;
            this.f23296i = n2Var.f23271j;
            this.f23297j = n2Var.f23272k;
            this.f23298k = n2Var.f23273l;
            this.f23299l = n2Var.f23274m;
            this.f23300m = n2Var.f23275n;
            this.f23301n = n2Var.f23276o;
            this.f23302o = n2Var.f23277p;
            this.f23303p = n2Var.f23278q;
            this.f23304q = n2Var.f23280s;
            this.f23305r = n2Var.f23281t;
            this.f23306s = n2Var.f23282u;
            this.f23307t = n2Var.f23283v;
            this.f23308u = n2Var.f23284w;
            this.f23309v = n2Var.f23285x;
            this.f23310w = n2Var.f23286y;
            this.f23311x = n2Var.f23287z;
            this.f23312y = n2Var.A;
            this.f23313z = n2Var.B;
            this.A = n2Var.C;
            this.B = n2Var.D;
            this.C = n2Var.E;
            this.D = n2Var.F;
            this.E = n2Var.G;
        }

        public b populateFromMetadata(List<Metadata> list) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                Metadata metadata = list.get(i10);
                for (int i11 = 0; i11 < metadata.length(); i11++) {
                    metadata.get(i11).populateMediaMetadata(this);
                }
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static n2 b(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        b bVar = new b();
        bVar.setTitle(bundle.getCharSequence(c(0))).setArtist(bundle.getCharSequence(c(1))).setAlbumTitle(bundle.getCharSequence(c(2))).setAlbumArtist(bundle.getCharSequence(c(3))).setDisplayTitle(bundle.getCharSequence(c(4))).setSubtitle(bundle.getCharSequence(c(5))).setDescription(bundle.getCharSequence(c(6))).setArtworkData(bundle.getByteArray(c(10)), bundle.containsKey(c(29)) ? Integer.valueOf(bundle.getInt(c(29))) : null).setArtworkUri((Uri) bundle.getParcelable(c(11))).setWriter(bundle.getCharSequence(c(22))).setComposer(bundle.getCharSequence(c(23))).setConductor(bundle.getCharSequence(c(24))).setGenre(bundle.getCharSequence(c(27))).setCompilation(bundle.getCharSequence(c(28))).setStation(bundle.getCharSequence(c(30))).setExtras(bundle.getBundle(c(1000)));
        if (bundle.containsKey(c(8)) && (bundle3 = bundle.getBundle(c(8))) != null) {
            bVar.setUserRating((g3) g3.f22917a.fromBundle(bundle3));
        }
        if (bundle.containsKey(c(9)) && (bundle2 = bundle.getBundle(c(9))) != null) {
            bVar.setOverallRating((g3) g3.f22917a.fromBundle(bundle2));
        }
        if (bundle.containsKey(c(12))) {
            bVar.setTrackNumber(Integer.valueOf(bundle.getInt(c(12))));
        }
        if (bundle.containsKey(c(13))) {
            bVar.setTotalTrackCount(Integer.valueOf(bundle.getInt(c(13))));
        }
        if (bundle.containsKey(c(14))) {
            bVar.setFolderType(Integer.valueOf(bundle.getInt(c(14))));
        }
        if (bundle.containsKey(c(15))) {
            bVar.setIsPlayable(Boolean.valueOf(bundle.getBoolean(c(15))));
        }
        if (bundle.containsKey(c(16))) {
            bVar.setRecordingYear(Integer.valueOf(bundle.getInt(c(16))));
        }
        if (bundle.containsKey(c(17))) {
            bVar.setRecordingMonth(Integer.valueOf(bundle.getInt(c(17))));
        }
        if (bundle.containsKey(c(18))) {
            bVar.setRecordingDay(Integer.valueOf(bundle.getInt(c(18))));
        }
        if (bundle.containsKey(c(19))) {
            bVar.setReleaseYear(Integer.valueOf(bundle.getInt(c(19))));
        }
        if (bundle.containsKey(c(20))) {
            bVar.setReleaseMonth(Integer.valueOf(bundle.getInt(c(20))));
        }
        if (bundle.containsKey(c(21))) {
            bVar.setReleaseDay(Integer.valueOf(bundle.getInt(c(21))));
        }
        if (bundle.containsKey(c(25))) {
            bVar.setDiscNumber(Integer.valueOf(bundle.getInt(c(25))));
        }
        if (bundle.containsKey(c(26))) {
            bVar.setTotalDiscCount(Integer.valueOf(bundle.getInt(c(26))));
        }
        return bVar.build();
    }

    private static String c(int i10) {
        return Integer.toString(i10, 36);
    }

    public b buildUpon() {
        return new b();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n2.class != obj.getClass()) {
            return false;
        }
        n2 n2Var = (n2) obj;
        return Util.areEqual(this.f23263a, n2Var.f23263a) && Util.areEqual(this.f23264b, n2Var.f23264b) && Util.areEqual(this.f23265c, n2Var.f23265c) && Util.areEqual(this.f23266e, n2Var.f23266e) && Util.areEqual(this.f23267f, n2Var.f23267f) && Util.areEqual(this.f23268g, n2Var.f23268g) && Util.areEqual(this.f23269h, n2Var.f23269h) && Util.areEqual(this.f23270i, n2Var.f23270i) && Util.areEqual(this.f23271j, n2Var.f23271j) && Arrays.equals(this.f23272k, n2Var.f23272k) && Util.areEqual(this.f23273l, n2Var.f23273l) && Util.areEqual(this.f23274m, n2Var.f23274m) && Util.areEqual(this.f23275n, n2Var.f23275n) && Util.areEqual(this.f23276o, n2Var.f23276o) && Util.areEqual(this.f23277p, n2Var.f23277p) && Util.areEqual(this.f23278q, n2Var.f23278q) && Util.areEqual(this.f23280s, n2Var.f23280s) && Util.areEqual(this.f23281t, n2Var.f23281t) && Util.areEqual(this.f23282u, n2Var.f23282u) && Util.areEqual(this.f23283v, n2Var.f23283v) && Util.areEqual(this.f23284w, n2Var.f23284w) && Util.areEqual(this.f23285x, n2Var.f23285x) && Util.areEqual(this.f23286y, n2Var.f23286y) && Util.areEqual(this.f23287z, n2Var.f23287z) && Util.areEqual(this.A, n2Var.A) && Util.areEqual(this.B, n2Var.B) && Util.areEqual(this.C, n2Var.C) && Util.areEqual(this.D, n2Var.D) && Util.areEqual(this.E, n2Var.E) && Util.areEqual(this.F, n2Var.F);
    }

    public int hashCode() {
        return Objects.hashCode(this.f23263a, this.f23264b, this.f23265c, this.f23266e, this.f23267f, this.f23268g, this.f23269h, this.f23270i, this.f23271j, Integer.valueOf(Arrays.hashCode(this.f23272k)), this.f23273l, this.f23274m, this.f23275n, this.f23276o, this.f23277p, this.f23278q, this.f23280s, this.f23281t, this.f23282u, this.f23283v, this.f23284w, this.f23285x, this.f23286y, this.f23287z, this.A, this.B, this.C, this.D, this.E, this.F);
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence(c(0), this.f23263a);
        bundle.putCharSequence(c(1), this.f23264b);
        bundle.putCharSequence(c(2), this.f23265c);
        bundle.putCharSequence(c(3), this.f23266e);
        bundle.putCharSequence(c(4), this.f23267f);
        bundle.putCharSequence(c(5), this.f23268g);
        bundle.putCharSequence(c(6), this.f23269h);
        bundle.putByteArray(c(10), this.f23272k);
        bundle.putParcelable(c(11), this.f23274m);
        bundle.putCharSequence(c(22), this.f23286y);
        bundle.putCharSequence(c(23), this.f23287z);
        bundle.putCharSequence(c(24), this.A);
        bundle.putCharSequence(c(27), this.D);
        bundle.putCharSequence(c(28), this.E);
        bundle.putCharSequence(c(30), this.F);
        if (this.f23270i != null) {
            bundle.putBundle(c(8), this.f23270i.toBundle());
        }
        if (this.f23271j != null) {
            bundle.putBundle(c(9), this.f23271j.toBundle());
        }
        if (this.f23275n != null) {
            bundle.putInt(c(12), this.f23275n.intValue());
        }
        if (this.f23276o != null) {
            bundle.putInt(c(13), this.f23276o.intValue());
        }
        if (this.f23277p != null) {
            bundle.putInt(c(14), this.f23277p.intValue());
        }
        if (this.f23278q != null) {
            bundle.putBoolean(c(15), this.f23278q.booleanValue());
        }
        if (this.f23280s != null) {
            bundle.putInt(c(16), this.f23280s.intValue());
        }
        if (this.f23281t != null) {
            bundle.putInt(c(17), this.f23281t.intValue());
        }
        if (this.f23282u != null) {
            bundle.putInt(c(18), this.f23282u.intValue());
        }
        if (this.f23283v != null) {
            bundle.putInt(c(19), this.f23283v.intValue());
        }
        if (this.f23284w != null) {
            bundle.putInt(c(20), this.f23284w.intValue());
        }
        if (this.f23285x != null) {
            bundle.putInt(c(21), this.f23285x.intValue());
        }
        if (this.B != null) {
            bundle.putInt(c(25), this.B.intValue());
        }
        if (this.C != null) {
            bundle.putInt(c(26), this.C.intValue());
        }
        if (this.f23273l != null) {
            bundle.putInt(c(29), this.f23273l.intValue());
        }
        if (this.G != null) {
            bundle.putBundle(c(1000), this.G);
        }
        return bundle;
    }

    private n2(b bVar) {
        this.f23263a = bVar.f23288a;
        this.f23264b = bVar.f23289b;
        this.f23265c = bVar.f23290c;
        this.f23266e = bVar.f23291d;
        this.f23267f = bVar.f23292e;
        this.f23268g = bVar.f23293f;
        this.f23269h = bVar.f23294g;
        this.f23270i = bVar.f23295h;
        this.f23271j = bVar.f23296i;
        this.f23272k = bVar.f23297j;
        this.f23273l = bVar.f23298k;
        this.f23274m = bVar.f23299l;
        this.f23275n = bVar.f23300m;
        this.f23276o = bVar.f23301n;
        this.f23277p = bVar.f23302o;
        this.f23278q = bVar.f23303p;
        this.f23279r = bVar.f23304q;
        this.f23280s = bVar.f23304q;
        this.f23281t = bVar.f23305r;
        this.f23282u = bVar.f23306s;
        this.f23283v = bVar.f23307t;
        this.f23284w = bVar.f23308u;
        this.f23285x = bVar.f23309v;
        this.f23286y = bVar.f23310w;
        this.f23287z = bVar.f23311x;
        this.A = bVar.f23312y;
        this.B = bVar.f23313z;
        this.C = bVar.A;
        this.D = bVar.B;
        this.E = bVar.C;
        this.F = bVar.D;
        this.G = bVar.E;
    }
}
