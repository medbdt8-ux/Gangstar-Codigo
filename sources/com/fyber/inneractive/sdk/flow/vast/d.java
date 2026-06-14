package com.fyber.inneractive.sdk.flow.vast;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.v;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f15942b;

    public d(int i10, int i11) {
        int i12 = i10 * i11;
        this.f15941a = i12;
        float f10 = i10 / i11;
        this.f15942b = f10;
        IAlog.a("IACompanionAdsPriorityComparator: screenWidth = %s, screenHeight = %s, mMaxArea = %s, mAspectRatio = %s", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Float.valueOf(f10));
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        com.fyber.inneractive.sdk.model.vast.c cVar = (com.fyber.inneractive.sdk.model.vast.c) obj;
        com.fyber.inneractive.sdk.model.vast.c cVar2 = (com.fyber.inneractive.sdk.model.vast.c) obj2;
        int iA = v.a(cVar.f16117h, cVar2.f16117h);
        if (iA != 0) {
            return iA;
        }
        com.fyber.inneractive.sdk.model.vast.i iVar = cVar.f16110a;
        com.fyber.inneractive.sdk.model.vast.i iVar2 = com.fyber.inneractive.sdk.model.vast.i.Html;
        int i10 = Integer.MAX_VALUE;
        int i11 = iVar == iVar2 ? 1 : iVar == com.fyber.inneractive.sdk.model.vast.i.Iframe ? 2 : iVar == com.fyber.inneractive.sdk.model.vast.i.Static ? 3 : Integer.MAX_VALUE;
        com.fyber.inneractive.sdk.model.vast.i iVar3 = cVar2.f16110a;
        if (iVar3 == iVar2) {
            i10 = 1;
        } else if (iVar3 == com.fyber.inneractive.sdk.model.vast.i.Iframe) {
            i10 = 2;
        } else if (iVar3 == com.fyber.inneractive.sdk.model.vast.i.Static) {
            i10 = 3;
        }
        int iA2 = v.a(i11, i10);
        if (iA2 != 0) {
            return iA2;
        }
        int iCompare = Float.compare(Math.abs((cVar.f16112c / cVar.f16113d) - this.f15942b), Math.abs((cVar2.f16112c / cVar2.f16113d) - this.f15942b));
        if (iCompare != 0) {
            return iCompare;
        }
        return v.a(Math.abs((cVar.f16112c * cVar.f16113d) - this.f15941a), Math.abs((cVar2.f16112c * cVar2.f16113d) - this.f15941a));
    }
}
