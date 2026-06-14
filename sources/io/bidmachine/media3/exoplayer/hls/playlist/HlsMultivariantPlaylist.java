package io.bidmachine.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import v7.d;

/* JADX INFO: loaded from: classes9.dex */
public final class HlsMultivariantPlaylist extends d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HlsMultivariantPlaylist f59640n = new HlsMultivariantPlaylist("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f59641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f59642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f59643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f59644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f59645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f59646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Format f59647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f59648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f59649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f59650m;

    public static final class Variant {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f59651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Format f59652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f59653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f59654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f59655e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f59656f;

        public Variant(Uri uri, Format format, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.f59651a = uri;
            this.f59652b = format;
            this.f59653c = str;
            this.f59654d = str2;
            this.f59655e = str3;
            this.f59656f = str4;
        }

        public static Variant createMediaPlaylistVariantUrl(Uri uri) {
            return new Variant(uri, new Format.b().setId("0").setContainerMimeType("application/x-mpegURL").build(), null, null, null, null);
        }

        public Variant copyWithFormat(Format format) {
            return new Variant(this.f59651a, format, this.f59653c, this.f59654d, this.f59655e, this.f59656f);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f59657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Format f59658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f59659c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f59660d;

        public a(@Nullable Uri uri, Format format, String str, String str2) {
            this.f59657a = uri;
            this.f59658b = format;
            this.f59659c = str;
            this.f59660d = str2;
        }
    }

    public HlsMultivariantPlaylist(String str, List<String> list, List<Variant> list2, List<a> list3, List<a> list4, List<a> list5, List<a> list6, @Nullable Format format, @Nullable List<Format> list7, boolean z10, Map<String, String> map, List<DrmInitData> list8) {
        super(str, list, z10);
        this.f59641d = Collections.unmodifiableList(c(list2, list3, list4, list5, list6));
        this.f59642e = Collections.unmodifiableList(list2);
        this.f59643f = Collections.unmodifiableList(list3);
        this.f59644g = Collections.unmodifiableList(list4);
        this.f59645h = Collections.unmodifiableList(list5);
        this.f59646i = Collections.unmodifiableList(list6);
        this.f59647j = format;
        this.f59648k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f59649l = Collections.unmodifiableMap(map);
        this.f59650m = Collections.unmodifiableList(list8);
    }

    private static void a(List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = ((a) list.get(i10)).f59657a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    private static List b(List list, int i10, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            Object obj = list.get(i11);
            int i12 = 0;
            while (true) {
                if (i12 < list2.size()) {
                    StreamKey streamKey = (StreamKey) list2.get(i12);
                    if (streamKey.f57633b == i10 && streamKey.f57634c == i11) {
                        arrayList.add(obj);
                        break;
                    }
                    i12++;
                }
            }
        }
        return arrayList;
    }

    private static List c(List list, List list2, List list3, List list4, List list5) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = ((Variant) list.get(i10)).f59651a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        a(list2, arrayList);
        a(list3, arrayList);
        a(list4, arrayList);
        a(list5, arrayList);
        return arrayList;
    }

    public static HlsMultivariantPlaylist createSingleVariantMultivariantPlaylist(String str) {
        return new HlsMultivariantPlaylist("", Collections.emptyList(), Collections.singletonList(Variant.createMediaPlaylistVariantUrl(Uri.parse(str))), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
    }

    @Override // v7.d, io.bidmachine.media3.exoplayer.offline.u
    public /* bridge */ /* synthetic */ Object copy(List list) {
        return copy((List<StreamKey>) list);
    }

    @Override // v7.d, io.bidmachine.media3.exoplayer.offline.u
    public HlsMultivariantPlaylist copy(List<StreamKey> list) {
        return new HlsMultivariantPlaylist(this.f82865a, this.f82866b, b(this.f59642e, 0, list), Collections.emptyList(), b(this.f59644g, 1, list), b(this.f59645h, 2, list), Collections.emptyList(), this.f59647j, this.f59648k, this.f82867c, this.f59649l, this.f59650m);
    }
}
