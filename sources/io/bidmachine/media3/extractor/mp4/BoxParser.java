package io.bidmachine.media3.extractor.mp4;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.mp4.Atom;
import androidx.work.WorkRequest;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.ColorInfo;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.CodecSpecificDataUtil;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.u;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.container.Mp4Box;
import io.bidmachine.media3.container.Mp4TimestampData;
import io.bidmachine.media3.container.NalUnitUtil;
import io.bidmachine.media3.extractor.AvcConfig;
import io.bidmachine.media3.extractor.DolbyVisionConfig;
import io.bidmachine.media3.extractor.ExtractorUtil;
import io.bidmachine.media3.extractor.HevcConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class BoxParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f61906a = Util.getUtf8Bytes("OpusHead");

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f61907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f61908b;

        public a(long j10, long j11) {
            this.f61907a = j10;
            this.f61908b = j11;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f61910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f61912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f61913e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final v f61914f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final v f61915g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f61916h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f61917i;

        public b(v vVar, v vVar2, boolean z10) throws ParserException {
            this.f61915g = vVar;
            this.f61914f = vVar2;
            this.f61913e = z10;
            vVar2.setPosition(12);
            this.f61909a = vVar2.readUnsignedIntToInt();
            vVar.setPosition(12);
            this.f61917i = vVar.readUnsignedIntToInt();
            ExtractorUtil.checkContainerInput(vVar.readInt() == 1, "first_chunk must be 1");
            this.f61910b = -1;
        }

        public boolean moveNext() {
            int i10 = this.f61910b + 1;
            this.f61910b = i10;
            if (i10 == this.f61909a) {
                return false;
            }
            this.f61912d = this.f61913e ? this.f61914f.readUnsignedLongToLong() : this.f61914f.readUnsignedInt();
            if (this.f61910b == this.f61916h) {
                this.f61911c = this.f61915g.readUnsignedIntToInt();
                this.f61915g.skipBytes(4);
                int i11 = this.f61917i - 1;
                this.f61917i = i11;
                this.f61916h = i11 > 0 ? this.f61915g.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f61918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f61919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f61920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f61921d;

        public c(String str, byte[] bArr, long j10, long j11) {
            this.f61918a = str;
            this.f61919b = bArr;
            this.f61920c = j10;
            this.f61921d = j11;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f61922a;

        public d(g gVar) {
            this.f61922a = gVar;
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f61923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f61924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f61925c;

        public e(long j10, long j11, @Nullable String str) {
            this.f61923a = j10;
            this.f61924b = j11;
            this.f61925c = str;
        }
    }

    private interface f {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f61926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f61927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f61928c;

        public g(boolean z10, boolean z11, boolean z12) {
            this.f61926a = z10;
            this.f61927b = z11;
            this.f61928c = z12;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n[] f61929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Format f61930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f61932d = 0;

        public h(int i10) {
            this.f61929a = new n[i10];
        }
    }

    static final class i implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f61933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f61934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v f61935c;

        public i(Mp4Box.c cVar, Format format) {
            v vVar = cVar.f58152b;
            this.f61935c = vVar;
            vVar.setPosition(12);
            int unsignedIntToInt = vVar.readUnsignedIntToInt();
            if ("audio/raw".equals(format.f57309o)) {
                int pcmFrameSize = Util.getPcmFrameSize(format.G, format.E);
                if (unsignedIntToInt == 0 || unsignedIntToInt % pcmFrameSize != 0) {
                    Log.w("BoxParsers", "Audio sample size mismatch. stsd sample size: " + pcmFrameSize + ", stsz sample size: " + unsignedIntToInt);
                    unsignedIntToInt = pcmFrameSize;
                }
            }
            this.f61933a = unsignedIntToInt == 0 ? -1 : unsignedIntToInt;
            this.f61934b = vVar.readUnsignedIntToInt();
        }

        @Override // io.bidmachine.media3.extractor.mp4.BoxParser.f
        public int getFixedSampleSize() {
            return this.f61933a;
        }

        @Override // io.bidmachine.media3.extractor.mp4.BoxParser.f
        public int getSampleCount() {
            return this.f61934b;
        }

        @Override // io.bidmachine.media3.extractor.mp4.BoxParser.f
        public int readNextSampleSize() {
            int i10 = this.f61933a;
            return i10 == -1 ? this.f61935c.readUnsignedIntToInt() : i10;
        }
    }

    static final class j implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v f61936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f61937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f61938c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f61939d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f61940e;

        public j(Mp4Box.c cVar) {
            v vVar = cVar.f58152b;
            this.f61936a = vVar;
            vVar.setPosition(12);
            this.f61938c = vVar.readUnsignedIntToInt() & 255;
            this.f61937b = vVar.readUnsignedIntToInt();
        }

        @Override // io.bidmachine.media3.extractor.mp4.BoxParser.f
        public int getFixedSampleSize() {
            return -1;
        }

        @Override // io.bidmachine.media3.extractor.mp4.BoxParser.f
        public int getSampleCount() {
            return this.f61937b;
        }

        @Override // io.bidmachine.media3.extractor.mp4.BoxParser.f
        public int readNextSampleSize() {
            int i10 = this.f61938c;
            if (i10 == 8) {
                return this.f61936a.readUnsignedByte();
            }
            if (i10 == 16) {
                return this.f61936a.readUnsignedShort();
            }
            int i11 = this.f61939d;
            this.f61939d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f61940e & 15;
            }
            int unsignedByte = this.f61936a.readUnsignedByte();
            this.f61940e = unsignedByte;
            return (unsignedByte & 240) >> 4;
        }
    }

    private static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f61941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f61942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f61943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f61944d;

        public k(int i10, long j10, int i11, int i12) {
            this.f61941a = i10;
            this.f61942b = j10;
            this.f61943c = i11;
            this.f61944d = i12;
        }
    }

    static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f61945a;

        public l(d dVar) {
            this.f61945a = dVar;
        }

        public boolean hasBothEyeViews() {
            d dVar = this.f61945a;
            return dVar != null && dVar.f61922a.f61926a && this.f61945a.f61922a.f61927b;
        }
    }

    static l A(v vVar, int i10, int i11) throws ParserException {
        vVar.setPosition(i10 + 8);
        int position = vVar.getPosition();
        d dVarV = null;
        while (position - i10 < i11) {
            vVar.setPosition(position);
            int i12 = vVar.readInt();
            ExtractorUtil.checkContainerInput(i12 > 0, "childAtomSize must be positive");
            if (vVar.readInt() == 1702454643) {
                dVarV = v(vVar, position, i12);
            }
            position += i12;
        }
        if (dVarV == null) {
            return null;
        }
        return new l(dVarV);
    }

    private static void B(v vVar, int i10, int i11, int i12, int i13, String str, int i14, DrmInitData drmInitData, h hVar, int i15) throws ParserException {
        String str2;
        DrmInitData drmInitData2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        float f10;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25 = i11;
        int i26 = i12;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        h hVar2 = hVar;
        vVar.setPosition(i25 + 16);
        vVar.skipBytes(16);
        int unsignedShort = vVar.readUnsignedShort();
        int unsignedShort2 = vVar.readUnsignedShort();
        vVar.skipBytes(50);
        int position = vVar.getPosition();
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair pairT = t(vVar, i25, i26);
            if (pairT != null) {
                iIntValue = ((Integer) pairT.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((n) pairT.second).f62067b);
                hVar2.f61929a[i15] = (n) pairT.second;
            }
            vVar.setPosition(position);
        }
        String str3 = "video/3gpp";
        String str4 = iIntValue == 1831958048 ? "video/mpeg" : iIntValue == 1211250227 ? "video/3gpp" : null;
        float fR = 1.0f;
        int i27 = 8;
        int i28 = 8;
        List<byte[]> listOf = null;
        String str5 = null;
        byte[] bArrS = null;
        int i29 = -1;
        int i30 = -1;
        int i31 = -1;
        int i32 = -1;
        int i33 = -1;
        int iIsoTransferCharacteristicsToColorTransfer = -1;
        ByteBuffer byteBufferA = null;
        a aVarI = null;
        c cVarL = null;
        NalUnitUtil.k kVar = null;
        boolean z10 = false;
        while (position - i25 < i26) {
            vVar.setPosition(position);
            int position2 = vVar.getPosition();
            int i34 = vVar.readInt();
            if (i34 == 0) {
                str2 = str3;
                if (vVar.getPosition() - i25 == i26) {
                    break;
                }
            } else {
                str2 = str3;
            }
            ExtractorUtil.checkContainerInput(i34 > 0, "childAtomSize must be positive");
            int i35 = vVar.readInt();
            if (i35 == 1635148611) {
                ExtractorUtil.checkContainerInput(str4 == null, null);
                vVar.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(vVar);
                List<byte[]> list = avcConfig.f61492a;
                hVar2.f61931c = avcConfig.f61493b;
                if (!z10) {
                    fR = avcConfig.f61502k;
                }
                String str6 = avcConfig.f61503l;
                int i36 = avcConfig.f61501j;
                int i37 = avcConfig.f61498g;
                drmInitData2 = drmInitDataCopyWithSchemeType;
                i18 = unsignedShort2;
                i19 = iIntValue;
                i30 = i36;
                i33 = avcConfig.f61499h;
                iIsoTransferCharacteristicsToColorTransfer = avcConfig.f61500i;
                i27 = avcConfig.f61496e;
                listOf = list;
                str4 = "video/avc";
                str5 = str6;
                i16 = i37;
                i28 = avcConfig.f61497f;
            } else {
                if (i35 == 1752589123) {
                    ExtractorUtil.checkContainerInput(str4 == null, null);
                    vVar.setPosition(position2 + 8);
                    HevcConfig hevcConfig = HevcConfig.parse(vVar);
                    List<byte[]> list2 = hevcConfig.f61547a;
                    hVar2.f61931c = hevcConfig.f61548b;
                    if (!z10) {
                        fR = hevcConfig.f61558l;
                    }
                    int i38 = hevcConfig.f61559m;
                    int i39 = hevcConfig.f61549c;
                    String str7 = hevcConfig.f61560n;
                    int i40 = hevcConfig.f61557k;
                    listOf = list2;
                    if (i40 != -1) {
                        i29 = i40;
                    }
                    int i41 = hevcConfig.f61554h;
                    int i42 = hevcConfig.f61555i;
                    int i43 = hevcConfig.f61556j;
                    int i44 = hevcConfig.f61552f;
                    int i45 = hevcConfig.f61553g;
                    kVar = hevcConfig.f61561o;
                    drmInitData2 = drmInitDataCopyWithSchemeType;
                    i18 = unsignedShort2;
                    i19 = iIntValue;
                    i33 = i42;
                    iIsoTransferCharacteristicsToColorTransfer = i43;
                    i27 = i44;
                    i30 = i38;
                    str4 = "video/hevc";
                    i31 = i39;
                    i16 = i41;
                    str5 = str7;
                    i28 = i45;
                } else {
                    drmInitData2 = drmInitDataCopyWithSchemeType;
                    if (i35 == 1818785347) {
                        ExtractorUtil.checkContainerInput("video/hevc".equals(str4), "lhvC must follow hvcC atom");
                        NalUnitUtil.k kVar2 = kVar;
                        ExtractorUtil.checkContainerInput(kVar2 != null && kVar2.f58209b.size() >= 2, "must have at least two layers");
                        vVar.setPosition(position2 + 8);
                        HevcConfig layered = HevcConfig.parseLayered(vVar, (NalUnitUtil.k) Assertions.checkNotNull(kVar2));
                        ExtractorUtil.checkContainerInput(hVar2.f61931c == layered.f61548b, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                        int i46 = layered.f61554h;
                        i16 = i32;
                        if (i46 != -1) {
                            ExtractorUtil.checkContainerInput(i16 == i46, "colorSpace must be the same for both views");
                        }
                        int i47 = layered.f61555i;
                        int i48 = i33;
                        if (i47 != -1) {
                            ExtractorUtil.checkContainerInput(i48 == i47, "colorRange must be the same for both views");
                        }
                        int i49 = layered.f61556j;
                        if (i49 != -1) {
                            int i50 = iIsoTransferCharacteristicsToColorTransfer;
                            i24 = i50;
                            ExtractorUtil.checkContainerInput(i50 == i49, "colorTransfer must be the same for both views");
                        } else {
                            i24 = iIsoTransferCharacteristicsToColorTransfer;
                        }
                        ExtractorUtil.checkContainerInput(i27 == layered.f61552f, "bitdepthLuma must be the same for both views");
                        ExtractorUtil.checkContainerInput(i28 == layered.f61553g, "bitdepthChroma must be the same for both views");
                        List<byte[]> list3 = listOf;
                        if (list3 != null) {
                            listOf = ImmutableList.builder().addAll((Iterable<Object>) list3).addAll((Iterable<Object>) layered.f61547a).build();
                        } else {
                            listOf = list3;
                            ExtractorUtil.checkContainerInput(false, "initializationData must be already set from hvcC atom");
                        }
                        kVar = kVar2;
                        str4 = "video/mv-hevc";
                        i18 = unsignedShort2;
                        i19 = iIntValue;
                        i33 = i48;
                        iIsoTransferCharacteristicsToColorTransfer = i24;
                        str5 = layered.f61560n;
                    } else {
                        List<byte[]> listBuildVp9CodecPrivateInitializationData = listOf;
                        i16 = i32;
                        int i51 = i33;
                        int i52 = iIsoTransferCharacteristicsToColorTransfer;
                        NalUnitUtil.k kVar3 = kVar;
                        if (i35 == 1986361461) {
                            l lVarA = A(vVar, position2, i34);
                            if (lVarA == null || lVarA.f61945a == null) {
                                i23 = i29;
                                i29 = i23;
                                kVar = kVar3;
                                i18 = unsignedShort2;
                                i19 = iIntValue;
                                listOf = listBuildVp9CodecPrivateInitializationData;
                                i33 = i51;
                                iIsoTransferCharacteristicsToColorTransfer = i52;
                            } else if (kVar3 == null || kVar3.f58209b.size() < 2) {
                                i23 = i29;
                                if (i23 == -1) {
                                    i29 = lVarA.f61945a.f61922a.f61928c ? 5 : 4;
                                } else {
                                    i29 = i23;
                                }
                                kVar = kVar3;
                                i18 = unsignedShort2;
                                i19 = iIntValue;
                                listOf = listBuildVp9CodecPrivateInitializationData;
                                i33 = i51;
                                iIsoTransferCharacteristicsToColorTransfer = i52;
                            } else {
                                ExtractorUtil.checkContainerInput(lVarA.hasBothEyeViews(), "both eye views must be marked as available");
                                ExtractorUtil.checkContainerInput(!lVarA.f61945a.f61922a.f61928c, "for MV-HEVC, eye_views_reversed must be set to false");
                                i23 = i29;
                                i29 = i23;
                                kVar = kVar3;
                                i18 = unsignedShort2;
                                i19 = iIntValue;
                                listOf = listBuildVp9CodecPrivateInitializationData;
                                i33 = i51;
                                iIsoTransferCharacteristicsToColorTransfer = i52;
                            }
                        } else {
                            int i53 = i29;
                            if (i35 == 1685480259 || i35 == 1685485123) {
                                i17 = i53;
                                i18 = unsignedShort2;
                                i19 = iIntValue;
                                i20 = i28;
                                f10 = fR;
                                i21 = i27;
                                i22 = i52;
                                DolbyVisionConfig dolbyVisionConfig = DolbyVisionConfig.parse(vVar);
                                if (dolbyVisionConfig != null) {
                                    String str8 = dolbyVisionConfig.f61529c;
                                    str4 = MimeTypes.VIDEO_DOLBY_VISION;
                                    str5 = str8;
                                }
                            } else if (i35 == 1987076931) {
                                ExtractorUtil.checkContainerInput(str4 == null, null);
                                String str9 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                vVar.setPosition(position2 + 12);
                                byte unsignedByte = (byte) vVar.readUnsignedByte();
                                byte unsignedByte2 = (byte) vVar.readUnsignedByte();
                                int unsignedByte3 = vVar.readUnsignedByte();
                                i28 = unsignedByte3 >> 4;
                                byte b10 = (byte) ((unsignedByte3 >> 1) & 7);
                                if (str9.equals("video/x-vnd.on2.vp9")) {
                                    listBuildVp9CodecPrivateInitializationData = CodecSpecificDataUtil.buildVp9CodecPrivateInitializationData(unsignedByte, unsignedByte2, (byte) i28, b10);
                                }
                                boolean z11 = (unsignedByte3 & 1) != 0;
                                int unsignedByte4 = vVar.readUnsignedByte();
                                int unsignedByte5 = vVar.readUnsignedByte();
                                int iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(unsignedByte4);
                                i33 = z11 ? 1 : 2;
                                iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedByte5);
                                str4 = str9;
                                i18 = unsignedShort2;
                                i27 = i28;
                                kVar = kVar3;
                                i16 = iIsoColorPrimariesToColorSpace;
                                listOf = listBuildVp9CodecPrivateInitializationData;
                                i29 = i53;
                                i19 = iIntValue;
                            } else if (i35 == 1635135811) {
                                int i54 = i34 - 8;
                                byte[] bArr = new byte[i54];
                                vVar.readBytes(bArr, 0, i54);
                                listOf = ImmutableList.of(bArr);
                                vVar.setPosition(position2 + 8);
                                ColorInfo colorInfoH = h(vVar);
                                int i55 = colorInfoH.f57239e;
                                int i56 = colorInfoH.f57240f;
                                i16 = colorInfoH.f57235a;
                                int i57 = colorInfoH.f57236b;
                                iIsoTransferCharacteristicsToColorTransfer = colorInfoH.f57237c;
                                i27 = i55;
                                i18 = unsignedShort2;
                                i19 = iIntValue;
                                i33 = i57;
                                kVar = kVar3;
                                i29 = i53;
                                i28 = i56;
                                str4 = "video/av01";
                            } else if (i35 == 1668050025) {
                                if (byteBufferA == null) {
                                    byteBufferA = a();
                                }
                                ByteBuffer byteBuffer = byteBufferA;
                                byteBuffer.position(21);
                                byteBuffer.putShort(vVar.readShort());
                                byteBuffer.putShort(vVar.readShort());
                                byteBufferA = byteBuffer;
                                i18 = unsignedShort2;
                                i19 = iIntValue;
                                kVar = kVar3;
                                listOf = listBuildVp9CodecPrivateInitializationData;
                                i33 = i51;
                                iIsoTransferCharacteristicsToColorTransfer = i52;
                                i29 = i53;
                            } else {
                                if (i35 == 1835295606) {
                                    if (byteBufferA == null) {
                                        byteBufferA = a();
                                    }
                                    ByteBuffer byteBuffer2 = byteBufferA;
                                    short s10 = vVar.readShort();
                                    short s11 = vVar.readShort();
                                    i19 = iIntValue;
                                    short s12 = vVar.readShort();
                                    short s13 = vVar.readShort();
                                    int i58 = i28;
                                    short s14 = vVar.readShort();
                                    int i59 = i27;
                                    short s15 = vVar.readShort();
                                    i17 = i53;
                                    short s16 = vVar.readShort();
                                    float f11 = fR;
                                    short s17 = vVar.readShort();
                                    long unsignedInt = vVar.readUnsignedInt();
                                    long unsignedInt2 = vVar.readUnsignedInt();
                                    i18 = unsignedShort2;
                                    byteBuffer2.position(1);
                                    byteBuffer2.putShort(s14);
                                    byteBuffer2.putShort(s15);
                                    byteBuffer2.putShort(s10);
                                    byteBuffer2.putShort(s11);
                                    byteBuffer2.putShort(s12);
                                    byteBuffer2.putShort(s13);
                                    byteBuffer2.putShort(s16);
                                    byteBuffer2.putShort(s17);
                                    byteBuffer2.putShort((short) (unsignedInt / WorkRequest.MIN_BACKOFF_MILLIS));
                                    byteBuffer2.putShort((short) (unsignedInt2 / WorkRequest.MIN_BACKOFF_MILLIS));
                                    byteBufferA = byteBuffer2;
                                    i28 = i58;
                                    i27 = i59;
                                    listOf = listBuildVp9CodecPrivateInitializationData;
                                    i33 = i51;
                                    iIsoTransferCharacteristicsToColorTransfer = i52;
                                    fR = f11;
                                } else {
                                    i17 = i53;
                                    i18 = unsignedShort2;
                                    i19 = iIntValue;
                                    i20 = i28;
                                    f10 = fR;
                                    i21 = i27;
                                    if (i35 == 1681012275) {
                                        ExtractorUtil.checkContainerInput(str4 == null, null);
                                        str4 = str2;
                                    } else if (i35 == 1702061171) {
                                        ExtractorUtil.checkContainerInput(str4 == null, null);
                                        cVarL = l(vVar, position2);
                                        String str10 = cVarL.f61918a;
                                        byte[] bArr2 = cVarL.f61919b;
                                        listOf = bArr2 != null ? ImmutableList.of(bArr2) : listBuildVp9CodecPrivateInitializationData;
                                        str4 = str10;
                                        i28 = i20;
                                        i27 = i21;
                                        i33 = i51;
                                        iIsoTransferCharacteristicsToColorTransfer = i52;
                                        fR = f10;
                                    } else if (i35 == 1651798644) {
                                        aVarI = i(vVar, position2);
                                    } else {
                                        if (i35 == 1885434736) {
                                            fR = r(vVar, position2);
                                            i28 = i20;
                                            i27 = i21;
                                            listOf = listBuildVp9CodecPrivateInitializationData;
                                            i33 = i51;
                                            iIsoTransferCharacteristicsToColorTransfer = i52;
                                            z10 = true;
                                        } else if (i35 == 1937126244) {
                                            bArrS = s(vVar, position2, i34);
                                        } else if (i35 == 1936995172) {
                                            int unsignedByte6 = vVar.readUnsignedByte();
                                            vVar.skipBytes(3);
                                            if (unsignedByte6 == 0) {
                                                int unsignedByte7 = vVar.readUnsignedByte();
                                                if (unsignedByte7 == 0) {
                                                    i17 = 0;
                                                } else if (unsignedByte7 == 1) {
                                                    i17 = 1;
                                                } else if (unsignedByte7 == 2) {
                                                    i17 = 2;
                                                } else if (unsignedByte7 == 3) {
                                                    i17 = 3;
                                                }
                                            }
                                        } else if (i35 == 1634760259) {
                                            int i60 = i34 - 12;
                                            byte[] bArr3 = new byte[i60];
                                            vVar.setPosition(position2 + 12);
                                            vVar.readBytes(bArr3, 0, i60);
                                            listOf = ImmutableList.of(bArr3);
                                            ColorInfo colorInfoF = f(new v(bArr3));
                                            int i61 = colorInfoF.f57239e;
                                            int i62 = colorInfoF.f57240f;
                                            int i63 = colorInfoF.f57235a;
                                            int i64 = colorInfoF.f57236b;
                                            iIsoTransferCharacteristicsToColorTransfer = colorInfoF.f57237c;
                                            i27 = i61;
                                            i28 = i62;
                                            i33 = i64;
                                            fR = f10;
                                            i16 = i63;
                                            str4 = "video/apv";
                                            kVar = kVar3;
                                            i29 = i17;
                                        } else if (i35 == 1668246642) {
                                            i22 = i52;
                                            if (i16 == -1 && i22 == -1) {
                                                int i65 = vVar.readInt();
                                                if (i65 == 1852009592 || i65 == 1852009571) {
                                                    int unsignedShort3 = vVar.readUnsignedShort();
                                                    int unsignedShort4 = vVar.readUnsignedShort();
                                                    vVar.skipBytes(2);
                                                    boolean z12 = i34 == 19 && (vVar.readUnsignedByte() & 128) != 0;
                                                    int iIsoColorPrimariesToColorSpace2 = ColorInfo.isoColorPrimariesToColorSpace(unsignedShort3);
                                                    int i66 = z12 ? 1 : 2;
                                                    i28 = i20;
                                                    i27 = i21;
                                                    listOf = listBuildVp9CodecPrivateInitializationData;
                                                    fR = f10;
                                                    iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedShort4);
                                                    i33 = i66;
                                                    i16 = iIsoColorPrimariesToColorSpace2;
                                                } else {
                                                    Log.w("BoxParsers", "Unsupported color type: " + Mp4Box.getBoxTypeString(i65));
                                                }
                                            }
                                        } else {
                                            i22 = i52;
                                        }
                                        int i67 = i17;
                                        kVar = kVar3;
                                        i29 = i67;
                                    }
                                    i28 = i20;
                                    i27 = i21;
                                    listOf = listBuildVp9CodecPrivateInitializationData;
                                    i33 = i51;
                                    iIsoTransferCharacteristicsToColorTransfer = i52;
                                    fR = f10;
                                }
                                int i672 = i17;
                                kVar = kVar3;
                                i29 = i672;
                            }
                            i28 = i20;
                            i27 = i21;
                            listOf = listBuildVp9CodecPrivateInitializationData;
                            i33 = i51;
                            fR = f10;
                            iIsoTransferCharacteristicsToColorTransfer = i22;
                            int i6722 = i17;
                            kVar = kVar3;
                            i29 = i6722;
                        }
                    }
                }
                position += i34;
                i25 = i11;
                i26 = i12;
                hVar2 = hVar;
                iIntValue = i19;
                drmInitDataCopyWithSchemeType = drmInitData2;
                unsignedShort2 = i18;
                i32 = i16;
                str3 = str2;
            }
            position += i34;
            i25 = i11;
            i26 = i12;
            hVar2 = hVar;
            iIntValue = i19;
            drmInitDataCopyWithSchemeType = drmInitData2;
            unsignedShort2 = i18;
            i32 = i16;
            str3 = str2;
        }
        DrmInitData drmInitData3 = drmInitDataCopyWithSchemeType;
        int i68 = unsignedShort2;
        float f12 = fR;
        List<byte[]> list4 = listOf;
        int i69 = i29;
        int i70 = i32;
        int i71 = i33;
        int i72 = iIsoTransferCharacteristicsToColorTransfer;
        int i73 = i28;
        int i74 = i27;
        if (str4 == null) {
            return;
        }
        Format.b colorInfo = new Format.b().setId(i13).setSampleMimeType(str4).setCodecs(str5).setWidth(unsignedShort).setHeight(i68).setPixelWidthHeightRatio(f12).setRotationDegrees(i14).setProjectionData(bArrS).setStereoMode(i69).setInitializationData(list4).setMaxNumReorderSamples(i30).setMaxSubLayers(i31).setDrmInitData(drmInitData3).setLanguage(str).setColorInfo(new ColorInfo.b().setColorSpace(i70).setColorRange(i71).setColorTransfer(i72).setHdrStaticInfo(byteBufferA != null ? byteBufferA.array() : null).setLumaBitdepth(i74).setChromaBitdepth(i73).build());
        if (aVarI != null) {
            colorInfo.setAverageBitrate(Ints.saturatedCast(aVarI.f61907a)).setPeakBitrate(Ints.saturatedCast(aVarI.f61908b));
        } else if (cVarL != null) {
            colorInfo.setAverageBitrate(Ints.saturatedCast(cVarL.f61920c)).setPeakBitrate(Ints.saturatedCast(cVarL.f61921d));
        }
        hVar.f61930b = colorInfo.build();
    }

    private static r C(v vVar) {
        short s10 = vVar.readShort();
        vVar.skipBytes(2);
        String string = vVar.readString(s10);
        int iMax = Math.max(string.lastIndexOf(43), string.lastIndexOf(45));
        try {
            return new r(new n7.c(Float.parseFloat(string.substring(0, iMax)), Float.parseFloat(string.substring(iMax, string.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[Util.constrainValue(4, 0, length)] && jArr[Util.constrainValue(jArr.length - 4, 0, length)] < j12 && j12 <= j10;
    }

    private static int c(v vVar, int i10, int i11, int i12) throws ParserException {
        int position = vVar.getPosition();
        ExtractorUtil.checkContainerInput(position >= i11, null);
        while (position - i11 < i12) {
            vVar.setPosition(position);
            int i13 = vVar.readInt();
            ExtractorUtil.checkContainerInput(i13 > 0, "childAtomSize must be positive");
            if (vVar.readInt() == i10) {
                return position;
            }
            position += i13;
        }
        return -1;
    }

    private static String d(int i10) {
        char[] cArr = {(char) (((i10 >> 10) & 31) + 96), (char) (((i10 >> 5) & 31) + 96), (char) ((i10 & 31) + 96)};
        for (int i11 = 0; i11 < 3; i11++) {
            char c10 = cArr[i11];
            if (c10 < 'a' || c10 > 'z') {
                return null;
            }
        }
        return new String(cArr);
    }

    private static int e(int i10) {
        if (i10 == 1936684398) {
            return 1;
        }
        if (i10 == 1986618469) {
            return 2;
        }
        if (i10 == 1952807028 || i10 == 1935832172 || i10 == 1937072756 || i10 == 1668047728) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
    }

    private static ColorInfo f(v vVar) {
        ColorInfo.b bVar = new ColorInfo.b();
        u uVar = new u(vVar.getData());
        uVar.setPosition(vVar.getPosition() * 8);
        uVar.skipBytes(1);
        int bits = uVar.readBits(8);
        for (int i10 = 0; i10 < bits; i10++) {
            uVar.skipBytes(1);
            int bits2 = uVar.readBits(8);
            for (int i11 = 0; i11 < bits2; i11++) {
                uVar.skipBits(6);
                boolean bit = uVar.readBit();
                uVar.skipBit();
                uVar.skipBytes(11);
                uVar.skipBits(4);
                int bits3 = uVar.readBits(4) + 8;
                bVar.setLumaBitdepth(bits3);
                bVar.setChromaBitdepth(bits3);
                uVar.skipBytes(1);
                if (bit) {
                    int bits4 = uVar.readBits(8);
                    int bits5 = uVar.readBits(8);
                    uVar.skipBytes(1);
                    bVar.setColorSpace(ColorInfo.isoColorPrimariesToColorSpace(bits4)).setColorRange(uVar.readBit() ? 1 : 2).setColorTransfer(ColorInfo.isoTransferCharacteristicsToColorTransfer(bits5));
                }
            }
        }
        return bVar.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void g(io.bidmachine.media3.common.util.v r26, int r27, int r28, int r29, int r30, java.lang.String r31, boolean r32, io.bidmachine.media3.common.DrmInitData r33, io.bidmachine.media3.extractor.mp4.BoxParser.h r34, int r35) throws io.bidmachine.media3.common.ParserException {
        /*
            Method dump skipped, instruction units count: 1215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.mp4.BoxParser.g(io.bidmachine.media3.common.util.v, int, int, int, int, java.lang.String, boolean, io.bidmachine.media3.common.DrmInitData, io.bidmachine.media3.extractor.mp4.BoxParser$h, int):void");
    }

    private static ColorInfo h(v vVar) {
        ColorInfo.b bVar = new ColorInfo.b();
        u uVar = new u(vVar.getData());
        uVar.setPosition(vVar.getPosition() * 8);
        uVar.skipBytes(1);
        int bits = uVar.readBits(3);
        uVar.skipBits(6);
        boolean bit = uVar.readBit();
        boolean bit2 = uVar.readBit();
        if (bits == 2 && bit) {
            bVar.setLumaBitdepth(bit2 ? 12 : 10);
            bVar.setChromaBitdepth(bit2 ? 12 : 10);
        } else if (bits <= 2) {
            bVar.setLumaBitdepth(bit ? 10 : 8);
            bVar.setChromaBitdepth(bit ? 10 : 8);
        }
        uVar.skipBits(13);
        uVar.skipBit();
        int bits2 = uVar.readBits(4);
        if (bits2 != 1) {
            Log.i("BoxParsers", "Unsupported obu_type: " + bits2);
            return bVar.build();
        }
        if (uVar.readBit()) {
            Log.i("BoxParsers", "Unsupported obu_extension_flag");
            return bVar.build();
        }
        boolean bit3 = uVar.readBit();
        uVar.skipBit();
        if (bit3 && uVar.readBits(8) > 127) {
            Log.i("BoxParsers", "Excessive obu_size");
            return bVar.build();
        }
        int bits3 = uVar.readBits(3);
        uVar.skipBit();
        if (uVar.readBit()) {
            Log.i("BoxParsers", "Unsupported reduced_still_picture_header");
            return bVar.build();
        }
        if (uVar.readBit()) {
            Log.i("BoxParsers", "Unsupported timing_info_present_flag");
            return bVar.build();
        }
        if (uVar.readBit()) {
            Log.i("BoxParsers", "Unsupported initial_display_delay_present_flag");
            return bVar.build();
        }
        int bits4 = uVar.readBits(5);
        boolean z10 = false;
        for (int i10 = 0; i10 <= bits4; i10++) {
            uVar.skipBits(12);
            if (uVar.readBits(5) > 7) {
                uVar.skipBit();
            }
        }
        int bits5 = uVar.readBits(4);
        int bits6 = uVar.readBits(4);
        uVar.skipBits(bits5 + 1);
        uVar.skipBits(bits6 + 1);
        if (uVar.readBit()) {
            uVar.skipBits(7);
        }
        uVar.skipBits(7);
        boolean bit4 = uVar.readBit();
        if (bit4) {
            uVar.skipBits(2);
        }
        if ((uVar.readBit() ? 2 : uVar.readBits(1)) > 0 && !uVar.readBit()) {
            uVar.skipBits(1);
        }
        if (bit4) {
            uVar.skipBits(3);
        }
        uVar.skipBits(3);
        boolean bit5 = uVar.readBit();
        if (bits3 == 2 && bit5) {
            uVar.skipBit();
        }
        if (bits3 != 1 && uVar.readBit()) {
            z10 = true;
        }
        if (uVar.readBit()) {
            int bits7 = uVar.readBits(8);
            int bits8 = uVar.readBits(8);
            bVar.setColorSpace(ColorInfo.isoColorPrimariesToColorSpace(bits7)).setColorRange(((z10 || bits7 != 1 || bits8 != 13 || uVar.readBits(8) != 0) ? uVar.readBits(1) : 1) != 1 ? 2 : 1).setColorTransfer(ColorInfo.isoTransferCharacteristicsToColorTransfer(bits8));
        }
        return bVar.build();
    }

    private static a i(v vVar, int i10) {
        vVar.setPosition(i10 + 8);
        vVar.skipBytes(4);
        return new a(vVar.readUnsignedInt(), vVar.readUnsignedInt());
    }

    static Pair j(v vVar, int i10, int i11) throws ParserException {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String string = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            vVar.setPosition(i12);
            int i15 = vVar.readInt();
            int i16 = vVar.readInt();
            if (i16 == 1718775137) {
                numValueOf = Integer.valueOf(vVar.readInt());
            } else if (i16 == 1935894637) {
                vVar.skipBytes(4);
                string = vVar.readString(4);
            } else if (i16 == 1935894633) {
                i13 = i12;
                i14 = i15;
            }
            i12 += i15;
        }
        if (!"cenc".equals(string) && !"cbc1".equals(string) && !"cens".equals(string) && !"cbcs".equals(string)) {
            return null;
        }
        ExtractorUtil.checkContainerInput(numValueOf != null, "frma atom is mandatory");
        ExtractorUtil.checkContainerInput(i13 != -1, "schi atom is mandatory");
        n nVarU = u(vVar, i13, i14, string);
        ExtractorUtil.checkContainerInput(nVarU != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (n) Util.castNonNull(nVarU));
    }

    private static Pair k(Mp4Box.b bVar) {
        Mp4Box.c leafBoxOfType = bVar.getLeafBoxOfType(Atom.TYPE_elst);
        if (leafBoxOfType == null) {
            return null;
        }
        v vVar = leafBoxOfType.f58152b;
        vVar.setPosition(8);
        int fullBoxVersion = parseFullBoxVersion(vVar.readInt());
        int unsignedIntToInt = vVar.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i10 = 0; i10 < unsignedIntToInt; i10++) {
            jArr[i10] = fullBoxVersion == 1 ? vVar.readUnsignedLongToLong() : vVar.readUnsignedInt();
            jArr2[i10] = fullBoxVersion == 1 ? vVar.readLong() : vVar.readInt();
            if (vVar.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            vVar.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static c l(v vVar, int i10) {
        vVar.setPosition(i10 + 12);
        vVar.skipBytes(1);
        m(vVar);
        vVar.skipBytes(2);
        int unsignedByte = vVar.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            vVar.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            vVar.skipBytes(vVar.readUnsignedByte());
        }
        if ((unsignedByte & 32) != 0) {
            vVar.skipBytes(2);
        }
        vVar.skipBytes(1);
        m(vVar);
        String mimeTypeFromMp4ObjectType = io.bidmachine.media3.common.MimeTypes.getMimeTypeFromMp4ObjectType(vVar.readUnsignedByte());
        if ("audio/mpeg".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts.hd".equals(mimeTypeFromMp4ObjectType)) {
            return new c(mimeTypeFromMp4ObjectType, null, -1L, -1L);
        }
        vVar.skipBytes(4);
        long unsignedInt = vVar.readUnsignedInt();
        long unsignedInt2 = vVar.readUnsignedInt();
        vVar.skipBytes(1);
        int iM = m(vVar);
        byte[] bArr = new byte[iM];
        vVar.readBytes(bArr, 0, iM);
        return new c(mimeTypeFromMp4ObjectType, bArr, unsignedInt2 > 0 ? unsignedInt2 : -1L, unsignedInt > 0 ? unsignedInt : -1L);
    }

    private static int m(v vVar) {
        int unsignedByte = vVar.readUnsignedByte();
        int i10 = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = vVar.readUnsignedByte();
            i10 = (i10 << 7) | (unsignedByte & 127);
        }
        return i10;
    }

    public static void maybeSkipRemainingMetaBoxHeaderBytes(v vVar) {
        int position = vVar.getPosition();
        vVar.skipBytes(4);
        if (vVar.readInt() != 1751411826) {
            position += 4;
        }
        vVar.setPosition(position);
    }

    private static int n(v vVar) {
        vVar.setPosition(16);
        return vVar.readInt();
    }

    private static r o(v vVar, int i10) {
        vVar.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (vVar.getPosition() < i10) {
            r.a ilstElement = MetadataUtil.parseIlstElement(vVar);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new r(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        r6 = -9223372036854775807L;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static io.bidmachine.media3.extractor.mp4.BoxParser.e p(io.bidmachine.media3.common.util.v r11) {
        /*
            r0 = 8
            r11.setPosition(r0)
            int r1 = r11.readInt()
            int r1 = parseFullBoxVersion(r1)
            if (r1 != 0) goto L11
            r2 = r0
            goto L13
        L11:
            r2 = 16
        L13:
            r11.skipBytes(r2)
            long r9 = r11.readUnsignedInt()
            int r2 = r11.getPosition()
            if (r1 != 0) goto L21
            r0 = 4
        L21:
            r3 = 0
        L22:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 >= r0) goto L55
            byte[] r6 = r11.getData()
            int r7 = r2 + r3
            r6 = r6[r7]
            r7 = -1
            if (r6 == r7) goto L52
            if (r1 != 0) goto L3b
            long r0 = r11.readUnsignedInt()
            goto L3f
        L3b:
            long r0 = r11.readUnsignedLongToLong()
        L3f:
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L47
        L45:
            r6 = r4
            goto L59
        L47:
            r5 = 1000000(0xf4240, double:4.940656E-318)
            r3 = r0
            r7 = r9
            long r0 = io.bidmachine.media3.common.util.Util.scaleLargeTimestamp(r3, r5, r7)
            r6 = r0
            goto L59
        L52:
            int r3 = r3 + 1
            goto L22
        L55:
            r11.skipBytes(r0)
            goto L45
        L59:
            int r11 = r11.readUnsignedShort()
            java.lang.String r8 = d(r11)
            io.bidmachine.media3.extractor.mp4.BoxParser$e r11 = new io.bidmachine.media3.extractor.mp4.BoxParser$e
            r3 = r11
            r4 = r9
            r3.<init>(r4, r6, r8)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.mp4.BoxParser.p(io.bidmachine.media3.common.util.v):io.bidmachine.media3.extractor.mp4.BoxParser$e");
    }

    public static int parseFullBoxFlags(int i10) {
        return i10 & ViewCompat.MEASURED_SIZE_MASK;
    }

    public static int parseFullBoxVersion(int i10) {
        return (i10 >> 24) & 255;
    }

    @Nullable
    public static r parseMdtaFromMeta(Mp4Box.b bVar) {
        Mp4Box.c leafBoxOfType = bVar.getLeafBoxOfType(Atom.TYPE_hdlr);
        Mp4Box.c leafBoxOfType2 = bVar.getLeafBoxOfType(Atom.TYPE_keys);
        Mp4Box.c leafBoxOfType3 = bVar.getLeafBoxOfType(Atom.TYPE_ilst);
        if (leafBoxOfType == null || leafBoxOfType2 == null || leafBoxOfType3 == null || n(leafBoxOfType.f58152b) != 1835299937) {
            return null;
        }
        v vVar = leafBoxOfType2.f58152b;
        vVar.setPosition(12);
        int i10 = vVar.readInt();
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = vVar.readInt();
            vVar.skipBytes(4);
            strArr[i11] = vVar.readString(i12 - 8);
        }
        v vVar2 = leafBoxOfType3.f58152b;
        vVar2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (vVar2.bytesLeft() > 8) {
            int position = vVar2.getPosition();
            int i13 = vVar2.readInt();
            int i14 = vVar2.readInt() - 1;
            if (i14 < 0 || i14 >= i10) {
                Log.w("BoxParsers", "Skipped metadata with unknown key index: " + i14);
            } else {
                n7.a mdtaMetadataEntryFromIlst = MetadataUtil.parseMdtaMetadataEntryFromIlst(vVar2, position + i13, strArr[i14]);
                if (mdtaMetadataEntryFromIlst != null) {
                    arrayList.add(mdtaMetadataEntryFromIlst);
                }
            }
            vVar2.setPosition(position + i13);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new r(arrayList);
    }

    public static Mp4TimestampData parseMvhd(v vVar) {
        long unsignedInt;
        long unsignedInt2;
        vVar.setPosition(8);
        if (parseFullBoxVersion(vVar.readInt()) == 0) {
            unsignedInt = vVar.readUnsignedInt();
            unsignedInt2 = vVar.readUnsignedInt();
        } else {
            unsignedInt = vVar.readLong();
            unsignedInt2 = vVar.readLong();
        }
        return new Mp4TimestampData(unsignedInt, unsignedInt2, vVar.readUnsignedInt());
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.bidmachine.media3.extractor.mp4.p parseStbl(io.bidmachine.media3.extractor.mp4.m r41, io.bidmachine.media3.container.Mp4Box.b r42, e8.k r43) throws io.bidmachine.media3.common.ParserException {
        /*
            Method dump skipped, instruction units count: 1517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.mp4.BoxParser.parseStbl(io.bidmachine.media3.extractor.mp4.m, io.bidmachine.media3.container.Mp4Box$b, e8.k):io.bidmachine.media3.extractor.mp4.p");
    }

    @Nullable
    public static m parseTrak(Mp4Box.b bVar, Mp4Box.c cVar, long j10, @Nullable DrmInitData drmInitData, boolean z10, boolean z11) throws ParserException {
        Mp4Box.c cVar2;
        long j11;
        long[] jArr;
        long[] jArr2;
        Format formatBuild;
        Mp4Box.b containerBoxOfType;
        Pair pairK;
        Mp4Box.b bVar2 = (Mp4Box.b) Assertions.checkNotNull(bVar.getContainerBoxOfType(Atom.TYPE_mdia));
        int iE = e(n(((Mp4Box.c) Assertions.checkNotNull(bVar2.getLeafBoxOfType(Atom.TYPE_hdlr))).f58152b));
        if (iE == -1) {
            return null;
        }
        k kVarY = y(((Mp4Box.c) Assertions.checkNotNull(bVar.getLeafBoxOfType(Atom.TYPE_tkhd))).f58152b);
        if (j10 == -9223372036854775807L) {
            cVar2 = cVar;
            j11 = kVarY.f61942b;
        } else {
            cVar2 = cVar;
            j11 = j10;
        }
        long j12 = parseMvhd(cVar2.f58152b).f58155c;
        long jScaleLargeTimestamp = j11 != -9223372036854775807L ? Util.scaleLargeTimestamp(j11, 1000000L, j12) : -9223372036854775807L;
        Mp4Box.b bVar3 = (Mp4Box.b) Assertions.checkNotNull(((Mp4Box.b) Assertions.checkNotNull(bVar2.getContainerBoxOfType(Atom.TYPE_minf))).getContainerBoxOfType(Atom.TYPE_stbl));
        e eVarP = p(((Mp4Box.c) Assertions.checkNotNull(bVar2.getLeafBoxOfType(Atom.TYPE_mdhd))).f58152b);
        Mp4Box.c leafBoxOfType = bVar3.getLeafBoxOfType(Atom.TYPE_stsd);
        if (leafBoxOfType == null) {
            throw ParserException.createForMalformedContainer("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        h hVarW = w(leafBoxOfType.f58152b, kVarY.f61941a, kVarY.f61944d, eVarP.f61925c, drmInitData, z11);
        if (z10 || (containerBoxOfType = bVar.getContainerBoxOfType(Atom.TYPE_edts)) == null || (pairK = k(containerBoxOfType)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairK.first;
            jArr2 = (long[]) pairK.second;
            jArr = jArr3;
        }
        if (hVarW.f61930b == null) {
            return null;
        }
        if (kVarY.f61943c != 0) {
            n7.b bVar4 = new n7.b(kVarY.f61943c);
            Format.b bVarBuildUpon = hVarW.f61930b.buildUpon();
            r rVar = hVarW.f61930b.f57306l;
            formatBuild = bVarBuildUpon.setMetadata(rVar != null ? rVar.copyWithAppendedEntries(bVar4) : new r(bVar4)).build();
        } else {
            formatBuild = hVarW.f61930b;
        }
        return new m(kVarY.f61941a, iE, eVarP.f61923a, j12, jScaleLargeTimestamp, eVarP.f61924b, formatBuild, hVarW.f61932d, hVarW.f61929a, hVarW.f61931c, jArr, jArr2);
    }

    public static List<p> parseTraks(Mp4Box.b bVar, e8.k kVar, long j10, @Nullable DrmInitData drmInitData, boolean z10, boolean z11, com.google.common.base.d dVar) throws ParserException {
        m mVar;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < bVar.f58151d.size(); i10++) {
            Mp4Box.b bVar2 = (Mp4Box.b) bVar.f58151d.get(i10);
            if (bVar2.f58148a == 1953653099 && (mVar = (m) dVar.apply(parseTrak(bVar2, (Mp4Box.c) Assertions.checkNotNull(bVar.getLeafBoxOfType(Atom.TYPE_mvhd)), j10, drmInitData, z10, z11))) != null) {
                arrayList.add(parseStbl(mVar, (Mp4Box.b) Assertions.checkNotNull(((Mp4Box.b) Assertions.checkNotNull(((Mp4Box.b) Assertions.checkNotNull(bVar2.getContainerBoxOfType(Atom.TYPE_mdia))).getContainerBoxOfType(Atom.TYPE_minf))).getContainerBoxOfType(Atom.TYPE_stbl)), kVar));
            }
        }
        return arrayList;
    }

    public static r parseUdta(Mp4Box.c cVar) {
        v vVar = cVar.f58152b;
        vVar.setPosition(8);
        r rVar = new r(new r.a[0]);
        while (vVar.bytesLeft() >= 8) {
            int position = vVar.getPosition();
            int i10 = vVar.readInt();
            int i11 = vVar.readInt();
            if (i11 == 1835365473) {
                vVar.setPosition(position);
                rVar = rVar.copyWithAppendedEntriesFrom(z(vVar, position + i10));
            } else if (i11 == 1936553057) {
                vVar.setPosition(position);
                rVar = rVar.copyWithAppendedEntriesFrom(SmtaAtomUtil.parseSmta(vVar, position + i10));
            } else if (i11 == -1451722374) {
                rVar = rVar.copyWithAppendedEntriesFrom(C(vVar));
            }
            vVar.setPosition(position + i10);
        }
        return rVar;
    }

    private static void q(v vVar, int i10, int i11, int i12, h hVar) {
        vVar.setPosition(i11 + 16);
        if (i10 == 1835365492) {
            vVar.readNullTerminatedString();
            String nullTerminatedString = vVar.readNullTerminatedString();
            if (nullTerminatedString != null) {
                hVar.f61930b = new Format.b().setId(i12).setSampleMimeType(nullTerminatedString).build();
            }
        }
    }

    private static float r(v vVar, int i10) {
        vVar.setPosition(i10 + 8);
        return vVar.readUnsignedIntToInt() / vVar.readUnsignedIntToInt();
    }

    private static byte[] s(v vVar, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            vVar.setPosition(i12);
            int i13 = vVar.readInt();
            if (vVar.readInt() == 1886547818) {
                return Arrays.copyOfRange(vVar.getData(), i12, i13 + i12);
            }
            i12 += i13;
        }
        return null;
    }

    private static Pair t(v vVar, int i10, int i11) throws ParserException {
        Pair pairJ;
        int position = vVar.getPosition();
        while (position - i10 < i11) {
            vVar.setPosition(position);
            int i12 = vVar.readInt();
            ExtractorUtil.checkContainerInput(i12 > 0, "childAtomSize must be positive");
            if (vVar.readInt() == 1936289382 && (pairJ = j(vVar, position, i12)) != null) {
                return pairJ;
            }
            position += i12;
        }
        return null;
    }

    private static n u(v vVar, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            vVar.setPosition(i14);
            int i15 = vVar.readInt();
            if (vVar.readInt() == 1952804451) {
                int fullBoxVersion = parseFullBoxVersion(vVar.readInt());
                vVar.skipBytes(1);
                if (fullBoxVersion == 0) {
                    vVar.skipBytes(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int unsignedByte = vVar.readUnsignedByte();
                    i12 = unsignedByte & 15;
                    i13 = (unsignedByte & 240) >> 4;
                }
                boolean z10 = vVar.readUnsignedByte() == 1;
                int unsignedByte2 = vVar.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                vVar.readBytes(bArr2, 0, 16);
                if (z10 && unsignedByte2 == 0) {
                    int unsignedByte3 = vVar.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    vVar.readBytes(bArr, 0, unsignedByte3);
                }
                return new n(z10, str, unsignedByte2, bArr2, i13, i12, bArr);
            }
            i14 += i15;
        }
    }

    private static d v(v vVar, int i10, int i11) throws ParserException {
        vVar.setPosition(i10 + 8);
        int position = vVar.getPosition();
        while (position - i10 < i11) {
            vVar.setPosition(position);
            int i12 = vVar.readInt();
            ExtractorUtil.checkContainerInput(i12 > 0, "childAtomSize must be positive");
            if (vVar.readInt() == 1937011305) {
                vVar.skipBytes(4);
                int unsignedByte = vVar.readUnsignedByte();
                return new d(new g((unsignedByte & 1) == 1, (unsignedByte & 2) == 2, (unsignedByte & 8) == 8));
            }
            position += i12;
        }
        return null;
    }

    private static h w(v vVar, int i10, int i11, String str, DrmInitData drmInitData, boolean z10) throws ParserException {
        int i12;
        vVar.setPosition(12);
        int i13 = vVar.readInt();
        h hVar = new h(i13);
        for (int i14 = 0; i14 < i13; i14++) {
            int position = vVar.getPosition();
            int i15 = vVar.readInt();
            ExtractorUtil.checkContainerInput(i15 > 0, "childAtomSize must be positive");
            int i16 = vVar.readInt();
            if (i16 == 1635148593 || i16 == 1635148595 || i16 == 1701733238 || i16 == 1831958048 || i16 == 1836070006 || i16 == 1752589105 || i16 == 1751479857 || i16 == 1932670515 || i16 == 1211250227 || i16 == 1748121139 || i16 == 1987063864 || i16 == 1987063865 || i16 == 1635135537 || i16 == 1685479798 || i16 == 1685479729 || i16 == 1685481573 || i16 == 1685481521 || i16 == 1634760241) {
                i12 = position;
                B(vVar, i16, i12, i15, i10, str, i11, drmInitData, hVar, i14);
            } else if (i16 == 1836069985 || i16 == 1701733217 || i16 == 1633889587 || i16 == 1700998451 || i16 == 1633889588 || i16 == 1835823201 || i16 == 1685353315 || i16 == 1685353317 || i16 == 1685353320 || i16 == 1685353324 || i16 == 1685353336 || i16 == 1935764850 || i16 == 1935767394 || i16 == 1819304813 || i16 == 1936684916 || i16 == 1953984371 || i16 == 778924082 || i16 == 778924083 || i16 == 1835557169 || i16 == 1835560241 || i16 == 1634492771 || i16 == 1634492791 || i16 == 1970037111 || i16 == 1332770163 || i16 == 1716281667 || i16 == 1767992678) {
                i12 = position;
                g(vVar, i16, position, i15, i10, str, z10, drmInitData, hVar, i14);
            } else {
                if (i16 == 1414810956 || i16 == 1954034535 || i16 == 2004251764 || i16 == 1937010800 || i16 == 1664495672) {
                    x(vVar, i16, position, i15, i10, str, hVar);
                } else if (i16 == 1835365492) {
                    q(vVar, i16, position, i10, hVar);
                } else if (i16 == 1667329389) {
                    hVar.f61930b = new Format.b().setId(i10).setSampleMimeType("application/x-camera-motion").build();
                }
                i12 = position;
            }
            vVar.setPosition(i12 + i15);
        }
        return hVar;
    }

    private static void x(v vVar, int i10, int i11, int i12, int i13, String str, h hVar) {
        vVar.setPosition(i11 + 16);
        String str2 = "application/ttml+xml";
        ImmutableList immutableListOf = null;
        long j10 = Long.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535) {
                int i14 = i12 - 16;
                byte[] bArr = new byte[i14];
                vVar.readBytes(bArr, 0, i14);
                immutableListOf = ImmutableList.of(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i10 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else {
                if (i10 != 1664495672) {
                    throw new IllegalStateException();
                }
                hVar.f61932d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        hVar.f61930b = new Format.b().setId(i13).setSampleMimeType(str2).setLanguage(str).setSubsampleOffsetUs(j10).setInitializationData(immutableListOf).build();
    }

    private static k y(v vVar) {
        long j10;
        vVar.setPosition(8);
        int fullBoxVersion = parseFullBoxVersion(vVar.readInt());
        vVar.skipBytes(fullBoxVersion == 0 ? 8 : 16);
        int i10 = vVar.readInt();
        vVar.skipBytes(4);
        int position = vVar.getPosition();
        int i11 = fullBoxVersion == 0 ? 4 : 8;
        int i12 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i12 >= i11) {
                vVar.skipBytes(i11);
                break;
            }
            if (vVar.getData()[position + i12] != -1) {
                long unsignedInt = fullBoxVersion == 0 ? vVar.readUnsignedInt() : vVar.readUnsignedLongToLong();
                if (unsignedInt != 0) {
                    j10 = unsignedInt;
                }
            } else {
                i12++;
            }
        }
        vVar.skipBytes(10);
        int unsignedShort = vVar.readUnsignedShort();
        vVar.skipBytes(4);
        int i13 = vVar.readInt();
        int i14 = vVar.readInt();
        vVar.skipBytes(4);
        int i15 = vVar.readInt();
        int i16 = vVar.readInt();
        return new k(i10, j10, unsignedShort, (i13 == 0 && i14 == 65536 && i15 == -65536 && i16 == 0) ? 90 : (i13 == 0 && i14 == -65536 && i15 == 65536 && i16 == 0) ? 270 : (i13 == -65536 && i14 == 0 && i15 == 0 && i16 == -65536) ? 180 : 0);
    }

    private static r z(v vVar, int i10) {
        vVar.skipBytes(8);
        maybeSkipRemainingMetaBoxHeaderBytes(vVar);
        while (vVar.getPosition() < i10) {
            int position = vVar.getPosition();
            int i11 = vVar.readInt();
            if (vVar.readInt() == 1768715124) {
                vVar.setPosition(position);
                return o(vVar, position + i11);
            }
            vVar.setPosition(position + i11);
        }
        return null;
    }
}
