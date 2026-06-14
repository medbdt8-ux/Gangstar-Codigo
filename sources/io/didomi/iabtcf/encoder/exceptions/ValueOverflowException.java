package io.didomi.iabtcf.encoder.exceptions;

import com.ironsource.C3411b4;
import io.didomi.iabtcf.decoder.utils.FieldDefs;
import io.didomi.iabtcf.decoder.utils.Optional;

/* JADX INFO: loaded from: classes9.dex */
public class ValueOverflowException extends RuntimeException {
    private static final long serialVersionUID = 8604885489107552868L;
    private final Optional<FieldDefs> field;
    private final Optional<Long> max;
    private final Optional<Long> value;

    public ValueOverflowException() {
        this.field = Optional.empty();
        this.max = Optional.empty();
        this.value = Optional.empty();
    }

    public Optional<FieldDefs> getField() {
        return this.field;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "ValueOverflowException [field=" + this.field + ", max=" + this.max + ", value=" + this.value + C3411b4.j.f36702e;
    }

    public ValueOverflowException(long j10, FieldDefs fieldDefs) {
        this.max = Optional.empty();
        this.value = Optional.of(Long.valueOf(j10));
        this.field = Optional.empty();
    }

    public ValueOverflowException(long j10, long j11, FieldDefs fieldDefs) {
        this.max = Optional.of(Long.valueOf(j11));
        this.value = Optional.of(Long.valueOf(j10));
        this.field = Optional.of(fieldDefs);
    }

    public ValueOverflowException(long j10, long j11) {
        this.max = Optional.empty();
        this.value = Optional.of(Long.valueOf(j10));
        this.field = Optional.empty();
    }
}
