package defpackage;

import com.nokia.mid.ui.DirectGraphics;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: bounce_tales_es.jar:o.class */
public final class o extends k {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int[] f220a;
    private int[] b;
    private int[] c;
    private int[] d;
    private int[] e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private short[] f221a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f222a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f223b;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private int f224d;
    private int r;
    private int s;
    private int t;
    private int u;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f225a;
    private int v;
    private int w;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f226b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f227c;
    private int[] f;
    private int x;
    private static boolean a = false;
    private static int[] g = new int[2];

    public o(int i, int i2, int i3, int i4, int i5, int i6, int i7, int[] iArr, int i8, int i9) {
        if (!a) {
            a = true;
        }
        this.f220a = new int[i];
        this.b = new int[i];
        this.c = new int[i];
        this.d = new int[i];
        this.e = new int[i];
        this.f223b = new byte[i];
        if (i7 == 4) {
            this.f221a = new short[i];
            this.f222a = new byte[i];
            for (int i10 = 0; i10 < i; i10++) {
                this.f221a[i10] = 0;
            }
        }
        this.v = i;
        this.f224d = 0;
        this.r = i3;
        this.s = 0;
        this.t = 0;
        this.u = i6;
        this.f225a = -1;
        this.w = i7;
        this.f98c = (byte) 11;
        this.f = iArr;
        this.x = i8;
        this.f92b = (byte) i9;
    }

    public final void c(k kVar) {
        b(kVar);
        this.c.a = 65536;
        this.c.b = 0;
        this.c.c = 0;
        this.c.d = 0;
        this.c.e = 65536;
        this.c.f = 0;
        this.b.a(this.c);
        a();
    }

    public final void a(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        if (i + 1 + this.f225a > this.v) {
            i = (this.v - this.f225a) - 1;
        }
        for (int i8 = 0; i8 < i; i8++) {
            int i9 = (i8 * 360) / i;
            int i10 = i9 + 90 >= 360 ? (i9 + 90) - 360 : i9 + 90;
            this.f225a++;
            this.f220a[this.f225a] = i7 != 0 ? i6 + (n.f126a.nextInt() % i7) : i6;
            this.b[this.f225a] = i2;
            this.c[this.f225a] = i3;
            this.d[this.f225a] = i4 * n.f151b[i9];
            this.e[this.f225a] = i4 * n.f151b[i10];
            if (this.w == 3) {
                this.f223b[this.f225a] = (byte) (i8 % this.f.length);
            } else if (this.w == 4 && equals(n.f155a)) {
                byte bAbs = (byte) Math.abs(n.f126a.nextInt() % this.f.length);
                byte bAbs2 = bAbs;
                if (bAbs > 1) {
                    bAbs2 = (byte) Math.abs(n.f126a.nextInt() % this.f.length);
                }
                this.f223b[this.f225a] = bAbs2;
            } else {
                this.f223b[this.f225a] = (byte) Math.abs(n.f126a.nextInt() % this.f.length);
            }
        }
    }

    public final void a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if (i + 1 + this.f225a > this.v) {
            i = (this.v - this.f225a) - 1;
        }
        for (int i10 = 0; i10 < i; i10++) {
            int iNextInt = i6 + (n.f126a.nextInt() % ((i7 / 2) + 1));
            int i11 = iNextInt - (iNextInt >= 360 ? 360 : 0);
            int i12 = i11 + (i11 < 0 ? 360 : 0);
            int i13 = i12 + 90 >= 360 ? i12 - 270 : i12 + 90;
            int iNextInt2 = i5 != 0 ? i4 + (n.f126a.nextInt() % i5) : i4;
            this.f225a++;
            this.f220a[this.f225a] = i9 != 0 ? i8 + (n.f126a.nextInt() % i9) : i8;
            this.b[this.f225a] = i2;
            this.c[this.f225a] = i3;
            this.d[this.f225a] = iNextInt2 * n.f151b[i12];
            this.e[this.f225a] = iNextInt2 * n.f151b[i13];
            if (this.w == 0) {
                if (i12 >= 35 && i12 <= 90) {
                    this.f223b[this.f225a] = 2;
                } else if (i12 < 35) {
                    this.f223b[this.f225a] = 3;
                } else if (i12 > 325) {
                    this.f223b[this.f225a] = 1;
                } else {
                    this.f223b[this.f225a] = 0;
                }
            } else if (this.w != 7) {
                this.f223b[this.f225a] = (byte) Math.abs(n.f126a.nextInt() % this.f.length);
            } else if (i6 == 0 || i6 == 180) {
                this.f223b[this.f225a] = 0;
            } else {
                this.f223b[this.f225a] = 1;
            }
        }
    }

    public final void a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (11 + this.f225a > this.v) {
            i = (this.v - this.f225a) - 1;
        }
        for (int i11 = 0; i11 < i; i11++) {
            int iNextInt = 800 + (n.f126a.nextInt() % 200);
            this.f225a++;
            this.f220a[this.f225a] = 800 + (n.f126a.nextInt() % 200);
            this.b[this.f225a] = i2;
            this.c[this.f225a] = i3;
            int iNextInt2 = i6 + ((n.f126a.nextInt() % 30) << 10);
            int iNextInt3 = i7 + ((n.f126a.nextInt() % 30) << 10);
            this.d[this.f225a] = (iNextInt * iNextInt2) >> 8;
            this.e[this.f225a] = (iNextInt * iNextInt3) >> 8;
            this.f223b[this.f225a] = (byte) Math.abs(n.f126a.nextInt() % this.f.length);
        }
    }

    public final void b(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        int iNextInt;
        int iNextInt2;
        for (int i11 = 0; i11 < i; i11++) {
            do {
                iNextInt = n.f126a.nextInt() % ((i4 * 2) + 1);
                iNextInt2 = n.f126a.nextInt() % ((i4 * 2) + 1);
            } while ((iNextInt * iNextInt) + (iNextInt2 * iNextInt2) > i4 * i4);
            a(1, i2 + iNextInt, i3 + iNextInt2, 0, 0, 0, 0, i9, i10);
        }
    }

    public final void a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        for (int i12 = 0; i12 < i; i12++) {
            a(1, i2 + Math.abs(n.f126a.nextInt() % ((i4 - i2) + 1)), i3 + Math.abs(n.f126a.nextInt() % ((i5 - i3) + 1)), i6, i7, i8, i9, i10, i11);
        }
    }

    @Override // defpackage.k
    public final void a(Graphics graphics, DirectGraphics directGraphics, d dVar) {
        int iM46a = p.f241a * p.m46a();
        int i = 0;
        while (i < this.f225a + 1) {
            boolean z = false;
            int[] iArr = this.f220a;
            int i2 = i;
            iArr[i2] = iArr[i2] - iM46a;
            if (this.f220a[i] > 0) {
                if (this.u != 0) {
                    int[] iArr2 = this.d;
                    int i3 = i;
                    iArr2[i3] = iArr2[i3] - (((this.d[i] * this.u) * iM46a) >> 14);
                    int[] iArr3 = this.e;
                    int i4 = i;
                    iArr3[i4] = iArr3[i4] - (((this.e[i] * this.u) * iM46a) >> 14);
                }
                int[] iArr4 = this.d;
                int i5 = i;
                iArr4[i5] = iArr4[i5] + (this.f224d * iM46a);
                int[] iArr5 = this.e;
                int i6 = i;
                iArr5[i6] = iArr5[i6] + (this.r * iM46a);
                if (this.w == 1 && this.e[i] > this.f227c) {
                    this.e[i] = this.f227c;
                } else if (this.w == 4) {
                    short[] sArr = this.f221a;
                    int i7 = i;
                    sArr[i7] = (short) (sArr[i7] - iM46a);
                    if (this.f221a[i] <= 0) {
                        this.f221a[i] = (short) (Math.abs(n.f126a.nextInt() % 200) + 300);
                        this.f222a[i] = (byte) (Math.abs(n.f126a.nextInt()) & 3);
                    }
                    int i8 = iM46a / 2;
                    if (this.f222a[i] == 1) {
                        a(i8, this.d[i], this.e[i]);
                        this.d[i] = g[0];
                        this.e[i] = g[1];
                    } else if (this.f222a[i] == 2) {
                        a(359 - i8, this.d[i], this.e[i]);
                        this.d[i] = g[0];
                        this.e[i] = g[1];
                    }
                } else if (this.w == 5) {
                    a(iM46a / 5, this.d[i], this.e[i]);
                    this.d[i] = g[0];
                    this.e[i] = g[1];
                }
                int[] iArr6 = this.b;
                int i9 = i;
                iArr6[i9] = iArr6[i9] + (((this.d[i] + this.s) * iM46a) >> 4);
                int[] iArr7 = this.c;
                int i10 = i;
                iArr7[i10] = iArr7[i10] + (((this.e[i] + this.t) * iM46a) >> 4);
            } else {
                z = true;
            }
            if (this.w == 1 && this.c[i] >= this.f226b) {
                z = true;
            }
            if (!z) {
                int iM66b = p.m66b(this.f[this.f223b[i]]);
                int i11 = (this.f220a[i] * iM66b) / this.x;
                int i12 = i11;
                if (i11 > iM66b - 1) {
                    i12 = iM66b - 1;
                }
                dVar.a(this.b[i], this.c[i]);
                p.b(d.g >> 16, d.h >> 16, this.f[this.f223b[i]], (iM66b - 1) - i12);
            } else if (i == this.f225a) {
                this.f225a--;
            } else {
                this.f220a[i] = this.f220a[this.f225a];
                this.b[i] = this.b[this.f225a];
                this.c[i] = this.c[this.f225a];
                this.d[i] = this.d[this.f225a];
                this.e[i] = this.e[this.f225a];
                this.f225a--;
                i--;
            }
            i++;
        }
    }

    private static void a(int i, int i2, int i3) {
        short s = n.f151b[i % 360];
        short s2 = n.f151b[(i + 90) % 360];
        g[0] = ((i2 * s2) - (i3 * s)) / 360;
        g[1] = ((i2 * s) + (i3 * s2)) / 360;
    }
}
