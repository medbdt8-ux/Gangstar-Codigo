package b6;

import android.content.Context;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface c {
    void getSCARBiddingSignals(Context context, List<UnityAdFormat> list, b bVar);

    void getSCARBiddingSignals(Context context, boolean z10, b bVar);

    void getSCARSignal(Context context, String str, UnityAdFormat unityAdFormat, b bVar);

    void getSCARSignal(Context context, String str, UnityAdFormat unityAdFormat, com.unity3d.scar.adapter.common.a aVar, f fVar);

    void getSCARSignalForHB(Context context, UnityAdFormat unityAdFormat, com.unity3d.scar.adapter.common.a aVar, f fVar);
}
