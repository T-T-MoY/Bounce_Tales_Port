package defpackage;

import com.nokia.mid.ui.DirectGraphics;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: bounce_tales_es.jar:s.class */
public final class s extends k {
    private short[] b;
    private short[] c;
    short[] a;
    private short[] d;

    public s() {
        this.f98c = (byte) 5;
    }

    @Override // defpackage.k
    public final int a(byte[] bArr, int i) {
        int iA = super.a(bArr, i);
        int iA2 = iA + 1;
        int i2 = bArr[iA] & 255;
        this.b = new short[i2];
        this.c = new short[i2];
        this.a = new short[i2];
        this.d = new short[i2];
        if (i2 > 0) {
            int i3 = iA2 + 1;
            int i4 = bArr[iA2] & 255;
            int i5 = i3 + 1;
            int i6 = bArr[i3] << 8;
            int i7 = i5 + 1;
            short s = (short) (i6 | (bArr[i5] & 255));
            int i8 = i7 + 1;
            int i9 = bArr[i7] << 8;
            int iA3 = i8 + 1;
            short s2 = (short) (i9 | (bArr[i8] & 255));
            if (i4 > 0) {
                iA3 = a(this.c, i2, s2, 1, bArr, a(this.b, i2, s, 1, bArr, iA3, i4), i4);
            } else {
                for (int i10 = 0; i10 < i2; i10++) {
                    this.b[i10] = s;
                    this.c[i10] = s2;
                }
            }
            iA2 = a(this.a, i2, 0, 1, bArr, iA3, 16);
            for (int i11 = 0; i11 < i2; i11++) {
                this.d[i11] = -1;
            }
        }
        return iA2;
    }

    public final void b() {
        for (int i = 0; i < this.a.length; i++) {
            short s = -1;
            short s2 = 0;
            switch (this.a[i]) {
                case 118:
                    s = 485;
                    s2 = 9999;
                    break;
                case 334:
                    s = 474;
                    s2 = 750;
                    break;
                case 342:
                    s = 480;
                    s2 = 9999;
                    break;
            }
            if (s > -1) {
                this.d[i] = s;
                this.a[i] = s2;
            }
        }
    }

    private static int a(int i) {
        switch (i) {
            case 474:
                return 150;
            case 480:
                return 150;
            case 485:
                return 150;
            default:
                return 0;
        }
    }

    @Override // defpackage.k
    /* JADX INFO: renamed from: a */
    public final void mo24a() {
        super.mo24a();
        for (int i = 0; i < this.a.length; i++) {
            int iM64a = (p.m64a((int) this.a[i], 0) << 16) / k.f103g.a;
            int iM64a2 = (p.m64a((int) this.a[i], 1) << 16) / k.f103g.a;
            int iM64a3 = (p.m64a((int) this.a[i], 2) << 16) / k.f103g.a;
            int iM64a4 = (p.m64a((int) this.a[i], 3) << 16) / k.f103g.a;
            int i2 = this.b[i] - iM64a3;
            int i3 = i2 + iM64a;
            int i4 = this.c[i] - (iM64a2 - iM64a4);
            int i5 = i4 + iM64a2;
            if (i2 < this.f89e) {
                this.f89e = i2;
            }
            if (i3 > this.g) {
                this.g = i3;
            }
            if (i4 < this.f90f) {
                this.f90f = i4;
            }
            if (i5 > this.f91h) {
                this.f91h = i5;
            }
        }
        this.f89e <<= 16;
        this.g <<= 16;
        this.f90f <<= 16;
        this.f91h <<= 16;
    }

    @Override // defpackage.k
    public final void d() {
        super.d();
        for (int i = 0; i < this.a.length; i++) {
            if (this.d[i] > -1) {
                int i2 = p.f241a;
                if (this.a[i] != 9999) {
                    short[] sArr = this.a;
                    int i3 = i;
                    sArr[i3] = (short) (sArr[i3] - i2);
                }
                if (this.a[i] > 0) {
                    continue;
                } else if (this.d[i] != 474) {
                    j();
                    return;
                } else if (this.a[i] < -1500) {
                    j();
                    return;
                }
            }
        }
    }

    @Override // defpackage.k
    public final void a(Graphics graphics, DirectGraphics directGraphics, d dVar) {
        int iA;
        int i;
        a(k.a);
        d.a(dVar, k.a, d.f41a);
        for (int i2 = 0; i2 < this.a.length; i2++) {
            d.f41a.a(this.b[i2] << 16, this.c[i2] << 16);
            int width = d.g >> 16;
            int height = d.h >> 16;
            if (this.d[i2] > -1) {
                int iAbs = 0;
                int i3 = this.a[i2] != 9999 ? this.a[i2] : n.f127a;
                if (this.a[i2] <= 0 && this.d[i2] == 474) {
                    i3 = 1;
                    iAbs = (((Math.abs((int) this.a[i2]) * 255) / 1500) & 255) << 24;
                }
                int i4 = d.g >> 16;
                int i5 = d.h >> 16;
                Graphics graphicsM53a = p.m53a();
                if (iAbs != 0) {
                    n.f181b.setColor(255);
                    n.f181b.fillRect(0, 0, n.f180b.getWidth(), n.f180b.getHeight());
                    width = n.f180b.getWidth() >> 1;
                    height = n.f180b.getHeight();
                    p.a(n.f181b);
                }
                int iM66b = p.m66b((int) this.d[i2]);
                if (this.a[i2] != 9999) {
                    switch (this.d[i2]) {
                        case 474:
                            i = 750;
                            break;
                        case 480:
                        case 485:
                            i = 9999;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                    iA = ((i - i3) / a((int) this.d[i2])) % iM66b;
                } else {
                    iA = (i3 / a((int) this.d[i2])) % iM66b;
                }
                if (iA > iM66b - 1) {
                    iA = iM66b - 1;
                }
                p.b(width, height, this.d[i2], iA);
                if (iAbs != 0) {
                    p.a(graphicsM53a);
                    n.f180b.getRGB(n.f182b, 0, n.f180b.getWidth(), 0, 0, n.f180b.getWidth(), n.f180b.getHeight());
                    int i6 = 0;
                    for (int i7 = 0; i7 < n.f180b.getHeight(); i7++) {
                        for (int i8 = 0; i8 < n.f180b.getWidth(); i8++) {
                            if (n.f182b[i6] == -16776961) {
                                n.f182b[i6] = 0;
                            } else {
                                int[] iArr = n.f182b;
                                int i9 = i6;
                                iArr[i9] = iArr[i9] - iAbs;
                            }
                            i6++;
                        }
                    }
                    p.m53a().drawRGB(n.f182b, 0, n.f180b.getWidth(), i4 - (n.f180b.getWidth() >> 1), i5 - n.f180b.getHeight(), n.f180b.getWidth(), n.f180b.getHeight(), true);
                }
            } else {
                p.a(width, height, this.a[i2]);
            }
        }
    }
}
