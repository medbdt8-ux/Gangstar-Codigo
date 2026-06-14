package com.bytedance.adsdk.ugeno.mzz;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class mml {
    static final /* synthetic */ boolean lnr = true;
    private final com.bytedance.adsdk.ugeno.mzz.qdl mml;
    private long[] mo;
    private boolean[] mzz;
    int[] qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    long[] f11859ud;

    static class qdl {
        List<lnr> qdl;

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        int f11860ud;

        qdl() {
        }

        void qdl() {
            this.qdl = null;
            this.f11860ud = 0;
        }
    }

    private static class ud implements Comparable<ud> {
        int qdl;

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        int f11861ud;

        private ud() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: qdl, reason: merged with bridge method [inline-methods] */
        public int compareTo(ud udVar) {
            int i10 = this.f11861ud;
            int i11 = udVar.f11861ud;
            return i10 != i11 ? i10 - i11 : this.qdl - udVar.qdl;
        }

        public String toString() {
            return "Order{order=" + this.f11861ud + ", index=" + this.qdl + '}';
        }
    }

    mml(com.bytedance.adsdk.ugeno.mzz.qdl qdlVar) {
        this.mml = qdlVar;
    }

    private int lnr(boolean z10) {
        return z10 ? this.mml.getPaddingTop() : this.mml.getPaddingStart();
    }

    private int mml(boolean z10) {
        return z10 ? this.mml.getPaddingBottom() : this.mml.getPaddingEnd();
    }

    private int mo(com.bytedance.adsdk.ugeno.mzz.ud udVar, boolean z10) {
        return z10 ? udVar.jtx() : udVar.bjy();
    }

    private int mzz(com.bytedance.adsdk.ugeno.mzz.ud udVar, boolean z10) {
        return z10 ? udVar.rdp() : udVar.exu();
    }

    int qdl(long j10) {
        return (int) j10;
    }

    int ud(long j10) {
        return (int) (j10 >> 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] qdl(View view, int i10, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.mml.getFlexItemCount();
        List<ud> listUd = ud(flexItemCount);
        ud udVar = new ud();
        if (view == null || !(layoutParams instanceof com.bytedance.adsdk.ugeno.mzz.ud)) {
            udVar.f11861ud = 1;
        } else {
            udVar.f11861ud = ((com.bytedance.adsdk.ugeno.mzz.ud) layoutParams).lnr();
        }
        if (i10 == -1 || i10 == flexItemCount || i10 >= this.mml.getFlexItemCount()) {
            udVar.qdl = flexItemCount;
        } else {
            udVar.qdl = i10;
            while (i10 < flexItemCount) {
                listUd.get(i10).qdl++;
                i10++;
            }
        }
        listUd.add(udVar);
        return qdl(flexItemCount + 1, listUd, sparseIntArray);
    }

    long ud(int i10, int i11) {
        return (((long) i10) & 4294967295L) | (((long) i11) << 32);
    }

    private int lnr(com.bytedance.adsdk.ugeno.mzz.ud udVar, boolean z10) {
        if (z10) {
            return udVar.exu();
        }
        return udVar.rdp();
    }

    private int mml(com.bytedance.adsdk.ugeno.mzz.ud udVar, boolean z10) {
        if (z10) {
            return udVar.bjy();
        }
        return udVar.jtx();
    }

    private List<ud> ud(int i10) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            com.bytedance.adsdk.ugeno.mzz.ud udVar = (com.bytedance.adsdk.ugeno.mzz.ud) this.mml.qdl(i11).getLayoutParams();
            ud udVar2 = new ud();
            udVar2.f11861ud = udVar.lnr();
            udVar2.qdl = i11;
            arrayList.add(udVar2);
        }
        return arrayList;
    }

    private void lnr(int i10) {
        boolean[] zArr = this.mzz;
        if (zArr == null) {
            this.mzz = new boolean[Math.max(i10, 10)];
        } else if (zArr.length < i10) {
            this.mzz = new boolean[Math.max(zArr.length * 2, i10)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    boolean ud(SparseIntArray sparseIntArray) {
        int flexItemCount = this.mml.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i10 = 0; i10 < flexItemCount; i10++) {
            View viewQdl = this.mml.qdl(i10);
            if (viewQdl != null && ((com.bytedance.adsdk.ugeno.mzz.ud) viewQdl.getLayoutParams()).lnr() != sparseIntArray.get(i10)) {
                return true;
            }
        }
        return false;
    }

    void ud(qdl qdlVar, int i10, int i11) {
        qdl(qdlVar, i11, i10, Integer.MAX_VALUE, 0, -1, (List<lnr>) null);
    }

    private int ud(boolean z10) {
        if (z10) {
            return this.mml.getPaddingEnd();
        }
        return this.mml.getPaddingBottom();
    }

    int[] qdl(SparseIntArray sparseIntArray) {
        int flexItemCount = this.mml.getFlexItemCount();
        return qdl(flexItemCount, ud(flexItemCount), sparseIntArray);
    }

    private int ud(View view, boolean z10) {
        if (z10) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int[] qdl(int i10, List<ud> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i10];
        int i11 = 0;
        for (ud udVar : list) {
            int i12 = udVar.qdl;
            iArr[i11] = i12;
            sparseIntArray.append(i12, udVar.f11861ud);
            i11++;
        }
        return iArr;
    }

    private int ud(com.bytedance.adsdk.ugeno.mzz.ud udVar, boolean z10) {
        if (z10) {
            return udVar.ud();
        }
        return udVar.qdl();
    }

    private void ud(int i10, int i11, lnr lnrVar, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int iMax;
        int i16 = lnrVar.mzz;
        float f10 = lnrVar.rq;
        float f11 = 0.0f;
        if (f10 <= 0.0f || i12 > i16) {
            return;
        }
        float f12 = (i16 - i12) / f10;
        lnrVar.mzz = i13 + lnrVar.mo;
        if (!z10) {
            lnrVar.f11858wd = Integer.MIN_VALUE;
        }
        int i17 = 0;
        boolean z11 = false;
        int i18 = 0;
        float f13 = 0.0f;
        while (i17 < lnrVar.jpc) {
            int i19 = lnrVar.bjy + i17;
            View viewUd = this.mml.ud(i19);
            if (viewUd == null || viewUd.getVisibility() == 8) {
                i14 = i16;
                i15 = i17;
            } else {
                com.bytedance.adsdk.ugeno.mzz.ud udVar = (com.bytedance.adsdk.ugeno.mzz.ud) viewUd.getLayoutParams();
                int flexDirection = this.mml.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewUd.getMeasuredHeight();
                    long[] jArr = this.mo;
                    if (jArr != null) {
                        measuredHeight = ud(jArr[i19]);
                    }
                    int measuredWidth = viewUd.getMeasuredWidth();
                    long[] jArr2 = this.mo;
                    if (jArr2 != null) {
                        measuredWidth = qdl(jArr2[i19]);
                    }
                    if (this.mzz[i19] || udVar.mzz() <= f11) {
                        i14 = i16;
                        i15 = i17;
                    } else {
                        float fMzz = measuredHeight - (udVar.mzz() * f12);
                        if (i17 == lnrVar.jpc - 1) {
                            fMzz += f13;
                            f13 = f11;
                        }
                        int iRound = Math.round(fMzz);
                        if (iRound < udVar.jpc()) {
                            iRound = udVar.jpc();
                            this.mzz[i19] = true;
                            lnrVar.rq -= udVar.mzz();
                            i14 = i16;
                            i15 = i17;
                            z11 = true;
                        } else {
                            f13 += fMzz - iRound;
                            i14 = i16;
                            i15 = i17;
                            double d10 = f13;
                            if (d10 > 1.0d) {
                                iRound++;
                                f13 -= 1.0f;
                            } else if (d10 < -1.0d) {
                                iRound--;
                                f13 += 1.0f;
                            }
                        }
                        int iQdl = qdl(i10, udVar, lnrVar.exu);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewUd.measure(iQdl, iMakeMeasureSpec);
                        measuredWidth = viewUd.getMeasuredWidth();
                        int measuredHeight2 = viewUd.getMeasuredHeight();
                        qdl(i19, iQdl, iMakeMeasureSpec, viewUd);
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i18, measuredWidth + udVar.exu() + udVar.bjy() + this.mml.qdl(viewUd));
                    lnrVar.mzz += measuredHeight + udVar.rdp() + udVar.jtx();
                } else {
                    i14 = i16;
                    int i20 = i17;
                    int measuredWidth2 = viewUd.getMeasuredWidth();
                    long[] jArr3 = this.mo;
                    if (jArr3 != null) {
                        measuredWidth2 = qdl(jArr3[i19]);
                    }
                    int measuredHeight3 = viewUd.getMeasuredHeight();
                    long[] jArr4 = this.mo;
                    if (jArr4 != null) {
                        measuredHeight3 = ud(jArr4[i19]);
                    }
                    if (this.mzz[i19] || udVar.mzz() <= 0.0f) {
                        i15 = i20;
                    } else {
                        float fMzz2 = measuredWidth2 - (udVar.mzz() * f12);
                        i15 = i20;
                        if (i15 == lnrVar.jpc - 1) {
                            fMzz2 += f13;
                            f13 = 0.0f;
                        }
                        int iRound2 = Math.round(fMzz2);
                        if (iRound2 < udVar.wd()) {
                            iRound2 = udVar.wd();
                            this.mzz[i19] = true;
                            lnrVar.rq -= udVar.mzz();
                            z11 = true;
                        } else {
                            f13 += fMzz2 - iRound2;
                            double d11 = f13;
                            if (d11 > 1.0d) {
                                iRound2++;
                                f13 -= 1.0f;
                            } else if (d11 < -1.0d) {
                                iRound2--;
                                f13 += 1.0f;
                            }
                        }
                        int iUd = ud(i11, udVar, lnrVar.exu);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewUd.measure(iMakeMeasureSpec2, iUd);
                        int measuredWidth3 = viewUd.getMeasuredWidth();
                        int measuredHeight4 = viewUd.getMeasuredHeight();
                        qdl(i19, iMakeMeasureSpec2, iUd, viewUd);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i18, measuredHeight3 + udVar.rdp() + udVar.jtx() + this.mml.qdl(viewUd));
                    lnrVar.mzz += measuredWidth2 + udVar.exu() + udVar.bjy();
                    iMax = iMax2;
                }
                lnrVar.f11858wd = Math.max(lnrVar.f11858wd, iMax);
                i18 = iMax;
            }
            i17 = i15 + 1;
            i16 = i14;
            f11 = 0.0f;
        }
        int i21 = i16;
        if (!z11 || i21 == lnrVar.mzz) {
            return;
        }
        ud(i10, i11, lnrVar, i12, i13, true);
    }

    void qdl(qdl qdlVar, int i10, int i11) {
        qdl(qdlVar, i10, i11, Integer.MAX_VALUE, 0, -1, (List<lnr>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void qdl(qdl qdlVar, int i10, int i11, int i12, int i13, int i14, List<lnr> list) {
        int i15;
        qdl qdlVar2;
        int i16;
        int i17;
        int i18;
        List<lnr> list2;
        int i19;
        View view;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28 = i10;
        int i29 = i11;
        int i30 = i14;
        boolean zQdl = this.mml.qdl();
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        List<lnr> arrayList = list == null ? new ArrayList() : list;
        qdlVar.qdl = arrayList;
        int i31 = i30 == -1 ? 1 : 0;
        int iQdl = qdl(zQdl);
        int iUd = ud(zQdl);
        int iLnr = lnr(zQdl);
        int iMml = mml(zQdl);
        lnr lnrVar = new lnr();
        int i32 = i13;
        lnrVar.bjy = i32;
        int i33 = iUd + iQdl;
        lnrVar.mzz = i33;
        int flexItemCount = this.mml.getFlexItemCount();
        int i34 = i31;
        int i35 = Integer.MIN_VALUE;
        int i36 = 0;
        int iCombineMeasuredStates = 0;
        int i37 = 0;
        while (true) {
            if (i32 >= flexItemCount) {
                i15 = iCombineMeasuredStates;
                qdlVar2 = qdlVar;
                break;
            }
            View viewUd = this.mml.ud(i32);
            if (viewUd == null) {
                if (qdl(i32, flexItemCount, lnrVar)) {
                    qdl(arrayList, lnrVar, i32, i36);
                }
            } else if (viewUd.getVisibility() == 8) {
                lnrVar.tvp++;
                lnrVar.jpc++;
                if (qdl(i32, flexItemCount, lnrVar)) {
                    qdl(arrayList, lnrVar, i32, i36);
                }
            } else {
                if (viewUd instanceof CompoundButton) {
                    qdl((CompoundButton) viewUd);
                }
                com.bytedance.adsdk.ugeno.mzz.ud udVar = (com.bytedance.adsdk.ugeno.mzz.ud) viewUd.getLayoutParams();
                int i38 = flexItemCount;
                if (udVar.mo() == 4) {
                    lnrVar.rdp.add(Integer.valueOf(i32));
                }
                int iQdl2 = qdl(udVar, zQdl);
                if (udVar.fs() != -1.0f && mode == 1073741824) {
                    iQdl2 = Math.round(size * udVar.fs());
                }
                if (zQdl) {
                    int iQdl3 = this.mml.qdl(i28, i33 + lnr(udVar, true) + mml(udVar, true), iQdl2);
                    i16 = size;
                    i17 = mode;
                    int iUd2 = this.mml.ud(i29, iLnr + iMml + mzz(udVar, true) + mo(udVar, true) + i36, ud(udVar, true));
                    viewUd.measure(iQdl3, iUd2);
                    qdl(i32, iQdl3, iUd2, viewUd);
                    i18 = iQdl3;
                } else {
                    i16 = size;
                    i17 = mode;
                    int iQdl4 = this.mml.qdl(i29, iLnr + iMml + mzz(udVar, false) + mo(udVar, false) + i36, ud(udVar, false));
                    int iUd3 = this.mml.ud(i28, lnr(udVar, false) + i33 + mml(udVar, false), iQdl2);
                    viewUd.measure(iQdl4, iUd3);
                    qdl(i32, iQdl4, iUd3, viewUd);
                    i18 = iUd3;
                }
                qdl(viewUd, i32);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewUd.getMeasuredState());
                int i39 = i36;
                int i40 = i33;
                lnr lnrVar2 = lnrVar;
                int i41 = i32;
                list2 = arrayList;
                int i42 = i18;
                if (qdl(viewUd, i17, i16, lnrVar.mzz, mml(udVar, zQdl) + qdl(viewUd, zQdl) + lnr(udVar, zQdl), udVar, i41, i37, arrayList.size())) {
                    i32 = i41;
                    if (lnrVar2.ud() > 0) {
                        qdl(list2, lnrVar2, i32 > 0 ? i32 - 1 : 0, i39);
                        i36 = lnrVar2.f11858wd + i39;
                    } else {
                        i36 = i39;
                    }
                    if (zQdl) {
                        if (udVar.ud() == -1) {
                            com.bytedance.adsdk.ugeno.mzz.qdl qdlVar3 = this.mml;
                            i19 = i11;
                            i20 = -1;
                            view = viewUd;
                            view.measure(i42, qdlVar3.ud(i19, qdlVar3.getPaddingTop() + this.mml.getPaddingBottom() + udVar.rdp() + udVar.jtx() + i36, udVar.ud()));
                            qdl(view, i32);
                        } else {
                            i19 = i11;
                            view = viewUd;
                            i20 = -1;
                        }
                    } else {
                        i19 = i11;
                        view = viewUd;
                        i20 = -1;
                        if (udVar.qdl() == -1) {
                            com.bytedance.adsdk.ugeno.mzz.qdl qdlVar4 = this.mml;
                            view.measure(qdlVar4.qdl(i19, qdlVar4.getPaddingLeft() + this.mml.getPaddingRight() + udVar.exu() + udVar.bjy() + i36, udVar.qdl()), i42);
                            qdl(view, i32);
                        }
                    }
                    lnrVar = new lnr();
                    i22 = 1;
                    lnrVar.jpc = 1;
                    i21 = i40;
                    lnrVar.mzz = i21;
                    lnrVar.bjy = i32;
                    i24 = Integer.MIN_VALUE;
                    i23 = 0;
                } else {
                    i19 = i11;
                    i32 = i41;
                    view = viewUd;
                    i20 = -1;
                    lnrVar = lnrVar2;
                    i21 = i40;
                    i22 = 1;
                    lnrVar.jpc++;
                    i23 = i37 + 1;
                    i36 = i39;
                    i24 = i35;
                }
                lnrVar.yt = (lnrVar.yt ? 1 : 0) | (udVar.mml() != 0.0f ? i22 : 0);
                lnrVar.jl = (lnrVar.jl ? 1 : 0) | (udVar.mzz() != 0.0f ? i22 : 0);
                int[] iArr = this.qdl;
                if (iArr != null) {
                    iArr[i32] = list2.size();
                }
                lnrVar.mzz += qdl(view, zQdl) + lnr(udVar, zQdl) + mml(udVar, zQdl);
                lnrVar.to += udVar.mml();
                lnrVar.rq += udVar.mzz();
                this.mml.qdl(view, i32, i23, lnrVar);
                int iMax = Math.max(i24, ud(view, zQdl) + mzz(udVar, zQdl) + mo(udVar, zQdl) + this.mml.qdl(view));
                lnrVar.f11858wd = Math.max(lnrVar.f11858wd, iMax);
                if (zQdl) {
                    if (this.mml.getFlexWrap() != 2) {
                        lnrVar.fs = Math.max(lnrVar.fs, view.getBaseline() + udVar.rdp());
                    } else {
                        lnrVar.fs = Math.max(lnrVar.fs, (view.getMeasuredHeight() - view.getBaseline()) + udVar.jtx());
                    }
                }
                i25 = i38;
                if (qdl(i32, i25, lnrVar)) {
                    qdl(list2, lnrVar, i32, i36);
                    i36 += lnrVar.f11858wd;
                }
                i26 = i14;
                if (i26 == i20 || list2.size() <= 0 || list2.get(list2.size() - i22).jtx < i26 || i32 < i26 || i34 != 0) {
                    i27 = i12;
                } else {
                    i36 = -lnrVar.qdl();
                    i27 = i12;
                    i34 = i22;
                }
                if (i36 > i27 && i34 != 0) {
                    qdlVar2 = qdlVar;
                    i15 = iCombineMeasuredStates;
                    break;
                }
                i37 = i23;
                i35 = iMax;
                i32++;
                i28 = i10;
                flexItemCount = i25;
                i29 = i19;
                i33 = i21;
                arrayList = list2;
                size = i16;
                mode = i17;
                i30 = i26;
            }
            i16 = size;
            i17 = mode;
            i19 = i29;
            i26 = i30;
            i21 = i33;
            list2 = arrayList;
            i25 = flexItemCount;
            i32++;
            i28 = i10;
            flexItemCount = i25;
            i29 = i19;
            i33 = i21;
            arrayList = list2;
            size = i16;
            mode = i17;
            i30 = i26;
        }
        qdlVar2.f11860ud = i15;
    }

    private int ud(int i10, com.bytedance.adsdk.ugeno.mzz.ud udVar, int i11) {
        com.bytedance.adsdk.ugeno.mzz.qdl qdlVar = this.mml;
        int iUd = qdlVar.ud(i10, qdlVar.getPaddingTop() + this.mml.getPaddingBottom() + udVar.rdp() + udVar.jtx() + i11, udVar.ud());
        int size = View.MeasureSpec.getSize(iUd);
        if (size > udVar.to()) {
            return View.MeasureSpec.makeMeasureSpec(udVar.to(), View.MeasureSpec.getMode(iUd));
        }
        return size < udVar.jpc() ? View.MeasureSpec.makeMeasureSpec(udVar.jpc(), View.MeasureSpec.getMode(iUd)) : iUd;
    }

    void ud(int i10, int i11, int i12) {
        int mode;
        int size;
        int flexDirection = this.mml.getFlexDirection();
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
        } else {
            int mode2 = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i11);
            mode = mode2;
            size = size2;
        }
        List<lnr> flexLinesInternal = this.mml.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.mml.getSumOfCrossSize() + i12;
            int i13 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f11858wd = size - i12;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.mml.getAlignContent();
                if (alignContent == 1) {
                    int i14 = size - sumOfCrossSize;
                    lnr lnrVar = new lnr();
                    lnrVar.f11858wd = i14;
                    flexLinesInternal.add(0, lnrVar);
                    return;
                }
                if (alignContent == 2) {
                    this.mml.setFlexLines(qdl(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize < size) {
                        float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size4 = flexLinesInternal.size();
                        float f10 = 0.0f;
                        while (i13 < size4) {
                            arrayList.add(flexLinesInternal.get(i13));
                            if (i13 != flexLinesInternal.size() - 1) {
                                lnr lnrVar2 = new lnr();
                                if (i13 == flexLinesInternal.size() - 2) {
                                    lnrVar2.f11858wd = Math.round(f10 + size3);
                                    f10 = 0.0f;
                                } else {
                                    lnrVar2.f11858wd = Math.round(size3);
                                }
                                int i15 = lnrVar2.f11858wd;
                                f10 += size3 - i15;
                                if (f10 > 1.0f) {
                                    lnrVar2.f11858wd = i15 + 1;
                                    f10 -= 1.0f;
                                } else if (f10 < -1.0f) {
                                    lnrVar2.f11858wd = i15 - 1;
                                    f10 += 1.0f;
                                }
                                arrayList.add(lnrVar2);
                            }
                            i13++;
                        }
                        this.mml.setFlexLines(arrayList);
                        return;
                    }
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.mml.setFlexLines(qdl(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    lnr lnrVar3 = new lnr();
                    lnrVar3.f11858wd = size5;
                    for (lnr lnrVar4 : flexLinesInternal) {
                        arrayList2.add(lnrVar3);
                        arrayList2.add(lnrVar4);
                        arrayList2.add(lnrVar3);
                    }
                    this.mml.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f11 = 0.0f;
                    while (i13 < size7) {
                        lnr lnrVar5 = flexLinesInternal.get(i13);
                        float f12 = lnrVar5.f11858wd + size6;
                        if (i13 == flexLinesInternal.size() - 1) {
                            f12 += f11;
                            f11 = 0.0f;
                        }
                        int iRound = Math.round(f12);
                        f11 += f12 - iRound;
                        if (f11 > 1.0f) {
                            iRound++;
                            f11 -= 1.0f;
                        } else if (f11 < -1.0f) {
                            iRound--;
                            f11 += 1.0f;
                        }
                        lnrVar5.f11858wd = iRound;
                        i13++;
                    }
                }
            }
        }
    }

    private void qdl(CompoundButton compoundButton) {
        com.bytedance.adsdk.ugeno.mzz.ud udVar = (com.bytedance.adsdk.ugeno.mzz.ud) compoundButton.getLayoutParams();
        int iWd = udVar.wd();
        int iJpc = udVar.jpc();
        Drawable drawableQdl = com.bytedance.adsdk.ugeno.wd.mzz.qdl(compoundButton);
        int minimumWidth = drawableQdl == null ? 0 : drawableQdl.getMinimumWidth();
        int minimumHeight = drawableQdl != null ? drawableQdl.getMinimumHeight() : 0;
        if (iWd == -1) {
            iWd = minimumWidth;
        }
        udVar.qdl(iWd);
        if (iJpc == -1) {
            iJpc = minimumHeight;
        }
        udVar.ud(iJpc);
    }

    private int qdl(boolean z10) {
        if (z10) {
            return this.mml.getPaddingStart();
        }
        return this.mml.getPaddingTop();
    }

    private int qdl(View view, boolean z10) {
        if (z10) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private void ud(View view, int i10, int i11) {
        int measuredHeight;
        com.bytedance.adsdk.ugeno.mzz.ud udVar = (com.bytedance.adsdk.ugeno.mzz.ud) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i10 - udVar.exu()) - udVar.bjy()) - this.mml.qdl(view), udVar.wd()), udVar.tvp());
        long[] jArr = this.mo;
        if (jArr != null) {
            measuredHeight = ud(jArr[i11]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        qdl(i11, iMakeMeasureSpec2, iMakeMeasureSpec, view);
    }

    private int qdl(com.bytedance.adsdk.ugeno.mzz.ud udVar, boolean z10) {
        if (z10) {
            return udVar.qdl();
        }
        return udVar.ud();
    }

    private boolean qdl(View view, int i10, int i11, int i12, int i13, com.bytedance.adsdk.ugeno.mzz.ud udVar, int i14, int i15, int i16) {
        if (this.mml.getFlexWrap() == 0) {
            return false;
        }
        if (udVar.rq()) {
            return true;
        }
        if (i10 == 0) {
            return false;
        }
        int maxLine = this.mml.getMaxLine();
        if (maxLine != -1 && maxLine <= i16 + 1) {
            return false;
        }
        int iQdl = this.mml.qdl(view, i14, i15);
        if (iQdl > 0) {
            i13 += iQdl;
        }
        return i11 < i12 + i13;
    }

    private boolean qdl(int i10, int i11, lnr lnrVar) {
        return i10 == i11 - 1 && lnrVar.ud() != 0;
    }

    private void qdl(List<lnr> list, lnr lnrVar, int i10, int i11) {
        lnrVar.exu = i11;
        this.mml.qdl(lnrVar);
        lnrVar.jtx = i10;
        list.add(lnrVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void qdl(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.bytedance.adsdk.ugeno.mzz.ud r0 = (com.bytedance.adsdk.ugeno.mzz.ud) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.wd()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.wd()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.tvp()
            if (r1 <= r3) goto L26
            int r1 = r0.tvp()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.jpc()
            if (r2 >= r5) goto L32
            int r2 = r0.jpc()
            goto L3e
        L32:
            int r5 = r0.to()
            if (r2 <= r5) goto L3d
            int r2 = r0.to()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L50
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.qdl(r8, r1, r0, r7)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.mzz.mml.qdl(android.view.View, int):void");
    }

    void qdl(int i10, int i11) {
        qdl(i10, i11, 0);
    }

    void qdl(int i10, int i11, int i12) {
        int size;
        int paddingLeft;
        int paddingRight;
        lnr(this.mml.getFlexItemCount());
        if (i12 >= this.mml.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.mml.getFlexDirection();
        int flexDirection2 = this.mml.getFlexDirection();
        if (flexDirection2 != 0 && flexDirection2 != 1) {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            int mode = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            if (mode != 1073741824) {
                size = this.mml.getLargestMainSize();
            }
            paddingLeft = this.mml.getPaddingTop();
            paddingRight = this.mml.getPaddingBottom();
        } else {
            int mode2 = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
            int largestMainSize = this.mml.getLargestMainSize();
            if (mode2 != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.mml.getPaddingLeft();
            paddingRight = this.mml.getPaddingRight();
        }
        int i13 = paddingLeft + paddingRight;
        int[] iArr = this.qdl;
        List<lnr> flexLinesInternal = this.mml.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i14 = iArr != null ? iArr[i12] : 0; i14 < size2; i14++) {
            lnr lnrVar = flexLinesInternal.get(i14);
            int i15 = lnrVar.mzz;
            if (i15 < size && lnrVar.yt) {
                qdl(i10, i11, lnrVar, size, i13, false);
            } else if (i15 > size && lnrVar.jl) {
                ud(i10, i11, lnrVar, size, i13, false);
            }
        }
    }

    private void qdl(int i10, int i11, lnr lnrVar, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int iMax;
        double d10;
        int i16;
        double d11;
        float f10 = lnrVar.to;
        float f11 = 0.0f;
        if (f10 <= 0.0f || i12 < (i14 = lnrVar.mzz)) {
            return;
        }
        float f12 = (i12 - i14) / f10;
        lnrVar.mzz = i13 + lnrVar.mo;
        if (!z10) {
            lnrVar.f11858wd = Integer.MIN_VALUE;
        }
        int i17 = 0;
        boolean z11 = false;
        int i18 = 0;
        float f13 = 0.0f;
        while (i17 < lnrVar.jpc) {
            int i19 = lnrVar.bjy + i17;
            View viewUd = this.mml.ud(i19);
            if (viewUd == null || viewUd.getVisibility() == 8) {
                i15 = i14;
            } else {
                com.bytedance.adsdk.ugeno.mzz.ud udVar = (com.bytedance.adsdk.ugeno.mzz.ud) viewUd.getLayoutParams();
                int flexDirection = this.mml.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewUd.getMeasuredHeight();
                    long[] jArr = this.mo;
                    if (jArr != null) {
                        measuredHeight = ud(jArr[i19]);
                    }
                    int measuredWidth = viewUd.getMeasuredWidth();
                    long[] jArr2 = this.mo;
                    if (jArr2 != null) {
                        measuredWidth = qdl(jArr2[i19]);
                    }
                    if (this.mzz[i19] || udVar.mml() <= f11) {
                        i16 = i14;
                    } else {
                        float fMml = measuredHeight + (udVar.mml() * f12);
                        if (i17 == lnrVar.jpc - 1) {
                            fMml += f13;
                            f13 = f11;
                        }
                        int iRound = Math.round(fMml);
                        if (iRound > udVar.to()) {
                            iRound = udVar.to();
                            this.mzz[i19] = true;
                            lnrVar.to -= udVar.mml();
                            i16 = i14;
                            z11 = true;
                        } else {
                            f13 += fMml - iRound;
                            i16 = i14;
                            double d12 = f13;
                            if (d12 > 1.0d) {
                                iRound++;
                                d11 = d12 - 1.0d;
                            } else if (d12 < -1.0d) {
                                iRound--;
                                d11 = d12 + 1.0d;
                            }
                            f13 = (float) d11;
                        }
                        int iQdl = qdl(i10, udVar, lnrVar.exu);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewUd.measure(iQdl, iMakeMeasureSpec);
                        measuredWidth = viewUd.getMeasuredWidth();
                        int measuredHeight2 = viewUd.getMeasuredHeight();
                        qdl(i19, iQdl, iMakeMeasureSpec, viewUd);
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i18, measuredWidth + udVar.exu() + udVar.bjy() + this.mml.qdl(viewUd));
                    lnrVar.mzz += measuredHeight + udVar.rdp() + udVar.jtx();
                    i15 = i16;
                } else {
                    int i20 = i14;
                    int measuredWidth2 = viewUd.getMeasuredWidth();
                    long[] jArr3 = this.mo;
                    if (jArr3 != null) {
                        measuredWidth2 = qdl(jArr3[i19]);
                    }
                    int measuredHeight3 = viewUd.getMeasuredHeight();
                    long[] jArr4 = this.mo;
                    i15 = i20;
                    if (jArr4 != null) {
                        measuredHeight3 = ud(jArr4[i19]);
                    }
                    if (!this.mzz[i19] && udVar.mml() > 0.0f) {
                        float fMml2 = measuredWidth2 + (udVar.mml() * f12);
                        if (i17 == lnrVar.jpc - 1) {
                            fMml2 += f13;
                            f13 = 0.0f;
                        }
                        int iRound2 = Math.round(fMml2);
                        if (iRound2 > udVar.tvp()) {
                            iRound2 = udVar.tvp();
                            this.mzz[i19] = true;
                            lnrVar.to -= udVar.mml();
                            z11 = true;
                        } else {
                            f13 += fMml2 - iRound2;
                            double d13 = f13;
                            if (d13 > 1.0d) {
                                iRound2++;
                                d10 = d13 - 1.0d;
                            } else if (d13 < -1.0d) {
                                iRound2--;
                                d10 = d13 + 1.0d;
                            }
                            f13 = (float) d10;
                        }
                        int iUd = ud(i11, udVar, lnrVar.exu);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewUd.measure(iMakeMeasureSpec2, iUd);
                        int measuredWidth3 = viewUd.getMeasuredWidth();
                        int measuredHeight4 = viewUd.getMeasuredHeight();
                        qdl(i19, iMakeMeasureSpec2, iUd, viewUd);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i18, measuredHeight3 + udVar.rdp() + udVar.jtx() + this.mml.qdl(viewUd));
                    lnrVar.mzz += measuredWidth2 + udVar.exu() + udVar.bjy();
                    iMax = iMax2;
                }
                lnrVar.f11858wd = Math.max(lnrVar.f11858wd, iMax);
                i18 = iMax;
            }
            i17++;
            i14 = i15;
            f11 = 0.0f;
        }
        int i21 = i14;
        if (!z11 || i21 == lnrVar.mzz) {
            return;
        }
        qdl(i10, i11, lnrVar, i12, i13, true);
    }

    private int qdl(int i10, com.bytedance.adsdk.ugeno.mzz.ud udVar, int i11) {
        com.bytedance.adsdk.ugeno.mzz.qdl qdlVar = this.mml;
        int iQdl = qdlVar.qdl(i10, qdlVar.getPaddingLeft() + this.mml.getPaddingRight() + udVar.exu() + udVar.bjy() + i11, udVar.qdl());
        int size = View.MeasureSpec.getSize(iQdl);
        if (size > udVar.tvp()) {
            return View.MeasureSpec.makeMeasureSpec(udVar.tvp(), View.MeasureSpec.getMode(iQdl));
        }
        return size < udVar.wd() ? View.MeasureSpec.makeMeasureSpec(udVar.wd(), View.MeasureSpec.getMode(iQdl)) : iQdl;
    }

    private List<lnr> qdl(List<lnr> list, int i10, int i11) {
        int i12 = (i10 - i11) / 2;
        ArrayList arrayList = new ArrayList();
        lnr lnrVar = new lnr();
        lnrVar.f11858wd = i12;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            if (i13 == 0) {
                arrayList.add(lnrVar);
            }
            arrayList.add(list.get(i13));
            if (i13 == list.size() - 1) {
                arrayList.add(lnrVar);
            }
        }
        return arrayList;
    }

    void qdl() {
        qdl(0);
    }

    void qdl(int i10) {
        View viewUd;
        if (i10 >= this.mml.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.mml.getFlexDirection();
        if (this.mml.getAlignItems() == 4) {
            int[] iArr = this.qdl;
            List<lnr> flexLinesInternal = this.mml.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i11 = iArr != null ? iArr[i10] : 0; i11 < size; i11++) {
                lnr lnrVar = flexLinesInternal.get(i11);
                int i12 = lnrVar.jpc;
                for (int i13 = 0; i13 < i12; i13++) {
                    int i14 = lnrVar.bjy + i13;
                    if (i13 < this.mml.getFlexItemCount() && (viewUd = this.mml.ud(i14)) != null && viewUd.getVisibility() != 8) {
                        com.bytedance.adsdk.ugeno.mzz.ud udVar = (com.bytedance.adsdk.ugeno.mzz.ud) viewUd.getLayoutParams();
                        if (udVar.mo() == -1 || udVar.mo() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                                }
                                ud(viewUd, lnrVar.f11858wd, i14);
                            } else {
                                qdl(viewUd, lnrVar.f11858wd, i14);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (lnr lnrVar2 : this.mml.getFlexLinesInternal()) {
            for (Integer num : lnrVar2.rdp) {
                View viewUd2 = this.mml.ud(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                    }
                    ud(viewUd2, lnrVar2.f11858wd, num.intValue());
                } else {
                    qdl(viewUd2, lnrVar2.f11858wd, num.intValue());
                }
            }
        }
    }

    private void qdl(View view, int i10, int i11) {
        int measuredWidth;
        com.bytedance.adsdk.ugeno.mzz.ud udVar = (com.bytedance.adsdk.ugeno.mzz.ud) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i10 - udVar.rdp()) - udVar.jtx()) - this.mml.qdl(view), udVar.jpc()), udVar.to());
        long[] jArr = this.mo;
        if (jArr != null) {
            measuredWidth = qdl(jArr[i11]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        qdl(i11, iMakeMeasureSpec, iMakeMeasureSpec2, view);
    }

    void qdl(View view, lnr lnrVar, int i10, int i11, int i12, int i13) {
        com.bytedance.adsdk.ugeno.mzz.ud udVar = (com.bytedance.adsdk.ugeno.mzz.ud) view.getLayoutParams();
        int alignItems = this.mml.getAlignItems();
        if (udVar.mo() != -1) {
            alignItems = udVar.mo();
        }
        int i14 = lnrVar.f11858wd;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.mml.getFlexWrap() != 2) {
                    int i15 = i11 + i14;
                    view.layout(i10, (i15 - view.getMeasuredHeight()) - udVar.jtx(), i12, i15 - udVar.jtx());
                    return;
                } else {
                    view.layout(i10, (i11 - i14) + view.getMeasuredHeight() + udVar.rdp(), i12, (i13 - i14) + view.getMeasuredHeight() + udVar.rdp());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i14 - view.getMeasuredHeight()) + udVar.rdp()) - udVar.jtx()) / 2;
                if (this.mml.getFlexWrap() != 2) {
                    int i16 = i11 + measuredHeight;
                    view.layout(i10, i16, i12, view.getMeasuredHeight() + i16);
                    return;
                } else {
                    int i17 = i11 - measuredHeight;
                    view.layout(i10, i17, i12, view.getMeasuredHeight() + i17);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.mml.getFlexWrap() != 2) {
                    int iMax = Math.max(lnrVar.fs - view.getBaseline(), udVar.rdp());
                    view.layout(i10, i11 + iMax, i12, i13 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((lnrVar.fs - view.getMeasuredHeight()) + view.getBaseline(), udVar.jtx());
                    view.layout(i10, i11 - iMax2, i12, i13 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.mml.getFlexWrap() != 2) {
            view.layout(i10, i11 + udVar.rdp(), i12, i13 + udVar.rdp());
        } else {
            view.layout(i10, i11 - udVar.jtx(), i12, i13 - udVar.jtx());
        }
    }

    void qdl(View view, lnr lnrVar, boolean z10, int i10, int i11, int i12, int i13) {
        com.bytedance.adsdk.ugeno.mzz.ud udVar = (com.bytedance.adsdk.ugeno.mzz.ud) view.getLayoutParams();
        int alignItems = this.mml.getAlignItems();
        if (udVar.mo() != -1) {
            alignItems = udVar.mo();
        }
        int i14 = lnrVar.f11858wd;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z10) {
                    view.layout(((i10 + i14) - view.getMeasuredWidth()) - udVar.bjy(), i11, ((i12 + i14) - view.getMeasuredWidth()) - udVar.bjy(), i13);
                    return;
                } else {
                    view.layout((i10 - i14) + view.getMeasuredWidth() + udVar.exu(), i11, (i12 - i14) + view.getMeasuredWidth() + udVar.exu(), i13);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i14 - view.getMeasuredWidth()) + com.bytedance.adsdk.ugeno.wd.mo.qdl(marginLayoutParams)) - com.bytedance.adsdk.ugeno.wd.mo.ud(marginLayoutParams)) / 2;
                if (!z10) {
                    view.layout(i10 + measuredWidth, i11, i12 + measuredWidth, i13);
                    return;
                } else {
                    view.layout(i10 - measuredWidth, i11, i12 - measuredWidth, i13);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z10) {
            view.layout(i10 + udVar.exu(), i11, i12 + udVar.exu(), i13);
        } else {
            view.layout(i10 - udVar.bjy(), i11, i12 - udVar.bjy(), i13);
        }
    }

    private void qdl(int i10, int i11, int i12, View view) {
        long[] jArr = this.f11859ud;
        if (jArr != null) {
            jArr[i10] = ud(i11, i12);
        }
        long[] jArr2 = this.mo;
        if (jArr2 != null) {
            jArr2[i10] = ud(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
