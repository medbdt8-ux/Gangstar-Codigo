package com.google.android.gms.games.event;

import androidx.annotation.NonNull;
import com.google.android.gms.common.data.AbstractDataBuffer;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes5.dex */
public final class EventBuffer extends AbstractDataBuffer<Event> {
    public EventBuffer(@NonNull DataHolder dataHolder) {
        super(dataHolder);
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @NonNull
    public Event get(int i10) {
        return new EventRef(this.mDataHolder, i10);
    }
}
