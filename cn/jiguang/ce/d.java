package cn.jiguang.ce;

import java.util.UUID;

public final class d {
    public static final d a = new d(new UUID(0, 0));
    private final UUID b;

    public d() {
        this(null);
    }

    public d(UUID uuid) {
        this.b = uuid == null ? UUID.randomUUID() : uuid;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.b.compareTo(((d) obj).b) == 0;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return this.b.toString().replace("-", "");
    }
}