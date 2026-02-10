package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: Access modifiers changed from: package-private */
public final class Projection {
    public static final int DRAW_MODE_TRIANGLES = 0;
    public static final int DRAW_MODE_TRIANGLES_FAN = 2;
    public static final int DRAW_MODE_TRIANGLES_STRIP = 1;
    public static final int POSITION_COORDS_PER_VERTEX = 3;
    public static final int TEXTURE_COORDS_PER_VERTEX = 2;
    public final Mesh leftMesh;
    public final Mesh rightMesh;
    public final boolean singleMesh;
    public final int stereoMode;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public @interface DrawMode {
    }

    public static Projection createEquirectangular(int stereoMode) {
        return createEquirectangular(50.0f, 36, 72, 180.0f, 360.0f, stereoMode);
    }

    public static Projection createEquirectangular(float radius, int latitudes, int longitudes, float verticalFovDegrees, float horizontalFovDegrees, int stereoMode) {
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        float[] fArr;
        int i5 = latitudes;
        int i6 = longitudes;
        Assertions.checkArgument(radius > 0.0f);
        Assertions.checkArgument(i5 >= 1);
        Assertions.checkArgument(i6 >= 1);
        Assertions.checkArgument(verticalFovDegrees > 0.0f && verticalFovDegrees <= 180.0f);
        Assertions.checkArgument(horizontalFovDegrees > 0.0f && horizontalFovDegrees <= 360.0f);
        float radians = (float) Math.toRadians(verticalFovDegrees);
        float radians2 = (float) Math.toRadians(horizontalFovDegrees);
        float f2 = radians / i5;
        float f3 = radians2 / i6;
        int i7 = i6 + 1;
        int i8 = ((i7 * 2) + 2) * i5;
        float[] fArr2 = new float[i8 * 3];
        float[] fArr3 = new float[i8 * 2];
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < i5) {
            float f4 = radians / 2.0f;
            float f5 = (i9 * f2) - f4;
            int i12 = i9 + 1;
            float f6 = (i12 * f2) - f4;
            int i13 = 0;
            while (i13 < i7) {
                float f7 = f5;
                int i14 = i12;
                int i15 = 0;
                while (i15 < 2) {
                    if (i15 == 0) {
                        f = f7;
                        i = i7;
                    } else {
                        i = i7;
                        f = f6;
                    }
                    float f8 = i13 * f3;
                    float f9 = f3;
                    int i16 = i10 + 1;
                    int i17 = i13;
                    double d = radius;
                    float f10 = f2;
                    int i18 = i15;
                    double d2 = (f8 + 3.1415927f) - (radians2 / 2.0f);
                    double d3 = f;
                    float[] fArr4 = fArr3;
                    float f11 = f6;
                    fArr2[i10] = -((float) (Math.sin(d2) * d * Math.cos(d3)));
                    int i19 = i16 + 1;
                    int i20 = i9;
                    fArr2[i16] = (float) (d * Math.sin(d3));
                    int i21 = i19 + 1;
                    fArr2[i19] = (float) (d * Math.cos(d2) * Math.cos(d3));
                    int i22 = i11 + 1;
                    fArr4[i11] = f8 / radians2;
                    int i23 = i22 + 1;
                    fArr4[i22] = ((i20 + i18) * f10) / radians;
                    if (i17 == 0 && i18 == 0) {
                        i2 = longitudes;
                        i3 = i17;
                        i4 = i18;
                    } else {
                        i2 = longitudes;
                        i3 = i17;
                        i4 = i18;
                        if (i3 != i2 || i4 != 1) {
                            fArr = fArr4;
                            i11 = i23;
                            i10 = i21;
                            i15 = i4 + 1;
                            i6 = i2;
                            i13 = i3;
                            fArr3 = fArr;
                            i9 = i20;
                            i7 = i;
                            f3 = f9;
                            f2 = f10;
                            f6 = f11;
                        }
                    }
                    System.arraycopy(fArr2, i21 - 3, fArr2, i21, 3);
                    i21 += 3;
                    fArr = fArr4;
                    System.arraycopy(fArr, i23 - 2, fArr, i23, 2);
                    i23 += 2;
                    i11 = i23;
                    i10 = i21;
                    i15 = i4 + 1;
                    i6 = i2;
                    i13 = i3;
                    fArr3 = fArr;
                    i9 = i20;
                    i7 = i;
                    f3 = f9;
                    f2 = f10;
                    f6 = f11;
                }
                float f12 = f2;
                int i24 = i13;
                int i25 = i6;
                int i26 = i24 + 1;
                f5 = f7;
                i12 = i14;
                i7 = i7;
                f3 = f3;
                f2 = f12;
                f6 = f6;
                i6 = i25;
                i13 = i26;
            }
            i5 = latitudes;
            i9 = i12;
        }
        return new Projection(new Mesh(new SubMesh(0, fArr2, fArr3, 1)), stereoMode);
    }

    public Projection(Mesh mesh, int stereoMode) {
        this(mesh, mesh, stereoMode);
    }

    public Projection(Mesh leftMesh, Mesh rightMesh, int stereoMode) {
        this.leftMesh = leftMesh;
        this.rightMesh = rightMesh;
        this.stereoMode = stereoMode;
        this.singleMesh = leftMesh == rightMesh;
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class SubMesh {
        public static final int VIDEO_TEXTURE_ID = 0;
        public final int mode;
        public final float[] textureCoords;
        public final int textureId;
        public final float[] vertices;

        public SubMesh(int textureId, float[] vertices, float[] textureCoords, int mode) {
            this.textureId = textureId;
            Assertions.checkArgument(((long) vertices.length) * 2 == ((long) textureCoords.length) * 3);
            this.vertices = vertices;
            this.textureCoords = textureCoords;
            this.mode = mode;
        }

        public int getVertexCount() {
            return this.vertices.length / 3;
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class Mesh {
        private final SubMesh[] subMeshes;

        public Mesh(SubMesh... subMeshes) {
            this.subMeshes = subMeshes;
        }

        public int getSubMeshCount() {
            return this.subMeshes.length;
        }

        public SubMesh getSubMesh(int index) {
            return this.subMeshes[index];
        }
    }
}