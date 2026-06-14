package com.google.zxing.datamatrix.encoder;

import androidx.compose.material.MenuKt;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.explorestack.protobuf.openrtb.LossReason;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;

/* JADX INFO: loaded from: classes7.dex */
public final class ErrorCorrection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f30583a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f30584b = {new int[]{228, 48, 15, 111, 62}, new int[]{23, 68, 144, 134, 240, 92, 254}, new int[]{28, 24, 185, 166, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 248, 116, 255, 110, 61}, new int[]{175, 138, 205, 12, 194, 168, 39, 245, 60, 97, MenuKt.InTransitionDuration}, new int[]{41, 153, 158, 91, 61, 42, 142, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 97, 178, 100, 242}, new int[]{156, 97, 192, 252, 95, 9, 157, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 138, 45, 18, 186, 83, 185}, new int[]{83, 195, 100, 39, TsExtractor.TS_PACKET_SIZE, 75, 66, 61, 241, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 109, 129, 94, 254, Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE, 48, 90, TsExtractor.TS_PACKET_SIZE}, new int[]{15, 195, 244, 9, 233, 71, 168, 2, TsExtractor.TS_PACKET_SIZE, 160, 153, 145, 253, 79, 108, 82, 27, 174, 186, TsExtractor.TS_STREAM_TYPE_AC4}, new int[]{52, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 88, 205, 109, 39, 176, 21, 155, 197, 251, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 155, 21, 5, TsExtractor.TS_STREAM_TYPE_AC4, 254, 124, 12, 181, 184, 96, 50, 193}, new int[]{LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, 231, 43, 97, 71, 96, 103, 174, 37, 151, 170, 53, 75, 34, 249, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 17, 138, 110, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 141, Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE, MenuKt.InTransitionDuration, 151, 233, 168, 93, 255}, new int[]{245, 127, 242, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 130, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 162, 181, 102, MenuKt.InTransitionDuration, 84, 179, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 251, 80, 182, 229, 18, 2, 4, 68, 33, 101, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 95, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 44, 175, 184, 59, 25, Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE, 98, 81, 112}, new int[]{77, 193, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 31, 19, 38, 22, 153, 247, 105, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 2, 245, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 242, 8, 175, 95, 100, 9, 167, 105, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 111, 57, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 21, 1, 253, 57, 54, 101, 248, 202, 69, 50, 150, 177, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 5, 9, 5}, new int[]{245, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, TsExtractor.TS_STREAM_TYPE_AC4, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 96, 32, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 22, 238, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 238, 231, 205, TsExtractor.TS_PACKET_SIZE, 237, 87, 191, 106, 16, 147, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 23, 37, 90, 170, 205, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 88, MenuKt.InTransitionDuration, 100, 66, 138, 186, 240, 82, 44, 176, 87, 187, 147, 160, 175, 69, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 92, 253, Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE, 19}, new int[]{175, 9, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 238, 12, 17, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 208, 100, 29, 175, 170, 230, 192, 215, 235, 150, 159, 36, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 38, 200, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 54, 228, 146, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 234, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 203, 29, 232, 144, 238, 22, 150, 201, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 62, 207, 164, 13, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 245, 127, 67, 247, 28, 155, 43, 203, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, 233, 53, 143, 46}, new int[]{242, 93, 169, 50, 144, 210, 39, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 202, TsExtractor.TS_PACKET_SIZE, 201, 189, 143, 108, 196, 37, 185, 112, 134, 230, 245, 63, 197, FacebookRequestErrorClassification.EC_INVALID_TOKEN, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 106, 185, Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, 175, 64, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 71, 161, 44, 147, 6, 27, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 51, 63, 87, 10, 40, 130, TsExtractor.TS_PACKET_SIZE, 17, 163, 31, 176, 170, 4, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, 232, 7, 94, 166, 224, 124, 86, 47, 11, 204}, new int[]{Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 228, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 89, 251, 149, 159, 56, 89, 33, 147, 244, 154, 36, 73, 127, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 248, 180, 234, 197, 158, 177, 68, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 93, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 15, 160, 227, 236, 66, 139, 153, 185, 202, 167, 179, 25, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 232, 96, 210, 231, Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 239, 181, 241, 59, 52, TsExtractor.TS_STREAM_TYPE_AC4, 25, 49, 232, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, 189, 64, 54, 108, 153, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 63, 96, 103, 82, 186}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f30585c = new int[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f30586d = new int[255];

    static {
        int i10 = 1;
        for (int i11 = 0; i11 < 255; i11++) {
            f30586d[i11] = i10;
            f30585c[i10] = i11;
            i10 *= 2;
            if (i10 >= 256) {
                i10 ^= 301;
            }
        }
    }

    private static String a(CharSequence charSequence, int i10) {
        int i11;
        int i12;
        int i13 = 0;
        while (true) {
            int[] iArr = f30583a;
            if (i13 >= iArr.length) {
                i13 = -1;
                break;
            }
            if (iArr[i13] == i10) {
                break;
            }
            i13++;
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("Illegal number of error correction codewords specified: " + i10);
        }
        int[] iArr2 = f30584b[i13];
        char[] cArr = new char[i10];
        for (int i14 = 0; i14 < i10; i14++) {
            cArr[i14] = 0;
        }
        for (int i15 = 0; i15 < charSequence.length(); i15++) {
            int i16 = i10 - 1;
            int iCharAt = cArr[i16] ^ charSequence.charAt(i15);
            while (i16 > 0) {
                if (iCharAt == 0 || (i12 = iArr2[i16]) == 0) {
                    cArr[i16] = cArr[i16 - 1];
                } else {
                    char c10 = cArr[i16 - 1];
                    int[] iArr3 = f30586d;
                    int[] iArr4 = f30585c;
                    cArr[i16] = (char) (iArr3[(iArr4[iCharAt] + iArr4[i12]) % 255] ^ c10);
                }
                i16--;
            }
            if (iCharAt == 0 || (i11 = iArr2[0]) == 0) {
                cArr[0] = 0;
            } else {
                int[] iArr5 = f30586d;
                int[] iArr6 = f30585c;
                cArr[0] = (char) iArr5[(iArr6[iCharAt] + iArr6[i11]) % 255];
            }
        }
        char[] cArr2 = new char[i10];
        for (int i17 = 0; i17 < i10; i17++) {
            cArr2[i17] = cArr[(i10 - i17) - 1];
        }
        return String.valueOf(cArr2);
    }

    public static String encodeECC200(String str, SymbolInfo symbolInfo) {
        if (str.length() != symbolInfo.getDataCapacity()) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        StringBuilder sb2 = new StringBuilder(symbolInfo.getDataCapacity() + symbolInfo.getErrorCodewords());
        sb2.append(str);
        int interleavedBlockCount = symbolInfo.getInterleavedBlockCount();
        if (interleavedBlockCount == 1) {
            sb2.append(a(str, symbolInfo.getErrorCodewords()));
        } else {
            sb2.setLength(sb2.capacity());
            int[] iArr = new int[interleavedBlockCount];
            int[] iArr2 = new int[interleavedBlockCount];
            int i10 = 0;
            while (i10 < interleavedBlockCount) {
                int i11 = i10 + 1;
                iArr[i10] = symbolInfo.getDataLengthForInterleavedBlock(i11);
                iArr2[i10] = symbolInfo.getErrorLengthForInterleavedBlock(i11);
                i10 = i11;
            }
            for (int i12 = 0; i12 < interleavedBlockCount; i12++) {
                StringBuilder sb3 = new StringBuilder(iArr[i12]);
                for (int i13 = i12; i13 < symbolInfo.getDataCapacity(); i13 += interleavedBlockCount) {
                    sb3.append(str.charAt(i13));
                }
                String strA = a(sb3.toString(), iArr2[i12]);
                int i14 = 0;
                int i15 = i12;
                while (i15 < iArr2[i12] * interleavedBlockCount) {
                    sb2.setCharAt(symbolInfo.getDataCapacity() + i15, strA.charAt(i14));
                    i15 += interleavedBlockCount;
                    i14++;
                }
            }
        }
        return sb2.toString();
    }
}
