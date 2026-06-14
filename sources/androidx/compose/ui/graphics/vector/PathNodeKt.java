package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.vector.PathNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.g;
import kotlin.ranges.m;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class PathNodeKt {
    private static final char ArcToKey = 'A';
    private static final char CloseKey = 'Z';
    private static final char CurveToKey = 'C';
    private static final char HorizontalToKey = 'H';
    private static final char LineToKey = 'L';
    private static final char MoveToKey = 'M';
    private static final int NUM_ARC_TO_ARGS = 7;
    private static final int NUM_CURVE_TO_ARGS = 6;
    private static final int NUM_HORIZONTAL_TO_ARGS = 1;
    private static final int NUM_LINE_TO_ARGS = 2;
    private static final int NUM_MOVE_TO_ARGS = 2;
    private static final int NUM_QUAD_TO_ARGS = 4;
    private static final int NUM_REFLECTIVE_CURVE_TO_ARGS = 4;
    private static final int NUM_REFLECTIVE_QUAD_TO_ARGS = 2;
    private static final int NUM_VERTICAL_TO_ARGS = 1;
    private static final char QuadToKey = 'Q';
    private static final char ReflectiveCurveToKey = 'S';
    private static final char ReflectiveQuadToKey = 'T';
    private static final char RelativeArcToKey = 'a';
    private static final char RelativeCloseKey = 'z';
    private static final char RelativeCurveToKey = 'c';
    private static final char RelativeHorizontalToKey = 'h';
    private static final char RelativeLineToKey = 'l';
    private static final char RelativeMoveToKey = 'm';
    private static final char RelativeQuadToKey = 'q';
    private static final char RelativeReflectiveCurveToKey = 's';
    private static final char RelativeReflectiveQuadToKey = 't';
    private static final char RelativeVerticalToKey = 'v';
    private static final char VerticalToKey = 'V';

    private static final List<PathNode> pathNodesFromArgs(float[] fArr, int i10, l lVar) {
        g gVarStep = m.step(new IntRange(0, fArr.length - i10), i10);
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep, 10));
        Iterator it = gVarStep.iterator();
        while (it.hasNext()) {
            int iNextInt = ((k0) it).nextInt();
            float[] fArrCopyOfRange = n.copyOfRange(fArr, iNextInt, iNextInt + i10);
            Object relativeLineTo = (PathNode) lVar.invoke(fArrCopyOfRange);
            if ((relativeLineTo instanceof PathNode.MoveTo) && iNextInt > 0) {
                relativeLineTo = new PathNode.LineTo(fArrCopyOfRange[0], fArrCopyOfRange[1]);
            } else if ((relativeLineTo instanceof PathNode.RelativeMoveTo) && iNextInt > 0) {
                relativeLineTo = new PathNode.RelativeLineTo(fArrCopyOfRange[0], fArrCopyOfRange[1]);
            }
            arrayList.add(relativeLineTo);
        }
        return arrayList;
    }

    @NotNull
    public static final List<PathNode> toPathNodes(char c10, @NotNull float[] args) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(args, "args");
        if (c10 == 'z' || c10 == 'Z') {
            return b0.listOf(PathNode.Close.INSTANCE);
        }
        if (c10 == 'm') {
            g gVarStep = m.step(new IntRange(0, args.length - 2), 2);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep, 10));
            Iterator it = gVarStep.iterator();
            while (it.hasNext()) {
                int iNextInt = ((k0) it).nextInt();
                float[] fArrCopyOfRange = n.copyOfRange(args, iNextInt, iNextInt + 2);
                PathNode relativeMoveTo = new PathNode.RelativeMoveTo(fArrCopyOfRange[0], fArrCopyOfRange[1]);
                if (iNextInt > 0) {
                    relativeMoveTo = new PathNode.RelativeLineTo(fArrCopyOfRange[0], fArrCopyOfRange[1]);
                }
                arrayList.add(relativeMoveTo);
            }
        } else if (c10 == 'M') {
            g gVarStep2 = m.step(new IntRange(0, args.length - 2), 2);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep2, 10));
            Iterator it2 = gVarStep2.iterator();
            while (it2.hasNext()) {
                int iNextInt2 = ((k0) it2).nextInt();
                float[] fArrCopyOfRange2 = n.copyOfRange(args, iNextInt2, iNextInt2 + 2);
                PathNode moveTo = new PathNode.MoveTo(fArrCopyOfRange2[0], fArrCopyOfRange2[1]);
                if (iNextInt2 > 0) {
                    moveTo = new PathNode.LineTo(fArrCopyOfRange2[0], fArrCopyOfRange2[1]);
                }
                arrayList.add(moveTo);
            }
        } else if (c10 == 'l') {
            g gVarStep3 = m.step(new IntRange(0, args.length - 2), 2);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep3, 10));
            Iterator it3 = gVarStep3.iterator();
            while (it3.hasNext()) {
                int iNextInt3 = ((k0) it3).nextInt();
                float[] fArrCopyOfRange3 = n.copyOfRange(args, iNextInt3, iNextInt3 + 2);
                arrayList.add(new PathNode.RelativeLineTo(fArrCopyOfRange3[0], fArrCopyOfRange3[1]));
            }
        } else if (c10 == 'L') {
            g gVarStep4 = m.step(new IntRange(0, args.length - 2), 2);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep4, 10));
            Iterator it4 = gVarStep4.iterator();
            while (it4.hasNext()) {
                int iNextInt4 = ((k0) it4).nextInt();
                float[] fArrCopyOfRange4 = n.copyOfRange(args, iNextInt4, iNextInt4 + 2);
                arrayList.add(new PathNode.LineTo(fArrCopyOfRange4[0], fArrCopyOfRange4[1]));
            }
        } else if (c10 == 'h') {
            g gVarStep5 = m.step(new IntRange(0, args.length - 1), 1);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep5, 10));
            Iterator it5 = gVarStep5.iterator();
            while (it5.hasNext()) {
                int iNextInt5 = ((k0) it5).nextInt();
                arrayList.add(new PathNode.RelativeHorizontalTo(n.copyOfRange(args, iNextInt5, iNextInt5 + 1)[0]));
            }
        } else if (c10 == 'H') {
            g gVarStep6 = m.step(new IntRange(0, args.length - 1), 1);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep6, 10));
            Iterator it6 = gVarStep6.iterator();
            while (it6.hasNext()) {
                int iNextInt6 = ((k0) it6).nextInt();
                arrayList.add(new PathNode.HorizontalTo(n.copyOfRange(args, iNextInt6, iNextInt6 + 1)[0]));
            }
        } else if (c10 == 'v') {
            g gVarStep7 = m.step(new IntRange(0, args.length - 1), 1);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep7, 10));
            Iterator it7 = gVarStep7.iterator();
            while (it7.hasNext()) {
                int iNextInt7 = ((k0) it7).nextInt();
                arrayList.add(new PathNode.RelativeVerticalTo(n.copyOfRange(args, iNextInt7, iNextInt7 + 1)[0]));
            }
        } else if (c10 == 'V') {
            g gVarStep8 = m.step(new IntRange(0, args.length - 1), 1);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep8, 10));
            Iterator it8 = gVarStep8.iterator();
            while (it8.hasNext()) {
                int iNextInt8 = ((k0) it8).nextInt();
                arrayList.add(new PathNode.VerticalTo(n.copyOfRange(args, iNextInt8, iNextInt8 + 1)[0]));
            }
        } else if (c10 == 'c') {
            g gVarStep9 = m.step(new IntRange(0, args.length - 6), 6);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep9, 10));
            Iterator it9 = gVarStep9.iterator();
            while (it9.hasNext()) {
                int iNextInt9 = ((k0) it9).nextInt();
                float[] fArrCopyOfRange5 = n.copyOfRange(args, iNextInt9, iNextInt9 + 6);
                arrayList.add(new PathNode.RelativeCurveTo(fArrCopyOfRange5[0], fArrCopyOfRange5[1], fArrCopyOfRange5[2], fArrCopyOfRange5[3], fArrCopyOfRange5[4], fArrCopyOfRange5[5]));
            }
        } else if (c10 == 'C') {
            g gVarStep10 = m.step(new IntRange(0, args.length - 6), 6);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep10, 10));
            Iterator it10 = gVarStep10.iterator();
            while (it10.hasNext()) {
                int iNextInt10 = ((k0) it10).nextInt();
                float[] fArrCopyOfRange6 = n.copyOfRange(args, iNextInt10, iNextInt10 + 6);
                arrayList.add(new PathNode.CurveTo(fArrCopyOfRange6[0], fArrCopyOfRange6[1], fArrCopyOfRange6[2], fArrCopyOfRange6[3], fArrCopyOfRange6[4], fArrCopyOfRange6[5]));
            }
        } else if (c10 == 's') {
            g gVarStep11 = m.step(new IntRange(0, args.length - 4), 4);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep11, 10));
            Iterator it11 = gVarStep11.iterator();
            while (it11.hasNext()) {
                int iNextInt11 = ((k0) it11).nextInt();
                float[] fArrCopyOfRange7 = n.copyOfRange(args, iNextInt11, iNextInt11 + 4);
                arrayList.add(new PathNode.RelativeReflectiveCurveTo(fArrCopyOfRange7[0], fArrCopyOfRange7[1], fArrCopyOfRange7[2], fArrCopyOfRange7[3]));
            }
        } else if (c10 == 'S') {
            g gVarStep12 = m.step(new IntRange(0, args.length - 4), 4);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep12, 10));
            Iterator it12 = gVarStep12.iterator();
            while (it12.hasNext()) {
                int iNextInt12 = ((k0) it12).nextInt();
                float[] fArrCopyOfRange8 = n.copyOfRange(args, iNextInt12, iNextInt12 + 4);
                arrayList.add(new PathNode.ReflectiveCurveTo(fArrCopyOfRange8[0], fArrCopyOfRange8[1], fArrCopyOfRange8[2], fArrCopyOfRange8[3]));
            }
        } else if (c10 == 'q') {
            g gVarStep13 = m.step(new IntRange(0, args.length - 4), 4);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep13, 10));
            Iterator it13 = gVarStep13.iterator();
            while (it13.hasNext()) {
                int iNextInt13 = ((k0) it13).nextInt();
                float[] fArrCopyOfRange9 = n.copyOfRange(args, iNextInt13, iNextInt13 + 4);
                arrayList.add(new PathNode.RelativeQuadTo(fArrCopyOfRange9[0], fArrCopyOfRange9[1], fArrCopyOfRange9[2], fArrCopyOfRange9[3]));
            }
        } else if (c10 == 'Q') {
            g gVarStep14 = m.step(new IntRange(0, args.length - 4), 4);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep14, 10));
            Iterator it14 = gVarStep14.iterator();
            while (it14.hasNext()) {
                int iNextInt14 = ((k0) it14).nextInt();
                float[] fArrCopyOfRange10 = n.copyOfRange(args, iNextInt14, iNextInt14 + 4);
                arrayList.add(new PathNode.QuadTo(fArrCopyOfRange10[0], fArrCopyOfRange10[1], fArrCopyOfRange10[2], fArrCopyOfRange10[3]));
            }
        } else if (c10 == 't') {
            g gVarStep15 = m.step(new IntRange(0, args.length - 2), 2);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep15, 10));
            Iterator it15 = gVarStep15.iterator();
            while (it15.hasNext()) {
                int iNextInt15 = ((k0) it15).nextInt();
                float[] fArrCopyOfRange11 = n.copyOfRange(args, iNextInt15, iNextInt15 + 2);
                arrayList.add(new PathNode.RelativeReflectiveQuadTo(fArrCopyOfRange11[0], fArrCopyOfRange11[1]));
            }
        } else if (c10 == 'T') {
            g gVarStep16 = m.step(new IntRange(0, args.length - 2), 2);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep16, 10));
            Iterator it16 = gVarStep16.iterator();
            while (it16.hasNext()) {
                int iNextInt16 = ((k0) it16).nextInt();
                float[] fArrCopyOfRange12 = n.copyOfRange(args, iNextInt16, iNextInt16 + 2);
                arrayList.add(new PathNode.ReflectiveQuadTo(fArrCopyOfRange12[0], fArrCopyOfRange12[1]));
            }
        } else if (c10 == 'a') {
            g gVarStep17 = m.step(new IntRange(0, args.length - 7), 7);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep17, 10));
            Iterator it17 = gVarStep17.iterator();
            while (it17.hasNext()) {
                int iNextInt17 = ((k0) it17).nextInt();
                float[] fArrCopyOfRange13 = n.copyOfRange(args, iNextInt17, iNextInt17 + 7);
                arrayList.add(new PathNode.RelativeArcTo(fArrCopyOfRange13[0], fArrCopyOfRange13[1], fArrCopyOfRange13[2], Float.compare(fArrCopyOfRange13[3], 0.0f) != 0, Float.compare(fArrCopyOfRange13[4], 0.0f) != 0, fArrCopyOfRange13[5], fArrCopyOfRange13[6]));
            }
        } else {
            if (c10 != 'A') {
                throw new IllegalArgumentException("Unknown command for: " + c10);
            }
            g gVarStep18 = m.step(new IntRange(0, args.length - 7), 7);
            arrayList = new ArrayList(b0.collectionSizeOrDefault(gVarStep18, 10));
            Iterator it18 = gVarStep18.iterator();
            while (it18.hasNext()) {
                int iNextInt18 = ((k0) it18).nextInt();
                float[] fArrCopyOfRange14 = n.copyOfRange(args, iNextInt18, iNextInt18 + 7);
                arrayList.add(new PathNode.ArcTo(fArrCopyOfRange14[0], fArrCopyOfRange14[1], fArrCopyOfRange14[2], Float.compare(fArrCopyOfRange14[3], 0.0f) != 0, Float.compare(fArrCopyOfRange14[4], 0.0f) != 0, fArrCopyOfRange14[5], fArrCopyOfRange14[6]));
            }
        }
        return arrayList;
    }
}
