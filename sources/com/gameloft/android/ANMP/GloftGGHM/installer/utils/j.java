package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class j extends ZipInputStream {
    public j(InputStream inputStream) {
        super(inputStream);
    }

    public long getBytesRead() {
        return ((ZipInputStream) this).inf.getBytesRead();
    }

    public long getRemaining() {
        return ((ZipInputStream) this).inf.getRemaining();
    }

    public long getTotalIn() {
        return ((ZipInputStream) this).inf.getTotalIn();
    }

    public long getTotalOut() {
        return ((ZipInputStream) this).inf.getTotalOut();
    }
}
