package defpackage;

import com.nokia.mid.ui.DirectGraphics;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: bounce_tales_es.jar:m.class */
public final class m extends k {
    byte a;
    private int c;
    private int d;
    private int r;
    private int s;
    private int t;
    private int u;
    private byte e;
    private boolean b;
    private int v;
    private int w;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    int f114a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    int f115b;
    private byte f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    boolean f116a;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    byte f117d;
    private static int x = 2000;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static int[] f118a = {6000, 4000, 4000, 10000};

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static int[] f119b = {100, 50, 80, 150};

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static int[] f120c = {50, 100, 100, 150};

    public m() {
        this.f98c = (byte) 10;
    }

    @Override // defpackage.k
    public final int a(byte[] bArr, int i) {
        int iA = super.a(bArr, i);
        int i2 = iA + 1;
        int i3 = i2 + 1;
        this.c = (((bArr[iA] << 8) | (bArr[i2] & 255)) << 16) + this.c.c;
        int i4 = i3 + 1;
        int i5 = bArr[i3] << 8;
        int i6 = i4 + 1;
        this.d = ((i5 | (bArr[i4] & 255)) << 16) + this.c.f;
        int i7 = i6 + 1;
        int i8 = bArr[i6] << 8;
        int i9 = i7 + 1;
        this.r = ((i8 | (bArr[i7] & 255)) << 16) + this.c.c;
        int i10 = i9 + 1;
        int i11 = bArr[i9] << 8;
        int i12 = i10 + 1;
        this.s = ((i11 | (bArr[i10] & 255)) << 16) + this.c.f;
        int i13 = i12 + 1;
        this.a = bArr[i12];
        this.e = (byte) 0;
        this.v = 0;
        this.f114a = 0;
        this.b = false;
        if (this.c < this.r) {
            this.b = true;
        }
        this.f117d = (byte) 1;
        this.w = 2000;
        this.f = (byte) 1;
        this.f115b = 800;
        this.f116a = false;
        if (this.a == 3) {
            this.v = x;
            this.t = this.c.c;
            this.u = this.c.f;
            this.c = this.t;
            this.d = this.u;
            this.r = this.t;
            this.s = this.u;
        }
        return i13;
    }

    @Override // defpackage.k
    /* JADX INFO: renamed from: a */
    public final void mo24a() {
        this.f89e = (-f120c[this.a]) << 15;
        this.g = f120c[this.a] << 15;
        this.f90f = 0;
        this.f91h = f119b[this.a] << 16;
    }

    public final void b() {
        a(k.a);
        int i = k.a.c;
        int i2 = n.f201a.c.c;
        if (this.v > 0 || this.f117d != 0 || this.f != 1) {
            if (this.f117d == 1) {
                if (i < i2) {
                    n.f201a.f15f += 100.0f;
                } else {
                    n.f201a.f15f -= 100.0f;
                }
                n.f201a.f10a = 0.0f;
                n.f201a.f11b = 0.0f;
                return;
            }
            return;
        }
        this.v = 500;
        if (i < i2) {
            n.f201a.f15f += 200.0f;
            n.f201a.f16g += 400.0f;
        } else {
            n.f201a.f15f -= 200.0f;
            n.f201a.f16g += 400.0f;
        }
        n.f201a.f10a = 0.0f;
        n.f201a.f11b = 0.0f;
    }

    public final void c() {
        if (n.f196f == 13 && g.a[8] == 5) {
        }
        switch (this.a) {
            case 0:
                if (this.v <= 0) {
                    a(k.a);
                    if (k.a.c < n.f201a.c.c) {
                        n.f201a.f15f += 500.0f;
                    } else {
                        n.f201a.f15f -= 500.0f;
                    }
                    n.f201a.f10a = 0.0f;
                    n.f201a.f11b = 0.0f;
                    this.v = 500;
                }
                break;
            case 1:
                if (n.f201a.f34d != 1) {
                    g.a[0] = 1;
                } else {
                    f();
                }
                break;
            case 2:
                if (this.v <= 0 && this.f117d == 0 && this.f == 0) {
                    this.f114a = 0;
                    this.f = (byte) 1;
                    this.f115b = 200;
                    break;
                }
                break;
            case 3:
                g.a[0] = 1;
                this.c.c = this.t;
                this.c.f = this.u;
                this.c = this.t;
                this.d = this.u;
                this.r = this.t;
                this.s = this.u;
                break;
        }
    }

    private void f() {
        a(k.a);
        int i = k.a.c;
        int i2 = k.a.f;
        n.f161g.a(10, i, i2 + (f119b[this.a] << 15), 370, 0, 920, 230);
        j();
        n.f153a.c.c = i;
        n.f153a.c.f = i2 + 1966080;
        n.f153a.b.a(this.c);
        n.f153a.k();
        n.f153a.b.c(n.f153a.d);
    }

    public final void e() {
        switch (this.a) {
            case 0:
                g();
                f();
                break;
            case 2:
                g();
                f();
                break;
        }
    }

    private static void g() {
        if (n.f201a.f11b < 0.0f) {
            n.f201a.f11b = (-n.f201a.f11b) * 0.5f;
            n.f201a.f10a *= 0.7f;
            return;
        }
        n.f201a.f10a = (-n.f201a.f10a) * 0.5f;
        n.f201a.f11b *= 0.7f;
    }

    @Override // defpackage.k
    public final void d() {
        int i;
        int i2;
        int i3;
        h();
        super.d();
        if (n.f196f == 13 && g.a[8] == 5) {
            return;
        }
        int i4 = p.f241a;
        int i5 = this.c.c;
        int i6 = this.c.f;
        if (this.v > 0) {
            this.v -= i4;
            if (this.v <= 0) {
                this.v = 0;
                if (this.a == 3) {
                    this.v = x;
                    this.r = this.c;
                    this.s = this.d;
                    int i7 = this.r - i5;
                    int i8 = this.s - i6;
                    float f = i7 >> 16;
                    float f2 = i8 >> 16;
                    int iSqrt = (int) (Math.sqrt((f * f) + (f2 * f2)) * 65536.0d);
                    int i9 = (x << 1) * f118a[this.a];
                    if (i9 > iSqrt) {
                        double d = ((double) i9) / ((double) iSqrt);
                        this.r += (int) (((double) i7) * (d - 1.0d));
                        this.s += (int) (((double) i8) * (d - 1.0d));
                    }
                    this.c = n.f201a.c.c;
                    this.d = n.f201a.c.f;
                }
            }
        }
        if (this.a == 3) {
            int i10 = this.r - i5;
            int i11 = this.s - i6;
            float f3 = i10 >> 16;
            float f4 = i11 >> 16;
            int iSqrt2 = (int) (Math.sqrt((f3 * f3) + (f4 * f4)) * 65536.0d);
            if (iSqrt2 != 0) {
                double d2 = ((double) (i4 * f118a[this.a])) / ((double) iSqrt2);
                i5 += (int) (((double) i10) * d2);
                i6 += (int) (((double) i11) * d2);
            }
        } else {
            if (this.a == 2) {
                if (this.w > 0) {
                    this.w -= i4;
                    if (this.w <= 0) {
                        if (this.f117d == 0) {
                            this.f117d = (byte) 1;
                            this.w = 2000;
                            this.f = (byte) 1;
                            this.f115b = 800;
                        } else {
                            this.f117d = (byte) 0;
                            this.w = 5000;
                            this.f = (byte) 2;
                            this.f115b = 800;
                            this.f116a = true;
                        }
                    }
                }
                if (this.f == 1) {
                    this.f114a += i4;
                    if (this.f114a >= this.f115b) {
                        if (this.f117d == 0) {
                            this.f = (byte) 2;
                            this.f115b = 200;
                        }
                        this.f114a = this.f115b;
                    }
                } else if (this.f == 2) {
                    this.f114a -= i4;
                    if (this.f114a <= 0) {
                        this.f = (byte) 0;
                        this.f114a = 0;
                        this.f116a = false;
                    }
                }
            }
            if (this.e == 0) {
                i = this.c;
                i2 = this.d;
                i3 = this.r;
            } else {
                i = this.r;
                i2 = this.s;
                i3 = this.c;
            }
            if (this.a == 0 && Math.abs(i5 - i) > 4587520 && Math.abs(i5 - i3) > 4587520) {
                a(k.a);
                int i12 = k.a.c;
                int i13 = n.f201a.c.c;
                if (Math.abs(i13 - i12) < 7864320 && ((i12 < i13 && i < i5) || (i12 > i13 && i > i5))) {
                    if (this.e == 0) {
                        i = this.r;
                        i2 = this.s;
                        this.e = (byte) 1;
                    } else {
                        i = this.c;
                        i2 = this.d;
                        this.e = (byte) 0;
                    }
                }
            }
            int i14 = i - i5;
            int i15 = i2 - i6;
            float f5 = i14 >> 16;
            float f6 = i15 >> 16;
            int iSqrt3 = (int) (Math.sqrt((f5 * f5) + (f6 * f6)) * 65536.0d);
            boolean z = false;
            boolean z2 = false;
            if (iSqrt3 != 0) {
                double d3 = ((double) (i4 * f118a[this.a])) / ((double) iSqrt3);
                int i16 = (int) (((double) i14) * d3);
                int i17 = (int) (((double) i15) * d3);
                i5 += i16;
                i6 += i17;
                if ((i16 >= 0 && i5 >= i) || (i16 <= 0 && i5 <= i)) {
                    i5 = i;
                    z = true;
                }
                if ((i17 >= 0 && i6 >= i2) || (i17 <= 0 && i6 <= i2)) {
                    i6 = i2;
                    z2 = true;
                }
            }
            if ((z && z2) || iSqrt3 == 0) {
                i5 = i;
                i6 = i2;
                if (this.e == 0) {
                    this.e = (byte) 1;
                } else {
                    this.e = (byte) 0;
                }
            }
        }
        if (this.a != 2 || (this.a == 2 && this.f117d == 0 && this.f == 0)) {
            this.b = true;
            if (this.c.c < i5) {
                this.b = false;
            }
            this.c.c = i5;
            this.c.f = i6;
            this.f93e = true;
            this.f95f = true;
        }
    }

    @Override // defpackage.k
    public final void a(Graphics graphics, DirectGraphics directGraphics, d dVar) {
        a(k.a);
        d.a(dVar, k.a, d.f41a);
        int i = d.f41a.c >> 16;
        int i2 = d.f41a.f >> 16;
        switch (this.a) {
            case 0:
                p.b(i, i2, 467, (n.f128b / 50) % 6);
                break;
            case 1:
                if (!this.b) {
                    p.a(i, i2, -44);
                } else {
                    p.a(i, i2, -43);
                }
                break;
            case 2:
                if (this.f != 0) {
                    int clipX = graphics.getClipX();
                    int clipY = graphics.getClipY();
                    int clipWidth = graphics.getClipWidth();
                    int clipHeight = graphics.getClipHeight();
                    int i3 = i2 - clipY;
                    int i4 = i3;
                    if (i3 > clipHeight) {
                        i4 = clipHeight;
                    }
                    graphics.setClip(clipX, clipY, clipWidth, i4);
                    int i5 = (this.f114a * 61) / this.f115b;
                    if (this.b) {
                        p.a(i, (i2 + 61) - i5, 189);
                    } else {
                        p.a(i, (i2 + 61) - i5, 194);
                    }
                    graphics.setClip(clipX, clipY, clipWidth, clipHeight);
                }
                p.b(i, i2, 504, this.f == 0 ? (n.f127a / 150) % 4 : 0);
                break;
            case 3:
                p.a(i, i2, -30);
                break;
        }
    }
}
