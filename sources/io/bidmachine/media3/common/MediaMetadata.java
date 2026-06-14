package io.bidmachine.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class MediaMetadata {
    public static final MediaMetadata K = new b().build();
    private static final String L = Util.intToStringMaxRadix(0);
    private static final String M = Util.intToStringMaxRadix(1);
    private static final String N = Util.intToStringMaxRadix(2);
    private static final String O = Util.intToStringMaxRadix(3);
    private static final String P = Util.intToStringMaxRadix(4);
    private static final String Q = Util.intToStringMaxRadix(5);
    private static final String R = Util.intToStringMaxRadix(6);
    private static final String S = Util.intToStringMaxRadix(8);
    private static final String T = Util.intToStringMaxRadix(9);
    private static final String U = Util.intToStringMaxRadix(10);
    private static final String V = Util.intToStringMaxRadix(11);
    private static final String W = Util.intToStringMaxRadix(12);
    private static final String X = Util.intToStringMaxRadix(13);
    private static final String Y = Util.intToStringMaxRadix(14);
    private static final String Z = Util.intToStringMaxRadix(15);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final String f57504a0 = Util.intToStringMaxRadix(16);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final String f57505b0 = Util.intToStringMaxRadix(17);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final String f57506c0 = Util.intToStringMaxRadix(18);

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final String f57507d0 = Util.intToStringMaxRadix(19);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final String f57508e0 = Util.intToStringMaxRadix(20);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final String f57509f0 = Util.intToStringMaxRadix(21);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final String f57510g0 = Util.intToStringMaxRadix(22);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final String f57511h0 = Util.intToStringMaxRadix(23);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final String f57512i0 = Util.intToStringMaxRadix(24);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final String f57513j0 = Util.intToStringMaxRadix(25);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final String f57514k0 = Util.intToStringMaxRadix(26);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final String f57515l0 = Util.intToStringMaxRadix(27);

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final String f57516m0 = Util.intToStringMaxRadix(28);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final String f57517n0 = Util.intToStringMaxRadix(29);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final String f57518o0 = Util.intToStringMaxRadix(30);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f57519p0 = Util.intToStringMaxRadix(31);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final String f57520q0 = Util.intToStringMaxRadix(32);

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final String f57521r0 = Util.intToStringMaxRadix(33);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final String f57522s0 = Util.intToStringMaxRadix(34);

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final String f57523t0 = Util.intToStringMaxRadix(1000);
    public final CharSequence A;
    public final CharSequence B;
    public final Integer C;
    public final Integer D;
    public final CharSequence E;
    public final CharSequence F;
    public final CharSequence G;
    public final Integer H;
    public final Bundle I;
    public final ImmutableList J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f57524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f57525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f57526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f57527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f57528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f57529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f57530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f57531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rating f57532i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rating f57533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f57534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f57535l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f57536m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f57537n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Integer f57538o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Integer f57539p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Boolean f57540q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Boolean f57541r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Integer f57542s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Integer f57543t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Integer f57544u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Integer f57545v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Integer f57546w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Integer f57547x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Integer f57548y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final CharSequence f57549z;

    public static final class b {
        private CharSequence A;
        private Integer B;
        private Integer C;
        private CharSequence D;
        private CharSequence E;
        private CharSequence F;
        private Integer G;
        private Bundle H;
        private ImmutableList I;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f57550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f57551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f57552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f57553d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f57554e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CharSequence f57555f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private CharSequence f57556g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Long f57557h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Rating f57558i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Rating f57559j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private byte[] f57560k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Integer f57561l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Uri f57562m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Integer f57563n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Integer f57564o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Integer f57565p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Boolean f57566q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Boolean f57567r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Integer f57568s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private Integer f57569t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Integer f57570u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Integer f57571v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private Integer f57572w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Integer f57573x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private CharSequence f57574y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private CharSequence f57575z;

        public MediaMetadata build() {
            return new MediaMetadata(this);
        }

        public b maybeSetArtworkData(byte[] bArr, int i10) {
            if (this.f57560k == null || i10 == 3 || !Objects.equals(this.f57561l, 3)) {
                this.f57560k = (byte[]) bArr.clone();
                this.f57561l = Integer.valueOf(i10);
            }
            return this;
        }

        public b populate(@Nullable MediaMetadata mediaMetadata) {
            if (mediaMetadata == null) {
                return this;
            }
            CharSequence charSequence = mediaMetadata.f57524a;
            if (charSequence != null) {
                setTitle(charSequence);
            }
            CharSequence charSequence2 = mediaMetadata.f57525b;
            if (charSequence2 != null) {
                setArtist(charSequence2);
            }
            CharSequence charSequence3 = mediaMetadata.f57526c;
            if (charSequence3 != null) {
                setAlbumTitle(charSequence3);
            }
            CharSequence charSequence4 = mediaMetadata.f57527d;
            if (charSequence4 != null) {
                setAlbumArtist(charSequence4);
            }
            CharSequence charSequence5 = mediaMetadata.f57528e;
            if (charSequence5 != null) {
                setDisplayTitle(charSequence5);
            }
            CharSequence charSequence6 = mediaMetadata.f57529f;
            if (charSequence6 != null) {
                setSubtitle(charSequence6);
            }
            CharSequence charSequence7 = mediaMetadata.f57530g;
            if (charSequence7 != null) {
                setDescription(charSequence7);
            }
            Long l10 = mediaMetadata.f57531h;
            if (l10 != null) {
                setDurationMs(l10);
            }
            Rating rating = mediaMetadata.f57532i;
            if (rating != null) {
                setUserRating(rating);
            }
            Rating rating2 = mediaMetadata.f57533j;
            if (rating2 != null) {
                setOverallRating(rating2);
            }
            Uri uri = mediaMetadata.f57536m;
            if (uri != null || mediaMetadata.f57534k != null) {
                setArtworkUri(uri);
                setArtworkData(mediaMetadata.f57534k, mediaMetadata.f57535l);
            }
            Integer num = mediaMetadata.f57537n;
            if (num != null) {
                setTrackNumber(num);
            }
            Integer num2 = mediaMetadata.f57538o;
            if (num2 != null) {
                setTotalTrackCount(num2);
            }
            Integer num3 = mediaMetadata.f57539p;
            if (num3 != null) {
                setFolderType(num3);
            }
            Boolean bool = mediaMetadata.f57540q;
            if (bool != null) {
                setIsBrowsable(bool);
            }
            Boolean bool2 = mediaMetadata.f57541r;
            if (bool2 != null) {
                setIsPlayable(bool2);
            }
            Integer num4 = mediaMetadata.f57542s;
            if (num4 != null) {
                setRecordingYear(num4);
            }
            Integer num5 = mediaMetadata.f57543t;
            if (num5 != null) {
                setRecordingYear(num5);
            }
            Integer num6 = mediaMetadata.f57544u;
            if (num6 != null) {
                setRecordingMonth(num6);
            }
            Integer num7 = mediaMetadata.f57545v;
            if (num7 != null) {
                setRecordingDay(num7);
            }
            Integer num8 = mediaMetadata.f57546w;
            if (num8 != null) {
                setReleaseYear(num8);
            }
            Integer num9 = mediaMetadata.f57547x;
            if (num9 != null) {
                setReleaseMonth(num9);
            }
            Integer num10 = mediaMetadata.f57548y;
            if (num10 != null) {
                setReleaseDay(num10);
            }
            CharSequence charSequence8 = mediaMetadata.f57549z;
            if (charSequence8 != null) {
                setWriter(charSequence8);
            }
            CharSequence charSequence9 = mediaMetadata.A;
            if (charSequence9 != null) {
                setComposer(charSequence9);
            }
            CharSequence charSequence10 = mediaMetadata.B;
            if (charSequence10 != null) {
                setConductor(charSequence10);
            }
            Integer num11 = mediaMetadata.C;
            if (num11 != null) {
                setDiscNumber(num11);
            }
            Integer num12 = mediaMetadata.D;
            if (num12 != null) {
                setTotalDiscCount(num12);
            }
            CharSequence charSequence11 = mediaMetadata.E;
            if (charSequence11 != null) {
                setGenre(charSequence11);
            }
            CharSequence charSequence12 = mediaMetadata.F;
            if (charSequence12 != null) {
                setCompilation(charSequence12);
            }
            CharSequence charSequence13 = mediaMetadata.G;
            if (charSequence13 != null) {
                setStation(charSequence13);
            }
            Integer num13 = mediaMetadata.H;
            if (num13 != null) {
                setMediaType(num13);
            }
            Bundle bundle = mediaMetadata.I;
            if (bundle != null) {
                setExtras(bundle);
            }
            if (!mediaMetadata.J.isEmpty()) {
                setSupportedCommands(mediaMetadata.J);
            }
            return this;
        }

        public b populateFromMetadata(r rVar) {
            for (int i10 = 0; i10 < rVar.length(); i10++) {
                rVar.get(i10).populateMediaMetadata(this);
            }
            return this;
        }

        public b setAlbumArtist(@Nullable CharSequence charSequence) {
            this.f57553d = charSequence;
            return this;
        }

        public b setAlbumTitle(@Nullable CharSequence charSequence) {
            this.f57552c = charSequence;
            return this;
        }

        public b setArtist(@Nullable CharSequence charSequence) {
            this.f57551b = charSequence;
            return this;
        }

        @Deprecated
        public b setArtworkData(@Nullable byte[] bArr) {
            return setArtworkData(bArr, null);
        }

        public b setArtworkUri(@Nullable Uri uri) {
            this.f57562m = uri;
            return this;
        }

        public b setCompilation(@Nullable CharSequence charSequence) {
            this.E = charSequence;
            return this;
        }

        public b setComposer(@Nullable CharSequence charSequence) {
            this.f57575z = charSequence;
            return this;
        }

        public b setConductor(@Nullable CharSequence charSequence) {
            this.A = charSequence;
            return this;
        }

        public b setDescription(@Nullable CharSequence charSequence) {
            this.f57556g = charSequence;
            return this;
        }

        public b setDiscNumber(@Nullable Integer num) {
            this.B = num;
            return this;
        }

        public b setDisplayTitle(@Nullable CharSequence charSequence) {
            this.f57554e = charSequence;
            return this;
        }

        public b setDurationMs(@Nullable Long l10) {
            Assertions.checkArgument(l10 == null || l10.longValue() >= 0);
            this.f57557h = l10;
            return this;
        }

        public b setExtras(@Nullable Bundle bundle) {
            this.H = bundle;
            return this;
        }

        @Deprecated
        public b setFolderType(@Nullable Integer num) {
            this.f57565p = num;
            return this;
        }

        public b setGenre(@Nullable CharSequence charSequence) {
            this.D = charSequence;
            return this;
        }

        public b setIsBrowsable(@Nullable Boolean bool) {
            this.f57566q = bool;
            return this;
        }

        public b setIsPlayable(@Nullable Boolean bool) {
            this.f57567r = bool;
            return this;
        }

        public b setMediaType(@Nullable Integer num) {
            this.G = num;
            return this;
        }

        public b setOverallRating(@Nullable Rating rating) {
            this.f57559j = rating;
            return this;
        }

        public b setRecordingDay(@IntRange(from = 1, to = 31) @Nullable Integer num) {
            this.f57570u = num;
            return this;
        }

        public b setRecordingMonth(@IntRange(from = 1, to = 12) @Nullable Integer num) {
            this.f57569t = num;
            return this;
        }

        public b setRecordingYear(@Nullable Integer num) {
            this.f57568s = num;
            return this;
        }

        public b setReleaseDay(@IntRange(from = 1, to = 31) @Nullable Integer num) {
            this.f57573x = num;
            return this;
        }

        public b setReleaseMonth(@IntRange(from = 1, to = 12) @Nullable Integer num) {
            this.f57572w = num;
            return this;
        }

        public b setReleaseYear(@Nullable Integer num) {
            this.f57571v = num;
            return this;
        }

        public b setStation(@Nullable CharSequence charSequence) {
            this.F = charSequence;
            return this;
        }

        public b setSubtitle(@Nullable CharSequence charSequence) {
            this.f57555f = charSequence;
            return this;
        }

        public b setSupportedCommands(List<String> list) {
            this.I = ImmutableList.copyOf((Collection) list);
            return this;
        }

        public b setTitle(@Nullable CharSequence charSequence) {
            this.f57550a = charSequence;
            return this;
        }

        public b setTotalDiscCount(@Nullable Integer num) {
            this.C = num;
            return this;
        }

        public b setTotalTrackCount(@Nullable Integer num) {
            this.f57564o = num;
            return this;
        }

        public b setTrackNumber(@Nullable Integer num) {
            this.f57563n = num;
            return this;
        }

        public b setUserRating(@Nullable Rating rating) {
            this.f57558i = rating;
            return this;
        }

        public b setWriter(@Nullable CharSequence charSequence) {
            this.f57574y = charSequence;
            return this;
        }

        @Deprecated
        public b setYear(@Nullable Integer num) {
            return setRecordingYear(num);
        }

        public b() {
            this.I = ImmutableList.of();
        }

        public b setArtworkData(@Nullable byte[] bArr, @Nullable Integer num) {
            this.f57560k = bArr == null ? null : (byte[]) bArr.clone();
            this.f57561l = num;
            return this;
        }

        private b(MediaMetadata mediaMetadata) {
            this.f57550a = mediaMetadata.f57524a;
            this.f57551b = mediaMetadata.f57525b;
            this.f57552c = mediaMetadata.f57526c;
            this.f57553d = mediaMetadata.f57527d;
            this.f57554e = mediaMetadata.f57528e;
            this.f57555f = mediaMetadata.f57529f;
            this.f57556g = mediaMetadata.f57530g;
            this.f57557h = mediaMetadata.f57531h;
            this.f57558i = mediaMetadata.f57532i;
            this.f57559j = mediaMetadata.f57533j;
            this.f57560k = mediaMetadata.f57534k;
            this.f57561l = mediaMetadata.f57535l;
            this.f57562m = mediaMetadata.f57536m;
            this.f57563n = mediaMetadata.f57537n;
            this.f57564o = mediaMetadata.f57538o;
            this.f57565p = mediaMetadata.f57539p;
            this.f57566q = mediaMetadata.f57540q;
            this.f57567r = mediaMetadata.f57541r;
            this.f57568s = mediaMetadata.f57543t;
            this.f57569t = mediaMetadata.f57544u;
            this.f57570u = mediaMetadata.f57545v;
            this.f57571v = mediaMetadata.f57546w;
            this.f57572w = mediaMetadata.f57547x;
            this.f57573x = mediaMetadata.f57548y;
            this.f57574y = mediaMetadata.f57549z;
            this.f57575z = mediaMetadata.A;
            this.A = mediaMetadata.B;
            this.B = mediaMetadata.C;
            this.C = mediaMetadata.D;
            this.D = mediaMetadata.E;
            this.E = mediaMetadata.F;
            this.F = mediaMetadata.G;
            this.G = mediaMetadata.H;
            this.I = mediaMetadata.J;
            this.H = mediaMetadata.I;
        }

        public b populateFromMetadata(List<r> list) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                r rVar = list.get(i10);
                for (int i11 = 0; i11 < rVar.length(); i11++) {
                    rVar.get(i11).populateMediaMetadata(this);
                }
            }
            return this;
        }
    }

    private static int a(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
                return 1;
            case 20:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            default:
                return 0;
            case 21:
                return 2;
            case 22:
                return 3;
            case 23:
                return 4;
            case 24:
                return 5;
            case 25:
                return 6;
        }
    }

    private static int b(int i10) {
        switch (i10) {
            case 1:
                return 0;
            case 2:
                return 21;
            case 3:
                return 22;
            case 4:
                return 23;
            case 5:
                return 24;
            case 6:
                return 25;
            default:
                return 20;
        }
    }

    public static MediaMetadata fromBundle(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        b bVar = new b();
        b description = bVar.setTitle(bundle.getCharSequence(L)).setArtist(bundle.getCharSequence(M)).setAlbumTitle(bundle.getCharSequence(N)).setAlbumArtist(bundle.getCharSequence(O)).setDisplayTitle(bundle.getCharSequence(P)).setSubtitle(bundle.getCharSequence(Q)).setDescription(bundle.getCharSequence(R));
        byte[] byteArray = bundle.getByteArray(U);
        String str = f57517n0;
        description.setArtworkData(byteArray, bundle.containsKey(str) ? Integer.valueOf(bundle.getInt(str)) : null).setArtworkUri((Uri) bundle.getParcelable(V)).setWriter(bundle.getCharSequence(f57510g0)).setComposer(bundle.getCharSequence(f57511h0)).setConductor(bundle.getCharSequence(f57512i0)).setGenre(bundle.getCharSequence(f57515l0)).setCompilation(bundle.getCharSequence(f57516m0)).setStation(bundle.getCharSequence(f57518o0)).setExtras(bundle.getBundle(f57523t0));
        String str2 = S;
        if (bundle.containsKey(str2) && (bundle3 = bundle.getBundle(str2)) != null) {
            bVar.setUserRating(Rating.fromBundle(bundle3));
        }
        String str3 = T;
        if (bundle.containsKey(str3) && (bundle2 = bundle.getBundle(str3)) != null) {
            bVar.setOverallRating(Rating.fromBundle(bundle2));
        }
        String str4 = f57521r0;
        if (bundle.containsKey(str4)) {
            bVar.setDurationMs(Long.valueOf(bundle.getLong(str4)));
        }
        String str5 = W;
        if (bundle.containsKey(str5)) {
            bVar.setTrackNumber(Integer.valueOf(bundle.getInt(str5)));
        }
        String str6 = X;
        if (bundle.containsKey(str6)) {
            bVar.setTotalTrackCount(Integer.valueOf(bundle.getInt(str6)));
        }
        String str7 = Y;
        if (bundle.containsKey(str7)) {
            bVar.setFolderType(Integer.valueOf(bundle.getInt(str7)));
        }
        String str8 = f57520q0;
        if (bundle.containsKey(str8)) {
            bVar.setIsBrowsable(Boolean.valueOf(bundle.getBoolean(str8)));
        }
        String str9 = Z;
        if (bundle.containsKey(str9)) {
            bVar.setIsPlayable(Boolean.valueOf(bundle.getBoolean(str9)));
        }
        String str10 = f57504a0;
        if (bundle.containsKey(str10)) {
            bVar.setRecordingYear(Integer.valueOf(bundle.getInt(str10)));
        }
        String str11 = f57505b0;
        if (bundle.containsKey(str11)) {
            bVar.setRecordingMonth(Integer.valueOf(bundle.getInt(str11)));
        }
        String str12 = f57506c0;
        if (bundle.containsKey(str12)) {
            bVar.setRecordingDay(Integer.valueOf(bundle.getInt(str12)));
        }
        String str13 = f57507d0;
        if (bundle.containsKey(str13)) {
            bVar.setReleaseYear(Integer.valueOf(bundle.getInt(str13)));
        }
        String str14 = f57508e0;
        if (bundle.containsKey(str14)) {
            bVar.setReleaseMonth(Integer.valueOf(bundle.getInt(str14)));
        }
        String str15 = f57509f0;
        if (bundle.containsKey(str15)) {
            bVar.setReleaseDay(Integer.valueOf(bundle.getInt(str15)));
        }
        String str16 = f57513j0;
        if (bundle.containsKey(str16)) {
            bVar.setDiscNumber(Integer.valueOf(bundle.getInt(str16)));
        }
        String str17 = f57514k0;
        if (bundle.containsKey(str17)) {
            bVar.setTotalDiscCount(Integer.valueOf(bundle.getInt(str17)));
        }
        String str18 = f57519p0;
        if (bundle.containsKey(str18)) {
            bVar.setMediaType(Integer.valueOf(bundle.getInt(str18)));
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList(f57522s0);
        if (stringArrayList != null) {
            bVar.setSupportedCommands(stringArrayList);
        }
        return bVar.build();
    }

    public b buildUpon() {
        return new b();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaMetadata.class != obj.getClass()) {
            return false;
        }
        MediaMetadata mediaMetadata = (MediaMetadata) obj;
        if (Objects.equals(this.f57524a, mediaMetadata.f57524a) && Objects.equals(this.f57525b, mediaMetadata.f57525b) && Objects.equals(this.f57526c, mediaMetadata.f57526c) && Objects.equals(this.f57527d, mediaMetadata.f57527d) && Objects.equals(this.f57528e, mediaMetadata.f57528e) && Objects.equals(this.f57529f, mediaMetadata.f57529f) && Objects.equals(this.f57530g, mediaMetadata.f57530g) && Objects.equals(this.f57531h, mediaMetadata.f57531h) && Objects.equals(this.f57532i, mediaMetadata.f57532i) && Objects.equals(this.f57533j, mediaMetadata.f57533j) && Arrays.equals(this.f57534k, mediaMetadata.f57534k) && Objects.equals(this.f57535l, mediaMetadata.f57535l) && Objects.equals(this.f57536m, mediaMetadata.f57536m) && Objects.equals(this.f57537n, mediaMetadata.f57537n) && Objects.equals(this.f57538o, mediaMetadata.f57538o) && Objects.equals(this.f57539p, mediaMetadata.f57539p) && Objects.equals(this.f57540q, mediaMetadata.f57540q) && Objects.equals(this.f57541r, mediaMetadata.f57541r) && Objects.equals(this.f57543t, mediaMetadata.f57543t) && Objects.equals(this.f57544u, mediaMetadata.f57544u) && Objects.equals(this.f57545v, mediaMetadata.f57545v) && Objects.equals(this.f57546w, mediaMetadata.f57546w) && Objects.equals(this.f57547x, mediaMetadata.f57547x) && Objects.equals(this.f57548y, mediaMetadata.f57548y) && Objects.equals(this.f57549z, mediaMetadata.f57549z) && Objects.equals(this.A, mediaMetadata.A) && Objects.equals(this.B, mediaMetadata.B) && Objects.equals(this.C, mediaMetadata.C) && Objects.equals(this.D, mediaMetadata.D) && Objects.equals(this.E, mediaMetadata.E) && Objects.equals(this.F, mediaMetadata.F) && Objects.equals(this.G, mediaMetadata.G) && Objects.equals(this.H, mediaMetadata.H) && Objects.equals(this.J, mediaMetadata.J)) {
            if ((this.I == null) == (mediaMetadata.I == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f57524a, this.f57525b, this.f57526c, this.f57527d, this.f57528e, this.f57529f, this.f57530g, this.f57531h, this.f57532i, this.f57533j, Integer.valueOf(Arrays.hashCode(this.f57534k)), this.f57535l, this.f57536m, this.f57537n, this.f57538o, this.f57539p, this.f57540q, this.f57541r, this.f57543t, this.f57544u, this.f57545v, this.f57546w, this.f57547x, this.f57548y, this.f57549z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, Boolean.valueOf(this.I == null), this.J);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f57524a;
        if (charSequence != null) {
            bundle.putCharSequence(L, charSequence);
        }
        CharSequence charSequence2 = this.f57525b;
        if (charSequence2 != null) {
            bundle.putCharSequence(M, charSequence2);
        }
        CharSequence charSequence3 = this.f57526c;
        if (charSequence3 != null) {
            bundle.putCharSequence(N, charSequence3);
        }
        CharSequence charSequence4 = this.f57527d;
        if (charSequence4 != null) {
            bundle.putCharSequence(O, charSequence4);
        }
        CharSequence charSequence5 = this.f57528e;
        if (charSequence5 != null) {
            bundle.putCharSequence(P, charSequence5);
        }
        CharSequence charSequence6 = this.f57529f;
        if (charSequence6 != null) {
            bundle.putCharSequence(Q, charSequence6);
        }
        CharSequence charSequence7 = this.f57530g;
        if (charSequence7 != null) {
            bundle.putCharSequence(R, charSequence7);
        }
        Long l10 = this.f57531h;
        if (l10 != null) {
            bundle.putLong(f57521r0, l10.longValue());
        }
        byte[] bArr = this.f57534k;
        if (bArr != null) {
            bundle.putByteArray(U, bArr);
        }
        Uri uri = this.f57536m;
        if (uri != null) {
            bundle.putParcelable(V, uri);
        }
        CharSequence charSequence8 = this.f57549z;
        if (charSequence8 != null) {
            bundle.putCharSequence(f57510g0, charSequence8);
        }
        CharSequence charSequence9 = this.A;
        if (charSequence9 != null) {
            bundle.putCharSequence(f57511h0, charSequence9);
        }
        CharSequence charSequence10 = this.B;
        if (charSequence10 != null) {
            bundle.putCharSequence(f57512i0, charSequence10);
        }
        CharSequence charSequence11 = this.E;
        if (charSequence11 != null) {
            bundle.putCharSequence(f57515l0, charSequence11);
        }
        CharSequence charSequence12 = this.F;
        if (charSequence12 != null) {
            bundle.putCharSequence(f57516m0, charSequence12);
        }
        CharSequence charSequence13 = this.G;
        if (charSequence13 != null) {
            bundle.putCharSequence(f57518o0, charSequence13);
        }
        Rating rating = this.f57532i;
        if (rating != null) {
            bundle.putBundle(S, rating.toBundle());
        }
        Rating rating2 = this.f57533j;
        if (rating2 != null) {
            bundle.putBundle(T, rating2.toBundle());
        }
        Integer num = this.f57537n;
        if (num != null) {
            bundle.putInt(W, num.intValue());
        }
        Integer num2 = this.f57538o;
        if (num2 != null) {
            bundle.putInt(X, num2.intValue());
        }
        Integer num3 = this.f57539p;
        if (num3 != null) {
            bundle.putInt(Y, num3.intValue());
        }
        Boolean bool = this.f57540q;
        if (bool != null) {
            bundle.putBoolean(f57520q0, bool.booleanValue());
        }
        Boolean bool2 = this.f57541r;
        if (bool2 != null) {
            bundle.putBoolean(Z, bool2.booleanValue());
        }
        Integer num4 = this.f57543t;
        if (num4 != null) {
            bundle.putInt(f57504a0, num4.intValue());
        }
        Integer num5 = this.f57544u;
        if (num5 != null) {
            bundle.putInt(f57505b0, num5.intValue());
        }
        Integer num6 = this.f57545v;
        if (num6 != null) {
            bundle.putInt(f57506c0, num6.intValue());
        }
        Integer num7 = this.f57546w;
        if (num7 != null) {
            bundle.putInt(f57507d0, num7.intValue());
        }
        Integer num8 = this.f57547x;
        if (num8 != null) {
            bundle.putInt(f57508e0, num8.intValue());
        }
        Integer num9 = this.f57548y;
        if (num9 != null) {
            bundle.putInt(f57509f0, num9.intValue());
        }
        Integer num10 = this.C;
        if (num10 != null) {
            bundle.putInt(f57513j0, num10.intValue());
        }
        Integer num11 = this.D;
        if (num11 != null) {
            bundle.putInt(f57514k0, num11.intValue());
        }
        Integer num12 = this.f57535l;
        if (num12 != null) {
            bundle.putInt(f57517n0, num12.intValue());
        }
        Integer num13 = this.H;
        if (num13 != null) {
            bundle.putInt(f57519p0, num13.intValue());
        }
        if (!this.J.isEmpty()) {
            bundle.putStringArrayList(f57522s0, new ArrayList<>(this.J));
        }
        Bundle bundle2 = this.I;
        if (bundle2 != null) {
            bundle.putBundle(f57523t0, bundle2);
        }
        return bundle;
    }

    private MediaMetadata(b bVar) {
        Boolean boolValueOf = bVar.f57566q;
        Integer numValueOf = bVar.f57565p;
        Integer numValueOf2 = bVar.G;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                numValueOf = Integer.valueOf(numValueOf2 != null ? a(numValueOf2.intValue()) : 0);
            }
        } else if (numValueOf != null) {
            boolean z10 = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z10);
            if (z10 && numValueOf2 == null) {
                numValueOf2 = Integer.valueOf(b(numValueOf.intValue()));
            }
        }
        this.f57524a = bVar.f57550a;
        this.f57525b = bVar.f57551b;
        this.f57526c = bVar.f57552c;
        this.f57527d = bVar.f57553d;
        this.f57528e = bVar.f57554e;
        this.f57529f = bVar.f57555f;
        this.f57530g = bVar.f57556g;
        this.f57531h = bVar.f57557h;
        this.f57532i = bVar.f57558i;
        this.f57533j = bVar.f57559j;
        this.f57534k = bVar.f57560k;
        this.f57535l = bVar.f57561l;
        this.f57536m = bVar.f57562m;
        this.f57537n = bVar.f57563n;
        this.f57538o = bVar.f57564o;
        this.f57539p = numValueOf;
        this.f57540q = boolValueOf;
        this.f57541r = bVar.f57567r;
        this.f57542s = bVar.f57568s;
        this.f57543t = bVar.f57568s;
        this.f57544u = bVar.f57569t;
        this.f57545v = bVar.f57570u;
        this.f57546w = bVar.f57571v;
        this.f57547x = bVar.f57572w;
        this.f57548y = bVar.f57573x;
        this.f57549z = bVar.f57574y;
        this.A = bVar.f57575z;
        this.B = bVar.A;
        this.C = bVar.B;
        this.D = bVar.C;
        this.E = bVar.D;
        this.F = bVar.E;
        this.G = bVar.F;
        this.H = numValueOf2;
        this.J = bVar.I;
        this.I = bVar.H;
    }
}
