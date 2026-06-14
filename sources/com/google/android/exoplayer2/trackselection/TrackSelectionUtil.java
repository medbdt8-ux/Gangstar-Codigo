package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.b1;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.q;
import com.google.android.exoplayer2.trackselection.s;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.x3;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class TrackSelectionUtil {

    public interface a {
        q a(q.a aVar);
    }

    public static x3 buildTracks(s.a aVar, t[] tVarArr) {
        List[] listArr = new List[tVarArr.length];
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            t tVar = tVarArr[i10];
            listArr[i10] = tVar != null ? ImmutableList.of(tVar) : ImmutableList.of();
        }
        return buildTracks(aVar, (List<? extends t>[]) listArr);
    }

    public static i.a createFallbackOptions(q qVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = qVar.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (qVar.isBlacklisted(i11, jElapsedRealtime)) {
                i10++;
            }
        }
        return new i.a(1, 0, length, i10);
    }

    public static q[] createTrackSelectionsForDefinitions(q.a[] aVarArr, a aVar) {
        q[] qVarArr = new q[aVarArr.length];
        boolean z10 = false;
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            q.a aVar2 = aVarArr[i10];
            if (aVar2 != null) {
                int[] iArr = aVar2.f24381b;
                if (iArr.length <= 1 || z10) {
                    qVarArr[i10] = new r(aVar2.f24380a, iArr[0], aVar2.f24382c);
                } else {
                    qVarArr[i10] = aVar.a(aVar2);
                    z10 = true;
                }
            }
        }
        return qVarArr;
    }

    public static DefaultTrackSelector.Parameters updateParametersWithOverride(DefaultTrackSelector.Parameters parameters, int i10, b1 b1Var, boolean z10, @Nullable DefaultTrackSelector.d dVar) {
        DefaultTrackSelector.Parameters.a rendererDisabled = parameters.buildUpon().clearSelectionOverrides(i10).setRendererDisabled(i10, z10);
        if (dVar != null) {
            rendererDisabled.setSelectionOverride(i10, b1Var, dVar);
        }
        return rendererDisabled.build();
    }

    public static x3 buildTracks(s.a aVar, List<? extends t>[] listArr) {
        boolean z10;
        ImmutableList.a aVar2 = new ImmutableList.a();
        for (int i10 = 0; i10 < aVar.getRendererCount(); i10++) {
            b1 trackGroups = aVar.getTrackGroups(i10);
            List<? extends t> list = listArr[i10];
            for (int i11 = 0; i11 < trackGroups.f23698a; i11++) {
                z0 z0Var = trackGroups.get(i11);
                boolean z11 = aVar.getAdaptiveSupport(i10, i11, false) != 0;
                int i12 = z0Var.f23961a;
                int[] iArr = new int[i12];
                boolean[] zArr = new boolean[i12];
                for (int i13 = 0; i13 < z0Var.f23961a; i13++) {
                    iArr[i13] = aVar.getTrackSupport(i10, i11, i13);
                    int i14 = 0;
                    while (true) {
                        if (i14 >= list.size()) {
                            z10 = false;
                            break;
                        }
                        t tVar = list.get(i14);
                        if (tVar.getTrackGroup().equals(z0Var) && tVar.indexOf(i13) != -1) {
                            z10 = true;
                            break;
                        }
                        i14++;
                    }
                    zArr[i13] = z10;
                }
                aVar2.add((Object) new x3.a(z0Var, z11, iArr, zArr));
            }
        }
        b1 unmappedTrackGroups = aVar.getUnmappedTrackGroups();
        for (int i15 = 0; i15 < unmappedTrackGroups.f23698a; i15++) {
            z0 z0Var2 = unmappedTrackGroups.get(i15);
            int[] iArr2 = new int[z0Var2.f23961a];
            Arrays.fill(iArr2, 0);
            aVar2.add((Object) new x3.a(z0Var2, false, iArr2, new boolean[z0Var2.f23961a]));
        }
        return new x3(aVar2.build());
    }
}
