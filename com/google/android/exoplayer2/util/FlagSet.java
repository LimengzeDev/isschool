package com.google.android.exoplayer2.util;

import android.util.SparseBooleanArray;

public final class FlagSet {
    private final SparseBooleanArray flags;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class Builder {
        private boolean buildCalled;
        private final SparseBooleanArray flags = new SparseBooleanArray();

        public Builder add(int flag) {
            Assertions.checkState(!this.buildCalled);
            this.flags.append(flag, true);
            return this;
        }

        public Builder addIf(int flag, boolean condition) {
            return condition ? add(flag) : this;
        }

        public Builder addAll(int... flags) {
            for (int i : flags) {
                add(i);
            }
            return this;
        }

        public Builder addAll(FlagSet flags) {
            for (int i = 0; i < flags.size(); i++) {
                add(flags.get(i));
            }
            return this;
        }

        public Builder remove(int flag) {
            Assertions.checkState(!this.buildCalled);
            this.flags.delete(flag);
            return this;
        }

        public Builder removeIf(int flag, boolean condition) {
            return condition ? remove(flag) : this;
        }

        public Builder removeAll(int... flags) {
            for (int i : flags) {
                remove(i);
            }
            return this;
        }

        public FlagSet build() {
            Assertions.checkState(!this.buildCalled);
            this.buildCalled = true;
            return new FlagSet(this.flags);
        }
    }

    private FlagSet(SparseBooleanArray flags) {
        this.flags = flags;
    }

    public boolean contains(int flag) {
        return this.flags.get(flag);
    }

    public boolean containsAny(int... flags) {
        for (int i : flags) {
            if (contains(i)) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return this.flags.size();
    }

    public int get(int index) {
        Assertions.checkIndex(index, 0, size());
        return this.flags.keyAt(index);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof FlagSet) {
            FlagSet flagSet = (FlagSet) o;
            if (Util.SDK_INT < 24) {
                if (size() != flagSet.size()) {
                    return false;
                }
                for (int i = 0; i < size(); i++) {
                    if (get(i) != flagSet.get(i)) {
                        return false;
                    }
                }
                return true;
            }
            return this.flags.equals(flagSet.flags);
        }
        return false;
    }

    public int hashCode() {
        if (Util.SDK_INT < 24) {
            int size = size();
            for (int i = 0; i < size(); i++) {
                size = (size * 31) + get(i);
            }
            return size;
        }
        return this.flags.hashCode();
    }
}