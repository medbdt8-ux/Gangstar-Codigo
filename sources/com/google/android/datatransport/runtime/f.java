package com.google.android.datatransport.runtime;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.Encoding;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface f extends e {
    @Override // com.google.android.datatransport.runtime.e
    @Nullable
    /* synthetic */ byte[] getExtras();

    @Override // com.google.android.datatransport.runtime.e
    @NonNull
    /* synthetic */ String getName();

    Set<Encoding> getSupportedEncodings();
}
