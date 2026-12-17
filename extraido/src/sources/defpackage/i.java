package defpackage;

import com.nokia.mid.ui.DirectGraphics;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: bounce_tales_es.jar:i.class */
public final class i extends k {
    private int c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    short f70a;
    private short d;
    short b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    short f71c;
    private short e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f72a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int[] f73a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int[] f74b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f75b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private byte[] f76c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private int[] f77c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private int[] f78d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte f79a;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private byte f80d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private byte f81e;
    private byte f;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private int f82d;
    private int r;
    private int t;
    private int u;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    int f83b;
    private byte g;
    int a = 0;
    private int s = 0;

    public i() {
        this.f98c = (byte) 6;
    }

    @Override // defpackage.k
    public final int a(byte[] bArr, int i) {
        int iA = super.a(bArr, i);
        int i2 = iA + 1;
        int i3 = i2 + 1;
        this.f70a = (short) ((bArr[iA] << 8) | (bArr[i2] & 255));
        int i4 = i3 + 1;
        int i5 = bArr[i3] << 8;
        int i6 = i4 + 1;
        this.d = (short) (i5 | (bArr[i4] & 255));
        int i7 = i6 + 1;
        int i8 = bArr[i6] << 8;
        int i9 = i7 + 1;
        this.b = (short) (i8 | (bArr[i7] & 255));
        int i10 = i9 + 1;
        int i11 = bArr[i9] << 8;
        int i12 = i10 + 1;
        this.f71c = (short) (i11 | (bArr[i10] & 255));
        int i13 = i12 + 1;
        this.f79a = bArr[i12];
        int i14 = i13 + 1;
        this.f80d = bArr[i13];
        int i15 = i14 + 1;
        this.f81e = bArr[i14];
        this.f = bArr[i15];
        int i16 = i15 + 1 + 1;
        int i17 = i16 + 1;
        int i18 = 1140850688 | ((bArr[i16] & 255) << 16);
        int i19 = i17 + 1;
        int i20 = i18 | ((bArr[i17] & 255) << 8);
        int i21 = i19 + 1;
        int i22 = bArr[i19] & 255;
        this.f82d = i20 | i22;
        if (i22 == 16) {
            this.g = (byte) 1;
        } else {
            this.g = (byte) 0;
        }
        if (this.f82d != 1140850688) {
            this.f82d = 1141969390;
        }
        this.e = (short) (this.b - this.f70a);
        if (this.f82d != 1140850688 && this.g == 0) {
            int i23 = (this.e * 50) / 100;
            this.f72a = new byte[i23];
            this.r = i23 << 12;
            this.u = 0;
            this.a = i23 + 2;
            for (int i24 = 0; i24 < i23; i24++) {
                this.f72a[i24] = 0;
            }
            for (int i25 = 0; i25 < this.c; i25++) {
                this.f73a[i25] = 0;
            }
            int i26 = i23 / 20;
            this.c = (i26 << 1) + 2;
            this.f73a = new int[this.c];
            this.f74b = new int[this.c];
            this.f75b = new byte[this.c];
            this.f76c = new byte[this.c];
            this.f77c = new int[this.c];
            this.f78d = new int[this.c];
            for (int i27 = 2; i27 <= i26 - 2; i27++) {
                int length = (((this.f72a.length - 1) << 12) * i27) / i26;
                int iAbs = (((Math.abs(n.f126a.nextInt() % 2) + 24) << 12) << 1) / 9;
                a(iAbs, iAbs * 3, -1, ((Math.abs(n.f126a.nextInt() % 2) + 10) << 12) / 3, length, 1);
                int iAbs2 = (((Math.abs(n.f126a.nextInt() % 2) + 24) << 12) << 1) / 9;
                a(iAbs2, iAbs2 * 3, 1, ((Math.abs(n.f126a.nextInt() % 2) + 10) << 12) / 3, length, 1);
            }
        }
        return i21;
    }

    @Override // defpackage.k
    /* JADX INFO: renamed from: a */
    public final void mo24a() {
        this.f89e = this.f70a << 16;
        this.g = this.b << 16;
        this.f90f = (this.d << 16) - 1966080;
        this.f91h = (this.f71c << 16) + 1966080;
        this.f83b = this.f71c << 16;
    }

    public final void a(int i, float f, int i2, c cVar) {
        if (this.f82d != 1140850688) {
            this.t = 0;
            if (f > 230.0f) {
                f = 230.0f;
            } else if (f < (-230.0f)) {
                f = -230.0f;
            }
            int iAbs = (int) Math.abs(f);
            if (this.g == 0) {
                int length = (int) ((((long) ((this.f72a.length - 1) << 12)) * ((long) i)) / 65536);
                int i3 = ((iAbs * 100) << 12) / 1500;
                int i4 = i3 << 1;
                a(i3, i4, -1, 20480, length - (i2 << 2), 0);
                a(i3, i4, 1, 20480, length + (i2 << 2), 0);
            }
            cVar.j /= 3.0f;
            cVar.k /= 3.0f;
            if (this.g == 0) {
                a(k.a);
                int i5 = k.a.f + (this.f71c << 16);
                int i6 = (iAbs * 500) / 230;
                int i7 = (iAbs * 6) / 230;
                int i8 = (iAbs * 800) / 230;
                n.f156b.a(i7, n.f201a.c.c, i5, i6, i6 >> 2, 325, 30, i8, i8 / 6);
                n.f156b.a(i7, n.f201a.c.c, i5, i6, i6 >> 2, 35, 30, i8, i8 / 6);
            }
        }
    }

    public final void a(int i, int i2, c cVar) {
        int i3;
        int i4;
        this.t += p.f241a;
        if (n.f152a) {
            return;
        }
        float f = (i - this.f89e) / (this.g - this.f89e);
        float f2 = (i2 - this.f90f) / (this.f91h - this.f90f);
        if (this.f < this.f80d) {
            i3 = this.f + ((int) (f * (this.f80d - this.f)));
        } else {
            i3 = this.f80d + ((int) ((1.0f - f) * (this.f - this.f80d)));
        }
        if (this.f81e < this.f79a) {
            i4 = this.f81e + ((int) (f2 * (this.f79a - this.f81e)));
        } else {
            i4 = this.f79a + ((int) ((1.0f - f2) * (this.f81e - this.f79a)));
        }
        cVar.f13d += i3 << 5;
        cVar.f14e += i4 << 5;
        if (cVar.j > 0.0f) {
            cVar.j -= (p.f241a * cVar.j) / 400;
            if (cVar.j < 0.0f) {
                cVar.j = 0.0f;
            }
        } else if (cVar.j < 0.0f) {
            cVar.j -= (p.f241a * cVar.j) / 400;
            if (cVar.j > 0.0f) {
                cVar.j = 0.0f;
            }
        }
        if (cVar.k > 0.0f) {
            cVar.k -= (p.f241a * cVar.k) / 400;
            if (cVar.k < 0.0f) {
                cVar.k = 0.0f;
            }
        } else if (cVar.k < 0.0f) {
            cVar.k -= (p.f241a * cVar.k) / 400;
            if (cVar.k > 0.0f) {
                cVar.k = 0.0f;
            }
        }
        if (this.f82d != 1140850688) {
            float f3 = 1.0f / c.f4a[n.f201a.f34d];
            float f4 = p.f241a * 0.0014f;
            if (n.f201a.f10a > 0.0f) {
                n.f201a.f10a -= (n.f201a.f10a * f3) * f4;
                if (n.f201a.f10a < 0.0f) {
                    n.f201a.f10a = 0.0f;
                }
            } else {
                n.f201a.f10a -= (n.f201a.f10a * f3) * f4;
                if (n.f201a.f10a > 0.0f) {
                    n.f201a.f10a = 0.0f;
                }
            }
            if (n.f201a.f11b > 0.0f) {
                n.f201a.f11b -= (n.f201a.f11b * f3) * f4;
                if (n.f201a.f11b < 0.0f) {
                    n.f201a.f11b = 0.0f;
                }
            } else {
                n.f201a.f11b -= (n.f201a.f11b * f3) * f4;
                if (n.f201a.f11b > 0.0f) {
                    n.f201a.f11b = 0.0f;
                }
            }
        }
        if (this.t > 150 && this.f82d != 1140850688) {
            a(k.a);
            n.f157c.f226b = k.a.f + (this.f71c << 16);
            n.f157c.f227c = 60000;
            n.f157c.b(g.a[4] / 60, n.f201a.c.c, n.f201a.c.f, c.f3a[0] << 15, 0, 0, 0, 0, 4000, 666);
            this.t = 0;
        }
        if (this.f82d != 1140850688) {
            n.f201a.f92b = (byte) 8;
        }
        n.f152a = true;
    }

    private void a(int i, int i2, int i3, int i4, int i5, int i6) {
        for (int i7 = 0; i7 < this.c; i7++) {
            if (this.f73a[i7] == 0) {
                this.f73a[i7] = (i * 50) / 100;
                this.f74b[i7] = (i2 * 50) / 100;
                this.f75b[i7] = (byte) i3;
                this.f76c[i7] = (byte) i6;
                this.f77c[i7] = (i4 * 50) / 100;
                this.f78d[i7] = i5;
                return;
            }
        }
    }

    @Override // defpackage.k
    public final void a(Graphics graphics, DirectGraphics directGraphics, d dVar) {
        int i;
        int i2;
        int i3;
        int iM46a = p.f241a * p.m46a();
        if (this.f82d == 1140850688) {
            if (n.f195b) {
                return;
            }
            this.u += iM46a;
            if (this.u > 150) {
                a(k.a);
                int i4 = k.a.c + (this.f70a << 16);
                int i5 = k.a.c + (this.b << 16);
                int i6 = k.a.f + (this.d << 16);
                int i7 = k.a.f + (this.f71c << 16);
                int i8 = i4;
                int i9 = i5;
                int i10 = i6;
                int i11 = i7;
                int iAbs = Math.abs((int) this.f);
                if (Math.abs((int) this.f80d) > iAbs) {
                    iAbs = Math.abs((int) this.f80d);
                }
                int iAbs2 = Math.abs((int) this.f79a);
                if (Math.abs((int) this.f81e) > iAbs2) {
                    iAbs2 = Math.abs((int) this.f81e);
                }
                if (this.f + this.f80d > 0) {
                    i = iAbs << 7;
                    i2 = 90;
                    i9 = i4;
                } else if (this.f + this.f80d < 0) {
                    i = iAbs << 7;
                    i2 = 270;
                    i8 = i5;
                } else if (this.f79a + this.f81e > 0) {
                    i = iAbs2 << 7;
                    i2 = 0;
                    i11 = i6;
                } else {
                    i = iAbs2 << 7;
                    i2 = 180;
                    i10 = i7;
                }
                n.f171i.a(1, i8, i10, i9, i11, i, i / 8, i2, 0, 2000, 333);
                this.u = 0;
                return;
            }
            return;
        }
        if (!n.f195b) {
            this.u += iM46a;
            if (this.u > 150) {
                a(k.a);
                int i12 = k.a.c + (this.f70a << 16);
                int i13 = k.a.c + (this.b << 16);
                int i14 = k.a.f + (this.d << 16);
                n.f157c.f226b = k.a.f + (this.f71c << 16);
                n.f157c.f227c = 60000;
                n.f157c.a(1, i12, i14, i13, i14, 0, 0, 0, 0, 4000, 666);
                this.u = 0;
            }
        }
        if (!n.f195b && this.g == 0) {
            this.s += iM46a;
            for (int i15 = 0; i15 < this.f72a.length; i15++) {
                this.f72a[i15] = 0;
            }
            for (int i16 = 0; i16 < this.c; i16++) {
                if (this.f73a[i16] != 0) {
                    if (this.f76c[i16] != 1) {
                        int[] iArr = this.f73a;
                        int i17 = i16;
                        iArr[i17] = iArr[i17] - ((iM46a * 28) >> 3);
                        int[] iArr2 = this.f74b;
                        int i18 = i16;
                        iArr2[i18] = iArr2[i18] - ((iM46a * 12) >> 3);
                        int[] iArr3 = this.f77c;
                        int i19 = i16;
                        iArr3[i19] = iArr3[i19] - ((iM46a * 4) >> 3);
                    }
                    int[] iArr4 = this.f78d;
                    int i20 = i16;
                    iArr4[i20] = iArr4[i20] + (((this.f75b[i16] * this.f77c[i16]) * iM46a) >> 6);
                    if (this.f74b[i16] <= 0 || this.f77c[i16] <= 0) {
                        this.f73a[i16] = 0;
                    }
                    if (this.f73a[i16] <= 0) {
                        this.f73a[i16] = 0;
                    } else if (this.f78d[i16] < 0 || (this.f78d[i16] >> 12) >= (this.r >> 12)) {
                        byte[] bArr = this.f75b;
                        int i21 = i16;
                        bArr[i21] = (byte) (-bArr[i21]);
                        if (this.f78d[i16] < 0) {
                            this.f78d[i16] = 0;
                        } else if ((this.f78d[i16] >> 12) >= (this.r >> 12)) {
                            this.f78d[i16] = ((this.r >> 12) - 1) << 12;
                        }
                        if (this.f76c[i16] != 1) {
                            int[] iArr5 = this.f73a;
                            int i22 = i16;
                            iArr5[i22] = iArr5[i22] - ((28 * (iM46a << 1)) >> 3);
                            int[] iArr6 = this.f74b;
                            int i23 = i16;
                            iArr6[i23] = iArr6[i23] - ((12 * (iM46a << 1)) >> 3);
                            int[] iArr7 = this.f77c;
                            int i24 = i16;
                            iArr7[i24] = iArr7[i24] - ((4 * (iM46a << 1)) >> 3);
                        }
                    }
                    if (this.f73a[i16] > 0 && (i3 = this.f78d[i16] >> 12) >= 0 && i3 < this.f72a.length) {
                        byte[] bArr2 = this.f72a;
                        bArr2[i3] = (byte) (bArr2[i3] + (this.f73a[i16] >> 12));
                        int i25 = this.f74b[i16] >> 12;
                        int i26 = i25;
                        if (i25 == 0) {
                            i26 = 1;
                        }
                        int i27 = 180 / i26;
                        for (int i28 = 1; i28 < i26; i28++) {
                            int i29 = ((this.f73a[i16] * ((n.f151b[90 + (i27 * i28)] + 360) >> 1)) / 360) >> 12;
                            if (i3 - i28 >= 0) {
                                byte[] bArr3 = this.f72a;
                                int i30 = i3 - i28;
                                bArr3[i30] = (byte) (bArr3[i30] + i29);
                            }
                            if (i3 + i28 < this.f72a.length) {
                                byte[] bArr4 = this.f72a;
                                int i31 = i3 + i28;
                                bArr4[i31] = (byte) (bArr4[i31] + i29);
                            }
                        }
                    }
                }
            }
            for (int i32 = 0; i32 < this.f72a.length; i32++) {
                if (i32 > 0 && this.f72a[i32 - 1] < this.f72a[i32] && i32 < this.f72a.length - 1 && this.f72a[i32 + 1] < this.f72a[i32]) {
                    byte[] bArr5 = this.f72a;
                    int i33 = i32;
                    bArr5[i33] = (byte) (bArr5[i33] - 1);
                }
            }
        }
        a(k.a);
        d.a(dVar, k.a, d.f41a);
        d.f41a.a(this.f70a << 16, this.f71c << 16);
        int i34 = d.g >> 16;
        int i35 = d.h >> 16;
        d.f41a.a(this.b << 16, this.d << 16);
        int i36 = d.g >> 16;
        int i37 = d.h >> 16;
        int i38 = i36 - i34;
        if (this.g != 0) {
            int iM42c = n.m42c(this.f82d);
            int[] iArr8 = q.a;
            int[] iArr9 = q.b;
            iArr8[0] = i34;
            iArr9[0] = i35;
            iArr8[1] = i36;
            iArr9[1] = i35;
            iArr8[2] = i36;
            iArr9[2] = i37;
            iArr8[3] = i34;
            iArr9[3] = i37;
            directGraphics.fillPolygon(iArr8, 0, iArr9, 0, 4, iM42c);
            return;
        }
        int length = (((i38 << 8) << 10) / this.f72a.length) >> 8;
        int[] iArr10 = q.a;
        int[] iArr11 = q.b;
        iArr10[0] = i36;
        iArr11[0] = i37;
        iArr10[1] = i34;
        iArr11[1] = i37;
        int i39 = 2;
        int i40 = 2;
        while (i40 < this.f72a.length + 2) {
            if (i40 > 2) {
                byte b = this.f72a[i40 - 2];
                int i41 = 0;
                for (int i42 = i40 + 1; i42 < this.f72a.length + 2 && this.f72a[i42 - 2] == b; i42++) {
                    i41++;
                }
                i40 += i41;
            }
            if (i40 == this.f72a.length + 1) {
                iArr10[i39] = i36;
                iArr11[i39] = i35;
            } else {
                iArr10[i39] = (((i40 - 2) * length) >> 10) + i34;
                iArr11[i39] = (((-this.f72a[i40 - 2]) * length) >> 10) + i35;
            }
            i39++;
            i40++;
        }
        directGraphics.fillPolygon(iArr10, 0, iArr11, 0, i39, n.m42c(this.f82d));
    }
}
