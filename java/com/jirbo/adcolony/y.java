package com.jirbo.adcolony;

class y extends ae {
    StringBuilder a = new StringBuilder();

    y() {
    }

    void a() {
        this.a.setLength(0);
        this.i = 0;
    }

    @Override
    void a(char c) {
        this.a.append(c);
    }

    public String toString() {
        return this.a.toString();
    }

    public static void a(String[] strArr) {
        y yVar = new y();
        yVar.b("A king who was mad at the time");
        yVar.b("Declared limerick writing a crime");
        yVar.i += 2;
        yVar.b("So late in the night");
        yVar.b("All the poets would write");
        yVar.i -= 2;
        yVar.b("Verses without any rhyme or meter");
        yVar.d();
        yVar.i += 4;
        yVar.b("David\nGerrold");
        yVar.i += 2;
        yVar.b(4.0d);
        yVar.i += 2;
        yVar.b(0.0d);
        yVar.i += 2;
        yVar.b(-100023.0d);
        yVar.i += 2;
        yVar.c(-6L);
        yVar.i += 2;
        yVar.c(0L);
        yVar.i += 2;
        yVar.c(234L);
        yVar.i += 2;
        yVar.c(Long.MIN_VALUE);
        yVar.i += 2;
        yVar.b(true);
        yVar.i += 2;
        yVar.b(false);
        yVar.i += 2;
        System.out.println(yVar);
    }
}
