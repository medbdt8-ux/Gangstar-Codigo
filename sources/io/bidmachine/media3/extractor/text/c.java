package io.bidmachine.media3.extractor.text;

import android.util.SparseArray;
import e8.g;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.k;
import io.bidmachine.media3.extractor.text.SubtitleParser;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f62183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SubtitleParser.a f62184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f62185c = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f62186e;

    public c(g gVar, SubtitleParser.a aVar) {
        this.f62183a = gVar;
        this.f62184b = aVar;
    }

    @Override // e8.g
    public void endTracks() {
        this.f62183a.endTracks();
        if (this.f62186e) {
            for (int i10 = 0; i10 < this.f62185c.size(); i10++) {
                ((e) this.f62185c.valueAt(i10)).shouldSuppressParsingErrors(true);
            }
        }
    }

    public void resetSubtitleParsers() {
        for (int i10 = 0; i10 < this.f62185c.size(); i10++) {
            ((e) this.f62185c.valueAt(i10)).resetSubtitleParser();
        }
    }

    @Override // e8.g
    public void seekMap(h hVar) {
        this.f62183a.seekMap(hVar);
    }

    @Override // e8.g
    public k track(int i10, int i11) {
        if (i11 != 3) {
            this.f62186e = true;
            return this.f62183a.track(i10, i11);
        }
        e eVar = (e) this.f62185c.get(i10);
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this.f62183a.track(i10, i11), this.f62184b);
        this.f62185c.put(i10, eVar2);
        return eVar2;
    }
}
