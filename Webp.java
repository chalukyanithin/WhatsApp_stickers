package com.stickerstudio.app;
import android.graphics.*;import java.io.*;import java.util.*;
class Webp {
 static void le(ByteArrayOutputStream o,int n,int len){for(int i=0;i<len;i++)o.write(n>>>(8*i)&255);}
 static void put(ByteArrayOutputStream o,byte[] b){o.write(b,0,b.length);}
 static void tag(ByteArrayOutputStream o,String s){put(o,s.getBytes(java.nio.charset.StandardCharsets.US_ASCII));}
 static void chunk(ByteArrayOutputStream o,String s,byte[] b){tag(o,s);le(o,b.length,4);put(o,b);if(b.length%2!=0)o.write(0);}
 static byte[] encode(Bitmap b,int q){ByteArrayOutputStream o=new ByteArrayOutputStream();b.compress(Bitmap.CompressFormat.WEBP_LOSSY,q,o);return o.toByteArray();}
 static byte[] animation(List<Bitmap> frames,int quality,int ms){ByteArrayOutputStream body=new ByteArrayOutputStream(),h=new ByteArrayOutputStream();h.write(2);le(h,0,3);le(h,511,3);le(h,511,3);chunk(body,"VP8X",h.toByteArray());chunk(body,"ANIM",new byte[6]);for(Bitmap b:frames){byte[] w=encode(b,quality);ByteArrayOutputStream f=new ByteArrayOutputStream();le(f,0,3);le(f,0,3);le(f,511,3);le(f,511,3);le(f,ms,3);f.write(2);for(int i=12;i+8<=w.length;){String t=new String(w,i,4,java.nio.charset.StandardCharsets.US_ASCII);int n=(w[i+4]&255)|((w[i+5]&255)<<8)|((w[i+6]&255)<<16)|((w[i+7]&255)<<24);int end=i+8+n+(n&1);if(n<0||end>w.length)throw new IllegalArgumentException("Bad WebP frame");if(t.equals("VP8 ")||t.equals("VP8L")||t.equals("ALPH"))f.write(w,i,end-i);i=end;}chunk(body,"ANMF",f.toByteArray());}ByteArrayOutputStream out=new ByteArrayOutputStream();tag(out,"RIFF");le(out,body.size()+4,4);tag(out,"WEBP");put(out,body.toByteArray());return out.toByteArray();}
}
