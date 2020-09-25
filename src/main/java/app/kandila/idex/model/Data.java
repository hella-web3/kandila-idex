package app.kandila.idex.model;

import org.reactivestreams.Publisher;
import org.springframework.core.ResolvableType;
import org.springframework.core.codec.Decoder;
import org.springframework.util.MimeType;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

public class Data  {
    String m;

    String t;

    String o;

    String h;

    String l;

    String c;

    String Q;

    String v;

    String q;

    String P;

    String n;

    String a;

    String b;

    String u;

    public String getM() {
        return m;
    }

    public Data setM(String m) {
        this.m = m;
        return this;
    }

    public String getT() {
        return t;
    }

    public Data setT(String t) {
        this.t = t;
        return this;
    }

    public String getO() {
        return o;
    }

    public Data setO(String o) {
        this.o = o;
        return this;
    }

    public String getH() {
        return h;
    }

    public Data setH(String h) {
        this.h = h;
        return this;
    }

    public String getL() {
        return l;
    }

    public Data setL(String l) {
        this.l = l;
        return this;
    }

    public String getC() {
        return c;
    }

    public Data setC(String c) {
        this.c = c;
        return this;
    }

    public String getQ() {
        return Q;
    }

    public Data setQ(String q) {
        Q = q;
        return this;
    }

    public String getP() {
        return P;
    }

    public Data setP(String p) {
        P = p;
        return this;
    }

    public String getN() {
        return n;
    }

    public Data setN(String n) {
        this.n = n;
        return this;
    }

    public String getA() {
        return a;
    }

    public Data setA(String a) {
        this.a = a;
        return this;
    }

    public String getB() {
        return b;
    }

    public Data setB(String b) {
        this.b = b;
        return this;
    }

    public String getU() {
        return u;
    }

    public Data setU(String u) {
        this.u = u;
        return this;
    }

    public String getV() {
        return v;
    }

    public Data setV(String v) {
        this.v = v;
        return this;
    }

    @Override
    public String toString() {
        return "Data{" +
                "m='" + m + '\'' +
                ", t='" + t + '\'' +
                ", o='" + o + '\'' +
                ", h='" + h + '\'' +
                ", l='" + l + '\'' +
                ", c='" + c + '\'' +
                ", Q='" + Q + '\'' +
                ", v='" + v + '\'' +
                ", q='" + q + '\'' +
                ", P='" + P + '\'' +
                ", n='" + n + '\'' +
                ", a='" + a + '\'' +
                ", b='" + b + '\'' +
                ", u='" + u + '\'' +
                '}';
    }
}
