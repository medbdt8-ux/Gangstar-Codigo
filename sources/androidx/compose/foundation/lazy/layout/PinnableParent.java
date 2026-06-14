package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.ExperimentalFoundationApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalFoundationApi
public interface PinnableParent {

    @ExperimentalFoundationApi
    public interface PinnedItemsHandle {
        void unpin();
    }

    @NotNull
    PinnedItemsHandle pinItems();
}
