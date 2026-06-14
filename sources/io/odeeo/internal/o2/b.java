package io.odeeo.internal.o2;

import androidx.annotation.NonNull;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public enum b {
    NO_ERROR(0, "No error"),
    OPEN_FAILED(101, "Failed to open given input"),
    READ_FAILED(102, "Failed to read from given input"),
    NOT_GIF_FILE(103, "Data is not in GIF format"),
    NO_SCRN_DSCR(104, "No screen descriptor detected"),
    NO_IMAG_DSCR(105, "No image descriptor detected"),
    NO_COLOR_MAP(106, "Neither global nor local color map found"),
    WRONG_RECORD(ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, "Wrong record type detected"),
    DATA_TOO_BIG(108, "Number of pixels bigger than width * height"),
    NOT_ENOUGH_MEM(109, "Failed to allocate required memory"),
    CLOSE_FAILED(110, "Failed to close given input"),
    NOT_READABLE(111, "Given file was not opened for read"),
    IMAGE_DEFECT(112, "Image is defective, decoding aborted"),
    EOF_TOO_SOON(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, "Image EOF detected before image complete"),
    NO_FRAMES(1000, "No frames found, at least one frame required"),
    INVALID_SCR_DIMS(1001, "Invalid screen size, dimensions must be positive"),
    INVALID_IMG_DIMS(1002, "Invalid image size, dimensions must be positive"),
    IMG_NOT_CONFINED(1003, "Image size exceeds screen size"),
    REWIND_FAILED(1004, "Input source rewind failed, animation stopped"),
    INVALID_BYTE_BUFFER(1005, "Invalid and/or indirect byte buffer specified"),
    UNKNOWN(-1, "Unknown error");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f73615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f73616b;

    b(int i10, String str) {
        this.f73616b = i10;
        this.f73615a = str;
    }

    public String b() {
        return String.format(Locale.ENGLISH, "GifError %d: %s", Integer.valueOf(this.f73616b), this.f73615a);
    }

    public int getErrorCode() {
        return this.f73616b;
    }

    public static b a(int i10) {
        for (b bVar : values()) {
            if (bVar.f73616b == i10) {
                return bVar;
            }
        }
        b bVar2 = UNKNOWN;
        bVar2.f73616b = i10;
        return bVar2;
    }
}
