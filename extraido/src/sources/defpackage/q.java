package defpackage;

import com.nokia.mid.ui.DirectGraphics;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: bounce_tales_es.jar:q.class */
public final class q extends k {
    public static int[] a;
    public static int[] b;
    private int[] e;
    private int[] f;
    public int[] c;
    public int[] d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private short[] f281a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f282a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int f283b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private int f284c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public short f285a;

    public q() {
        this.f98c = (byte) 2;
    }

    @Override // defpackage.k
    public final int a(byte[] bArr, int i) {
        int iA = super.a(bArr, i);
        int i2 = iA + 1;
        int i3 = i2 + 1;
        this.f282a = ((short) ((bArr[iA] << 8) | (bArr[i2] & 255))) + 1;
        int i4 = i3 + 1;
        int i5 = bArr[i3] << 8;
        int i6 = i4 + 1;
        this.f283b = (short) (i5 | (bArr[i4] & 255));
        int i7 = i6 + 1;
        int i8 = bArr[i6] & 255;
        int i9 = i7 + 1;
        int i10 = bArr[i7] & 255;
        int i11 = i9 + 1;
        int i12 = bArr[i9] & 255;
        int i13 = i11 + 1;
        this.f284c = (i8 << 24) | (i10 << 16) | (i12 << 8) | (bArr[i11] & 255);
        this.c = new int[this.f282a];
        this.d = new int[this.f282a];
        this.e = new int[this.f282a];
        this.f = new int[this.f282a];
        this.f281a = new short[this.f283b];
        int i14 = i13 + 1;
        byte b2 = bArr[i13];
        int i15 = i14 + 1;
        int iA2 = a(this.c, this.f282a - 1, (short) ((bArr[i14] << 8) | (bArr[i15] & 255)), bArr, i15 + 1, b2);
        int i16 = iA2 + 1;
        int iA3 = a(this.d, this.f282a - 1, (short) ((bArr[iA2] << 8) | (bArr[i16] & 255)), bArr, i16 + 1, b2);
        int iA4 = a(this.f281a, this.f283b, 0, 1, bArr, iA3 + 1, bArr[iA3]);
        this.c[this.f282a - 1] = this.c[0];
        this.d[this.f282a - 1] = this.d[0];
        int i17 = iA4 + 1;
        int i18 = i17 + 1;
        this.f285a = (short) ((bArr[iA4] << 8) | (bArr[i17] & 255));
        mo24a();
        return i18;
    }

    @Override // defpackage.k
    /* JADX INFO: renamed from: a */
    public final void mo24a() {
        super.mo24a();
        for (int i = 0; i < this.c.length; i++) {
            if (this.c[i] < this.f89e) {
                this.f89e = this.c[i];
            }
            if (this.c[i] > this.g) {
                this.g = this.c[i];
            }
        }
        for (int i2 = 0; i2 < this.d.length; i2++) {
            if (this.d[i2] < this.f90f) {
                this.f90f = this.d[i2];
            }
            if (this.d[i2] > this.f91h) {
                this.f91h = this.d[i2];
            }
        }
    }

    @Override // defpackage.k
    public final void a(Graphics graphics, DirectGraphics directGraphics, d dVar) {
        if (this.f96g) {
            a(k.a);
            int i = dVar.c;
            int i2 = dVar.f;
            dVar.c = 0;
            dVar.f = 0;
            d.a(dVar, k.a, d.f41a);
            dVar.c = i;
            dVar.f = i2;
            for (int i3 = 0; i3 < this.f282a; i3++) {
                d.f41a.a(this.c[i3], this.d[i3]);
                this.e[i3] = d.g >> 16;
                this.f[i3] = d.h >> 16;
            }
            this.f96g = false;
        }
        int i4 = p.f247b - 1;
        int i5 = p.f248c - 1;
        int i6 = dVar.c >> 16;
        int i7 = dVar.f >> 16;
        graphics.setColor(n.m42c(this.f284c));
        for (int i8 = 0; i8 < this.f283b; i8 += 3) {
            short s = this.f281a[i8];
            short s2 = this.f281a[i8 + 1];
            short s3 = this.f281a[i8 + 2];
            int i9 = this.e[s] + i6;
            int i10 = this.e[s2] + i6;
            int i11 = this.e[s3] + i6;
            int i12 = this.f[s] + i7;
            int i13 = this.f[s2] + i7;
            int i14 = this.f[s3] + i7;
            if ((i9 >= 0 || i10 >= 0 || i11 >= 0) && ((i12 >= 0 || i13 >= 0 || i14 >= 0) && ((i9 <= i4 || i10 <= i4 || i11 <= i4) && (i12 <= i5 || i13 <= i5 || i14 <= i5)))) {
                graphics.fillTriangle(i9, i12, i10, i13, i11, i14);
            }
        }
    }
}
