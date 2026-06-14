package io.didomi.iabtcf.decoder.utils;

/* JADX INFO: loaded from: classes9.dex */
public final class StringJoiner {
    private final String delimiter;
    private String emptyValue;
    private final String prefix;
    private final String suffix;
    private StringBuilder value;

    public StringJoiner(CharSequence charSequence) {
        this(charSequence, "", "");
    }

    private StringBuilder prepareBuilder() {
        StringBuilder sb2 = this.value;
        if (sb2 != null) {
            sb2.append(this.delimiter);
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.prefix);
            this.value = sb3;
        }
        return this.value;
    }

    public StringJoiner add(CharSequence charSequence) {
        prepareBuilder().append(charSequence);
        return this;
    }

    public int length() {
        StringBuilder sb2 = this.value;
        return sb2 != null ? sb2.length() + this.suffix.length() : this.emptyValue.length();
    }

    public StringJoiner merge(StringJoiner stringJoiner) {
        Objects.requireNonNull(stringJoiner);
        StringBuilder sb2 = stringJoiner.value;
        if (sb2 != null) {
            prepareBuilder().append((CharSequence) stringJoiner.value, stringJoiner.prefix.length(), sb2.length());
        }
        return this;
    }

    public StringJoiner setEmptyValue(CharSequence charSequence) {
        this.emptyValue = ((CharSequence) Objects.requireNonNull(charSequence, "The empty value must not be null")).toString();
        return this;
    }

    public String toString() {
        if (this.value == null) {
            return this.emptyValue;
        }
        if (this.suffix.equals("")) {
            return this.value.toString();
        }
        int length = this.value.length();
        StringBuilder sb2 = this.value;
        sb2.append(this.suffix);
        String string = sb2.toString();
        this.value.setLength(length);
        return string;
    }

    public StringJoiner(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        Objects.requireNonNull(charSequence2, "The prefix must not be null");
        Objects.requireNonNull(charSequence, "The delimiter must not be null");
        Objects.requireNonNull(charSequence3, "The suffix must not be null");
        String string = charSequence2.toString();
        this.prefix = string;
        this.delimiter = charSequence.toString();
        String string2 = charSequence3.toString();
        this.suffix = string2;
        this.emptyValue = string + string2;
    }
}
