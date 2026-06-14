package io.bidmachine.media3.exoplayer.dash.manifest;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.dash.f;
import io.bidmachine.media3.exoplayer.dash.manifest.a;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import s7.d;
import s7.h;

/* JADX INFO: loaded from: classes9.dex */
public abstract class Representation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f59149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Format f59150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImmutableList f59151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f59152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f59153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f59154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f59155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h f59156h;

    public static class SingleSegmentRepresentation extends Representation {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Uri f59157i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f59158j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f59159k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final h f59160l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final io.bidmachine.media3.exoplayer.dash.manifest.b f59161m;

        public SingleSegmentRepresentation(long j10, Format format, List<s7.b> list, a.e eVar, @Nullable List<d> list2, List<d> list3, List<d> list4, @Nullable String str, long j11) {
            super(j10, format, list, eVar, list2, list3, list4);
            this.f59157i = Uri.parse(list.get(0).f82449a);
            h index = eVar.getIndex();
            this.f59160l = index;
            this.f59159k = str;
            this.f59158j = j11;
            this.f59161m = index != null ? null : new io.bidmachine.media3.exoplayer.dash.manifest.b(new h(null, 0L, j11));
        }

        public static SingleSegmentRepresentation newInstance(long j10, Format format, String str, long j11, long j12, long j13, long j14, List<d> list, @Nullable String str2, long j15) {
            return new SingleSegmentRepresentation(j10, format, ImmutableList.of(new s7.b(str)), new a.e(new h(null, j11, (j12 - j11) + 1), 1L, 0L, j13, (j14 - j13) + 1), list, ImmutableList.of(), ImmutableList.of(), str2, j15);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.Representation
        @Nullable
        public String getCacheKey() {
            return this.f59159k;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.Representation
        @Nullable
        public f getIndex() {
            return this.f59161m;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.Representation
        @Nullable
        public h getIndexUri() {
            return this.f59160l;
        }
    }

    public static class b extends Representation implements f {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final a.AbstractC0839a f59162i;

        public b(long j10, Format format, List<s7.b> list, a.AbstractC0839a abstractC0839a, @Nullable List<d> list2, List<d> list3, List<d> list4) {
            super(j10, format, list, abstractC0839a, list2, list3, list4);
            this.f59162i = abstractC0839a;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.f
        public long getAvailableSegmentCount(long j10, long j11) {
            return this.f59162i.getAvailableSegmentCount(j10, j11);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.Representation
        @Nullable
        public String getCacheKey() {
            return null;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.f
        public long getDurationUs(long j10, long j11) {
            return this.f59162i.getSegmentDurationUs(j10, j11);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.f
        public long getFirstAvailableSegmentNum(long j10, long j11) {
            return this.f59162i.getFirstAvailableSegmentNum(j10, j11);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.f
        public long getFirstSegmentNum() {
            return this.f59162i.getFirstSegmentNum();
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.Representation
        public f getIndex() {
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.manifest.Representation
        @Nullable
        public h getIndexUri() {
            return null;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.f
        public long getNextSegmentAvailableTimeUs(long j10, long j11) {
            return this.f59162i.getNextSegmentAvailableTimeUs(j10, j11);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.f
        public long getSegmentCount(long j10) {
            return this.f59162i.getSegmentCount(j10);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.f
        public long getSegmentNum(long j10, long j11) {
            return this.f59162i.getSegmentNum(j10, j11);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.f
        public h getSegmentUrl(long j10) {
            return this.f59162i.getSegmentUrl(this, j10);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.f
        public long getTimeUs(long j10) {
            return this.f59162i.getSegmentTimeUs(j10);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.f
        public boolean isExplicit() {
            return this.f59162i.isExplicit();
        }
    }

    public static Representation newInstance(long j10, Format format, List<s7.b> list, io.bidmachine.media3.exoplayer.dash.manifest.a aVar) {
        return newInstance(j10, format, list, aVar, null, ImmutableList.of(), ImmutableList.of(), null);
    }

    @Nullable
    public abstract String getCacheKey();

    @Nullable
    public abstract f getIndex();

    @Nullable
    public abstract h getIndexUri();

    @Nullable
    public h getInitializationUri() {
        return this.f59156h;
    }

    private Representation(long j10, Format format, List list, io.bidmachine.media3.exoplayer.dash.manifest.a aVar, List list2, List list3, List list4) {
        Assertions.checkArgument(!list.isEmpty());
        this.f59149a = j10;
        this.f59150b = format;
        this.f59151c = ImmutableList.copyOf((Collection) list);
        this.f59153e = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.f59154f = list3;
        this.f59155g = list4;
        this.f59156h = aVar.getInitialization(this);
        this.f59152d = aVar.getPresentationTimeOffsetUs();
    }

    public static Representation newInstance(long j10, Format format, List<s7.b> list, io.bidmachine.media3.exoplayer.dash.manifest.a aVar, @Nullable List<d> list2, List<d> list3, List<d> list4, @Nullable String str) {
        if (aVar instanceof a.e) {
            return new SingleSegmentRepresentation(j10, format, list, (a.e) aVar, list2, list3, list4, str, -1L);
        }
        if (aVar instanceof a.AbstractC0839a) {
            return new b(j10, format, list, (a.AbstractC0839a) aVar, list2, list3, list4);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }
}
