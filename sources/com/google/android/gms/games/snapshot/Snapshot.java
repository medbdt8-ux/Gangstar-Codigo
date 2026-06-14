package com.google.android.gms.games.snapshot;

import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.data.Freezable;

/* JADX INFO: loaded from: classes5.dex */
public interface Snapshot extends Freezable<Snapshot>, Parcelable {
    @NonNull
    SnapshotMetadata getMetadata();

    @NonNull
    SnapshotContents getSnapshotContents();
}
