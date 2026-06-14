package com.unity3d.services.ads.gmascar.utils;

import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface IScarAdFormatProvider {
    @NotNull
    List<UnityAdFormat> buildAdFormatList();
}
