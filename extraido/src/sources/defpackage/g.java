package defpackage;

import com.nokia.mid.ui.DirectGraphics;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: bounce_tales_es.jar:g.class */
public final class g extends k {
    public static int[] a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[][] f52a;
    private byte d;
    private byte e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private short f54a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f55a;
    private int b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static g[] f58a;
    private static k[] c = new k[2];

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static int f59c = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte f53a = 0;
    private byte f = 0;
    private byte g = -1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private k[] f56a = new k[2];

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private k[] f57b = new k[2];

    public g() {
        this.f98c = (byte) 3;
    }

    private boolean a(byte[] bArr) {
        k kVarM22a;
        switch (bArr[0]) {
            case 0:
                short s = n.a[k.m25a(bArr, 1)];
                if (n.a(13)) {
                    return true;
                }
                n.m33a((int) s);
                return true;
            case 1:
                k kVarM22a2 = a().m22a(k.m25a(bArr, 1));
                if (kVarM22a2 == null) {
                    return true;
                }
                ((s) kVarM22a2).b();
                return true;
            case 2:
                f58a[bArr[1]].a(1);
                return true;
            case 3:
                f58a[bArr[1]].a(0);
                return true;
            case 4:
                f58a[bArr[1]].a(2);
                return true;
            case 5:
                f58a[bArr[1]].a(3);
                return true;
            case 6:
                short sM25a = k.m25a(bArr, 3);
                if (sM25a >= 0) {
                    a(bArr, 3, (short) (sM25a - p.f241a));
                    return false;
                }
                bArr[3] = bArr[1];
                bArr[4] = bArr[2];
                return true;
            case 7:
                if (bArr[1] == 1) {
                    a(bArr[2], m5a(bArr, 3));
                }
                if (bArr[1] != 2) {
                    return true;
                }
                a[bArr[2]] = c(bArr, 3);
                return true;
            case 8:
                if (bArr[1] == 1) {
                    a(bArr[2], a(bArr[2]) + m5a(bArr, 3));
                }
                if (bArr[1] != 2) {
                    return true;
                }
                int[] iArr = a;
                byte b = bArr[2];
                iArr[b] = iArr[b] + c(bArr, 3);
                return true;
            case 9:
                if (bArr[1] == 1) {
                    a(bArr[2], a(bArr[2]) - m5a(bArr, 3));
                }
                if (bArr[1] != 2) {
                    return true;
                }
                int[] iArr2 = a;
                byte b2 = bArr[2];
                iArr2[b2] = iArr2[b2] - c(bArr, 3);
                return true;
            case 10:
                if (bArr[1] == 1) {
                    a(bArr[2], a(bArr[2]) * m5a(bArr, 3));
                }
                if (bArr[1] != 2) {
                    return true;
                }
                int[] iArr3 = a;
                byte b3 = bArr[2];
                iArr3[b3] = iArr3[b3] * c(bArr, 3);
                return true;
            case 11:
                if (bArr[1] == 1) {
                    a(bArr[2], a(bArr[2]) / m5a(bArr, 3));
                }
                if (bArr[1] != 2) {
                    return true;
                }
                int[] iArr4 = a;
                byte b4 = bArr[2];
                iArr4[b4] = iArr4[b4] / c(bArr, 3);
                return true;
            case 12:
                if (bArr[1] == 2) {
                    if (a[bArr[2]] == c(bArr, 3)) {
                        return true;
                    }
                } else if (bArr[1] == 1 && a(bArr[2]) == m5a(bArr, 3)) {
                    return true;
                }
                this.g = (byte) (bArr[f59c] - 2);
                return true;
            case 13:
                if (bArr[1] == 2) {
                    if (a[bArr[2]] != c(bArr, 3)) {
                        return true;
                    }
                } else if (bArr[1] == 1 && a(bArr[2]) != m5a(bArr, 3)) {
                    return true;
                }
                this.g = (byte) (bArr[f59c] - 2);
                return true;
            case 14:
                if (bArr[1] == 2) {
                    if (a[bArr[2]] < c(bArr, 3)) {
                        return true;
                    }
                } else if (bArr[1] == 1 && a(bArr[2]) < m5a(bArr, 3)) {
                    return true;
                }
                this.g = (byte) (bArr[f59c] - 2);
                return true;
            case 15:
                if (bArr[1] == 2) {
                    if (a[bArr[2]] > c(bArr, 3)) {
                        return true;
                    }
                } else if (bArr[1] == 1 && a(bArr[2]) > m5a(bArr, 3)) {
                    return true;
                }
                this.g = (byte) (bArr[f59c] - 2);
                return true;
            case 16:
                k kVarM22a3 = a().m22a(k.m25a(bArr, 1));
                if (kVarM22a3 == null) {
                    return true;
                }
                int iB = k.b(bArr, 15);
                int i = p.f241a;
                if (iB - i <= 0) {
                    bArr[15] = bArr[11];
                    bArr[16] = bArr[12];
                    bArr[17] = bArr[13];
                    bArr[18] = bArr[14];
                    i = iB;
                }
                kVarM22a3.c.c += k.b(bArr, 3) * i;
                kVarM22a3.c.f += k.b(bArr, 7) * i;
                kVarM22a3.h();
                kVarM22a3.i();
                int i2 = iB - i;
                if (i2 <= 0) {
                    return true;
                }
                b(bArr, 15, i2);
                return false;
            case 17:
                k kVarM22a4 = a().m22a(k.m25a(bArr, 1));
                if (kVarM22a4 == null) {
                    return true;
                }
                int iB2 = k.b(bArr, 11);
                int iB3 = k.b(bArr, 7);
                int i3 = p.f241a;
                if (iB2 == iB3) {
                    b(bArr, 15, kVarM22a4.c.a);
                    b(bArr, 19, kVarM22a4.c.b);
                    b(bArr, 23, kVarM22a4.c.d);
                    b(bArr, 27, kVarM22a4.c.e);
                }
                if (iB2 - i3 <= 0) {
                    bArr[11] = bArr[7];
                    bArr[12] = bArr[8];
                    bArr[13] = bArr[9];
                    bArr[14] = bArr[10];
                    iB2 = 0;
                }
                d.f41a.a(((((long) k.b(bArr, 3)) * ((long) (iB3 - iB2))) / ((long) iB3)) / 65536.0f);
                d.f41a.c = 0;
                d.f41a.f = 0;
                kVarM22a4.c.a = k.b(bArr, 15);
                kVarM22a4.c.b = k.b(bArr, 19);
                kVarM22a4.c.d = k.b(bArr, 23);
                kVarM22a4.c.e = k.b(bArr, 27);
                kVarM22a4.c.b(d.f41a);
                kVarM22a4.h();
                kVarM22a4.i();
                int i4 = iB2 - i3;
                if (i4 <= 0) {
                    return true;
                }
                b(bArr, 11, i4);
                return false;
            case 18:
                k kVarM22a5 = a().m22a(k.m25a(bArr, 1));
                if (kVarM22a5 == null) {
                    return true;
                }
                short sM25a2 = k.m25a(bArr, 3);
                if (sM25a2 < 0) {
                    kVarM22a5.c.c = k.b(bArr, 5);
                    kVarM22a5.c.f = k.b(bArr, 9);
                } else {
                    k kVarM22a6 = a().m22a(sM25a2);
                    if (kVarM22a6 != null) {
                        kVarM22a6.a(k.a);
                        int i5 = k.a.c;
                        int i6 = k.a.f;
                        kVarM22a5.c.c = 0;
                        kVarM22a5.c.f = 0;
                        kVarM22a5.f95f = true;
                        kVarM22a5.a(k.a);
                        k.a.c(d.f41a);
                        d.f41a.a(i5, i6);
                        kVarM22a5.c.c = d.g;
                        kVarM22a5.c.f = d.h;
                    }
                }
                kVarM22a5.h();
                kVarM22a5.i();
                kVarM22a5.a(kVarM22a5.b);
                return true;
            case 19:
                short sM25a3 = k.m25a(bArr, 1);
                short sM25a4 = k.m25a(bArr, 3);
                k kVarA = a();
                k kVarM22a7 = k.f109b.m22a(sM25a3);
                if (kVarM22a7 == null || (kVarM22a = kVarA.m22a(sM25a4)) == null) {
                    return true;
                }
                kVarM22a7.b(kVarM22a);
                kVarM22a7.i();
                return true;
            case 20:
                k kVarM22a8 = a().m22a(k.m25a(bArr, 1));
                if (kVarM22a8 == null) {
                    return true;
                }
                kVarM22a8.i();
                kVarM22a8.b(k.f109b);
                return true;
            case 21:
                this.g = (byte) (bArr[1] - 2);
                return true;
            case 22:
                return true;
            case 23:
                if (this.e == 1) {
                    this.f53a = (byte) 0;
                    return false;
                }
                this.f53a = (byte) 1;
                return false;
            case 24:
                return !a(this.f57b, this.b, a().m22a(k.m25a(bArr, 1)));
            case 25:
                n.f205h = this.b.c;
                n.f206i = this.b.f;
                return true;
            case 26:
                k kVarM22a9 = a().m22a(k.m25a(bArr, 1));
                if (kVarM22a9.f98c != 4) {
                    return true;
                }
                c cVar = (c) kVarM22a9;
                cVar.f15f += k.m25a(bArr, 3);
                cVar.f16g += k.m25a(bArr, 5);
                return true;
            case 27:
                k kVarM22a10 = a().m22a(k.m25a(bArr, 1));
                if (kVarM22a10.f98c != 4) {
                    return true;
                }
                c cVar2 = (c) kVarM22a10;
                cVar2.f13d += k.m25a(bArr, 3);
                cVar2.f14e += k.m25a(bArr, 5);
                return true;
            case 28:
                k kVarM22a11 = a().m22a(k.m25a(bArr, 1));
                if (kVarM22a11.f98c != 4) {
                    return true;
                }
                c cVar3 = (c) kVarM22a11;
                cVar3.f10a += k.m25a(bArr, 3);
                cVar3.f11b += k.m25a(bArr, 5);
                return true;
            case 29:
                k kVarM22a12 = a().m22a(k.m25a(bArr, 1));
                if (kVarM22a12 == null) {
                    return true;
                }
                int iB4 = k.b(bArr, 3);
                int iB5 = k.b(bArr, 7);
                if ((iB4 & 1) > 0) {
                    kVarM22a12.m &= -32;
                    kVarM22a12.m |= iB5 & 31;
                    kVarM22a12.f92b = (byte) ((kVarM22a12.m & 31) - 16);
                }
                if ((iB4 & 32) > 0) {
                    kVarM22a12.m &= -33;
                    kVarM22a12.m |= iB5 & 32;
                }
                if ((iB4 & 128) > 0) {
                    kVarM22a12.m &= -129;
                    kVarM22a12.m |= iB5 & 128;
                    if (kVarM22a12.a() == 5) {
                        s sVar = (s) kVarM22a12;
                        if (sVar.a[0] == 358) {
                            sVar.a(k.a);
                            n.f162h.a(24, k.a.c + sVar.f89e + 3932160, k.a.f + sVar.f90f + 3932160, k.a.c + (sVar.g - 3932160), k.a.f + (sVar.f91h - 3932160), 840, 0, 0, 360, 2040, 510);
                        }
                    }
                }
                if ((iB4 & 256) <= 0) {
                    return true;
                }
                kVarM22a12.m &= -257;
                kVarM22a12.m |= iB5 & 256;
                return true;
            case 30:
                k.f106a = a().m22a(k.m25a(bArr, 1));
                return true;
            case 31:
                n.f203c = bArr[1] == 1;
                k.p = k.m25a(bArr, 2);
                k.q = k.m25a(bArr, 4);
                return true;
            case 32:
                n.f203c = false;
                k.p = 90;
                k.q = 140;
                return true;
            default:
                return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.k
    public final int a(byte[] bArr, int i) {
        int iA = super.a(bArr, i);
        int i2 = iA + 1;
        int i3 = i2 + 1;
        this.f89e = (((bArr[iA] ? 1 : 0) << 8) | ((bArr[i2] ? 1 : 0) & 255)) << 16;
        int i4 = i3 + 1;
        int i5 = (bArr[i3] ? 1 : 0) << 8;
        int i6 = i4 + 1;
        this.f91h = (i5 | ((bArr[i4] ? 1 : 0) & 255)) << 16;
        int i7 = i6 + 1;
        int i8 = (bArr[i6] ? 1 : 0) << 8;
        int i9 = i7 + 1;
        this.g = (i8 | ((bArr[i7] ? 1 : 0) & 255)) << 16;
        int i10 = i9 + 1;
        int i11 = (bArr[i9] ? 1 : 0) << 8;
        int i12 = i10 + 1;
        this.f90f = (i11 | ((bArr[i10] ? 1 : 0) & 255)) << 16;
        int i13 = i12 + 1;
        this.f53a = bArr[i12] ? (byte) 1 : (byte) 0;
        if (this.f53a == 2) {
            this.g = (byte) 0;
        }
        int i14 = i13 + 1;
        this.d = bArr[i13] ? (byte) 1 : (byte) 0;
        int i15 = i14 + 1;
        this.e = bArr[i14] ? (byte) 1 : (byte) 0;
        this.f54a = a(bArr, i15);
        int i16 = i15 + 2;
        int i17 = i16 + 1;
        this.f = bArr[i16] ? (byte) 1 : (byte) 0;
        this.f52a = new byte[this.f][];
        for (int i18 = 0; i18 < this.f; i18++) {
            int i19 = i17;
            i17++;
            int i20 = bArr[i19];
            this.f52a[i18] = new byte[i20];
            for (int i21 = 0; i21 < i20; i21++) {
                int i22 = i17;
                i17++;
                this.f52a[i18][i21] = bArr[i22] ? 1 : 0;
            }
        }
        this.m |= 128;
        return i17;
    }

    protected final void a(int i) {
        switch (this.f53a) {
            case 0:
                if (i == 2) {
                    this.f53a = (byte) 2;
                    this.g = (byte) 0;
                }
                if (i == 1) {
                    this.f53a = (byte) 1;
                }
                break;
            case 1:
                if (i == 0) {
                    this.f53a = (byte) 0;
                    b();
                }
                break;
            case 2:
                if (i == 1) {
                    this.f53a = (byte) 1;
                }
                if (i == 3) {
                    this.f53a = (byte) 3;
                }
                break;
            case 3:
                if (i == 2) {
                    this.f53a = (byte) 2;
                }
                break;
        }
    }

    private final void b() {
        this.g = (byte) -1;
        for (int i = 0; i < this.f52a.length; i++) {
            byte[] bArr = this.f52a[i];
            switch (bArr[0]) {
                case 6:
                    bArr[3] = bArr[1];
                    bArr[4] = bArr[2];
                    break;
                case 16:
                    bArr[15] = bArr[11];
                    bArr[16] = bArr[12];
                    bArr[17] = bArr[13];
                    bArr[18] = bArr[14];
                    break;
                case 17:
                    bArr[11] = bArr[7];
                    bArr[12] = bArr[8];
                    bArr[13] = bArr[9];
                    bArr[14] = bArr[10];
                    break;
            }
        }
    }

    @Override // defpackage.k
    public final void a(Graphics graphics, DirectGraphics directGraphics, d dVar) {
    }

    public static void a(g[] gVarArr, c cVar) {
        int i = cVar.g - cVar.f89e;
        int i2 = cVar.f91h - cVar.f90f;
        int i3 = i < i2 ? i2 >> 1 : i >> 1;
        for (g gVar : gVarArr) {
            if (gVar.f53a != 1) {
                gVar.a(k.a);
                k.a.c(d.f41a);
                d.f41a.a(cVar.b.c, cVar.b.f);
                int i4 = d.g;
                int i5 = d.h;
                d.f41a.a(cVar.c.c, cVar.c.f);
                int i6 = d.g;
                int i7 = d.h;
                int i8 = gVar.f89e - i3;
                int i9 = gVar.f90f - i3;
                int i10 = gVar.g + i3;
                int i11 = gVar.f91h + i3;
                if ((k.a(i4, i5, i6, i7, i8, i9, i10, i11) | k.a(i6, i7, i8, i9, i10, i11)) && gVar.f55a < 2) {
                    gVar.f56a[gVar.f55a] = cVar;
                    gVar.f55a++;
                }
            }
        }
    }

    private static final boolean a(Object[] objArr, int i, Object obj) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                return true;
            }
        }
        return false;
    }

    public static void a(g[] gVarArr) {
        boolean z;
        f58a = gVarArr;
        for (g gVar : gVarArr) {
            if (gVar.d == 0) {
                for (int i = 0; i < gVar.f55a; i++) {
                    k kVar = gVar.f56a[i];
                    if (!a(gVar.f57b, gVar.b, kVar)) {
                        c[i] = kVar;
                    }
                }
            } else {
                for (int i2 = 0; i2 < gVar.b; i2++) {
                    k kVar2 = gVar.f57b[i2];
                    if (!a(gVar.f56a, gVar.f55a, kVar2)) {
                        c[i2] = kVar2;
                    }
                }
            }
            for (int i3 = 0; i3 < c.length; i3++) {
                if (c[i3] != null && (gVar.f54a <= -1 || c[i3].m21a() == gVar.f54a)) {
                    gVar.a(2);
                }
            }
            for (int i4 = 0; i4 < gVar.f56a.length; i4++) {
                gVar.f57b[i4] = gVar.f56a[i4];
                gVar.f56a[i4] = null;
                c[i4] = null;
            }
            gVar.b = gVar.f55a;
            gVar.f55a = 0;
        }
        for (g gVar2 : gVarArr) {
            do {
                if (gVar2.a(n.f199a) && gVar2.f53a == 2 && gVar2.a(gVar2.f52a[gVar2.g])) {
                    if (gVar2.g < -1) {
                        gVar2.g = (byte) -1;
                    }
                    gVar2.g = (byte) (gVar2.g + 1);
                    if (gVar2.g >= gVar2.f) {
                        if (gVar2.e == 1) {
                            gVar2.f53a = (byte) 0;
                            gVar2.b();
                        } else {
                            gVar2.f53a = (byte) 1;
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
            } while (z);
        }
    }

    private static final int c(byte[] bArr, int i) {
        byte b = bArr[3];
        int iB = 0;
        f59c = 4;
        switch (b) {
            case 2:
                f59c++;
                iB = a[bArr[4]];
                break;
            case 32:
                f59c += 4;
                iB = k.b(bArr, 4);
                break;
        }
        return iB;
    }

    private static float a(byte b) {
        return Float.intBitsToFloat(a[b]);
    }

    private static final void a(byte b, float f) {
        a[b] = Float.floatToIntBits(f);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static final float m5a(byte[] bArr, int i) {
        byte b = bArr[3];
        float fB = 0.0f;
        f59c = 4;
        switch (b) {
            case 1:
                f59c++;
                fB = a(bArr[4]);
                break;
            case 2:
                f59c++;
                fB = a[bArr[4]];
                break;
            case 16:
                f59c += 4;
                fB = Float.intBitsToFloat((int) (((((((0 | ((long) bArr[4])) << 8) | ((long) (bArr[4 + 1] & 255))) << 8) | ((long) (bArr[4 + 2] & 255))) << 8) | ((long) (bArr[4 + 3] & 255))));
                break;
            case 32:
                f59c += 4;
                fB = k.b(bArr, 4);
                break;
        }
        return fB;
    }

    private static void a(byte[] bArr, int i, int i2) {
        bArr[3] = (byte) (i2 >> 8);
        bArr[4] = (byte) i2;
    }

    private static void b(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >>> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }
}
