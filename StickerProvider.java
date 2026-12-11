package com.stickerstudio.app;
import android.content.*;import android.content.res.AssetFileDescriptor;import android.database.*;import android.net.Uri;import android.os.*;import java.io.*;import java.util.*;
public class StickerProvider extends ContentProvider {
 public static final String AUTH="com.stickerstudio.app.stickers";
 static File dir(Context c,String p){File d=new File(c.getFilesDir(),p);d.mkdirs();return d;}
 static File[] files(Context c,String p){File[] f=dir(c,p).listFiles((d,n)->n.endsWith(".webp"));if(f==null)return new File[0];Arrays.sort(f);return f;}
 static boolean valid(String p){return p.equals("static")||p.equals("animated");}
 public boolean onCreate(){return true;}
 public Cursor query(Uri u,String[] projection,String selection,String[] args,String sort){List<String> s=u.getPathSegments();if(s.isEmpty())return null;
 if(s.get(0).equals("metadata")){MatrixCursor m=new MatrixCursor(new String[]{"sticker_pack_identifier","sticker_pack_name","sticker_pack_publisher","sticker_pack_icon","android_play_store_link","ios_app_store_link","sticker_pack_publisher_email","sticker_pack_publisher_website","sticker_pack_privacy_policy_website","sticker_pack_license_agreement_website","image_data_version","whatsapp_will_not_cache_stickers","animated_sticker_pack"});for(String p:new String[]{"static","animated"})if((s.size()==1||p.equals(s.get(1)))&&files(getContext(),p).length>=3)m.addRow(new Object[]{p,p.equals("static")?"My Stickers":"My Animated Stickers","Sticker Studio","tray.png","","","","","","",String.valueOf(dir(getContext(),p).lastModified()),1,p.equals("animated")?1:0});return m;}
 if(s.size()==2&&s.get(0).equals("stickers")&&valid(s.get(1))){MatrixCursor m=new MatrixCursor(new String[]{"sticker_file_name","sticker_emoji","sticker_accessibility_text"});for(File f:files(getContext(),s.get(1)))m.addRow(new Object[]{f.getName(),"🙂",""});return m;}return null;}
 public String getType(Uri u){List<String>s=u.getPathSegments();if(s.isEmpty())return null;if(s.get(0).equals("metadata"))return "vnd.android.cursor.dir/vnd."+AUTH+".metadata";if(s.get(0).equals("stickers"))return "vnd.android.cursor.dir/vnd."+AUTH+".stickers";return u.toString().endsWith(".png")?"image/png":"image/webp";}
 public AssetFileDescriptor openAssetFile(Uri u,String mode)throws FileNotFoundException{List<String>s=u.getPathSegments();if(!mode.equals("r")||s.size()!=3||!s.get(0).equals("stickers_asset")||!valid(s.get(1))||!s.get(2).matches("[a-zA-Z0-9_.-]+")||s.get(2).contains(".."))throw new FileNotFoundException();File f=new File(dir(getContext(),s.get(1)),s.get(2));return new AssetFileDescriptor(ParcelFileDescriptor.open(f,ParcelFileDescriptor.MODE_READ_ONLY),0,f.length());}
 public Uri insert(Uri u,ContentValues v){throw new UnsupportedOperationException();}public int update(Uri u,ContentValues v,String s,String[] a){throw new UnsupportedOperationException();}public int delete(Uri u,String s,String[] a){throw new UnsupportedOperationException();}
}
