package com.bumptech.glide.manager;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
class b implements l {
    b() {
    }

    @Override // com.bumptech.glide.manager.l
    public void addListener(@NonNull m mVar) {
        mVar.onStart();
    }

    @Override // com.bumptech.glide.manager.l
    public void removeListener(@NonNull m mVar) {
    }
}
