package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.z0;

/* JADX INFO: loaded from: classes5.dex */
public interface t {
    Format getFormat(int i10);

    int getIndexInTrackGroup(int i10);

    z0 getTrackGroup();

    int getType();

    int indexOf(int i10);

    int indexOf(Format format);

    int length();
}
