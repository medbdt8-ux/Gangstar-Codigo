package androidx.compose.runtime;

import androidx.collection.ObjectIntMap;
import androidx.compose.runtime.snapshots.StateObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface DerivedState<T> extends State<T> {

    public interface Record<T> {
        T getCurrentValue();

        @NotNull
        ObjectIntMap<StateObject> getDependencies();
    }

    @NotNull
    Record<T> getCurrentRecord();

    @Nullable
    SnapshotMutationPolicy<T> getPolicy();
}
