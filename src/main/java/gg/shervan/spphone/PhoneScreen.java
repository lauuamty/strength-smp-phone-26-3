package gg.shervan.spphone;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class PhoneScreen extends Screen {
    private static final int BG=0xFF090711, PANEL=0xFF191425, PURPLE=0xFFAA83FF, WHITE=0xFFF8F5FF, MUTED=0xFFB8AFC8;
    private String app="HOME";

    public PhoneScreen(){ super(Text.literal("SP-SHERVAN PHONE")); }

    @Override public void render(DrawContext d,int mx,int my,float delta){
        int w=310,h=520,x=(width-w)/2,y=(height-h)/2;
        d.fill(0,0,width,height,0x99030008);
        box(d,x-7,y-7,w+14,h+14,0xFF393342);
        box(d,x-3,y-3,w+6,h+6,0xFF050409);
        box(d,x,y,w,h,BG);
        box(d,x+111,y+10,88,22,0xFF020204);
        d.drawTextWithShadow(textRenderer,"9:41",x+18,y+17,WHITE);
        d.drawTextWithShadow(textRenderer,"●  ▮  ▰",x+w-66,y+17,WHITE);
        if(app.equals("HOME")) home(d,x,y,w,h); else app(d,x,y,w,h);
        box(d,x+111,y+h-14,88,4,WHITE);
        super.render(d,mx,my,delta);
    }

    private void home(DrawContext d,int x,int y,int w,int h){
        d.drawTextWithShadow(textRenderer,"SUNDAY, DECEMBER 20",x+20,y+55,MUTED);
        d.drawTextWithShadow(textRenderer,"Good afternoon.",x+20,y+76,WHITE);
        box(d,x+18,y+105,w-36,83,0xFF29213A);
        d.drawTextWithShadow(textRenderer,"SHERVAN SMP",x+32,y+120,PURPLE);
        d.drawTextWithShadow(textRenderer,"Your world. Your people.",x+32,y+143,WHITE);
        d.drawTextWithShadow(textRenderer,"SP-SHERVAN PHONE",x+32,y+164,MUTED);
        String[][] a={{"Messages","Calls","Contacts"},{"Camera","Photos","Google"},{"YouTube","Cases","Settings"}};
        int sy=y+218;
        for(int r=0;r<3;r++)for(int c=0;c<3;c++){
            int ax=x+23+c*88,ay=sy+r*82;
            box(d,ax,ay,58,56,color(a[r][c]));
            d.drawCenteredTextWithShadow(textRenderer,icon(a[r][c]),ax+29,ay+20,WHITE);
            d.drawCenteredTextWithShadow(textRenderer,a[r][c],ax+29,ay+62,WHITE);
        }
        box(d,x+18,y+h-86,w-36,48,0xFF30263F);
        d.drawCenteredTextWithShadow(textRenderer,"PHONE     BROWSER     MUSIC     SETTINGS",x+w/2,y+h-68,WHITE);
    }

    private void app(DrawContext d,int x,int y,int w,int h){
        d.drawTextWithShadow(textRenderer,"‹",x+18,y+53,PURPLE);
        d.drawTextWithShadow(textRenderer,app,x+43,y+53,WHITE);
        d.drawTextWithShadow(textRenderer,"SP-SHERVAN PHONE",x+20,y+82,MUTED);
        switch(app){
            case "Messages" -> card(d,x+16,y+115,w-32,"Messages","Chat transport integration is not connected yet.");
            case "Calls" -> card(d,x+16,y+115,w-32,"Calls","Voice and video calls need a signaling/relay service.");
            case "Contacts" -> card(d,x+16,y+115,w-32,"Contacts","Player contact synchronization is not connected yet.");
            case "Camera" -> card(d,x+16,y+115,w-32,"Camera","Minecraft screenshot: press F2.");
            case "Photos" -> card(d,x+16,y+115,w-32,"Photos","Your Minecraft screenshots are saved by the game.");
            case "Google" -> card(d,x+16,y+115,w-32,"Google","Embedded browser integration is not connected yet.");
            case "YouTube" -> card(d,x+16,y+115,w-32,"YouTube","Embedded video playback is not connected yet.");
            case "Cases" -> {String[] cs={"Obsidian","Violet Glass","Midnight","Aurora","Royal Purple"};for(int i=0;i<cs.length;i++)card(d,x+16,y+110+i*65,w-32,cs[i],i==0?"Selected":"Case preview");}
            case "Settings" -> {
                card(d,x+16,y+115,w-32,"Appearance","AMOLED Purple");
                card(d,x+16,y+188,w-32,"About","SP-SHERVAN PHONE");
                card(d,x+16,y+261,w-32,"Credits","PhoneLink by kagaries — MIT attribution retained where applicable.");
                card(d,x+16,y+356,w-32,"Ownership","Shervan SMP branding and original assets reserved to Shervan SMP.");
            }
        }
    }

    private void card(DrawContext d,int x,int y,int w,String title,String sub){card(d,x,y,w,title,sub,58);}
    private void card(DrawContext d,int x,int y,int w,String title,String sub,int h){
        box(d,x,y,w,h,PANEL);d.drawTextWithShadow(textRenderer,title,x+14,y+12,WHITE);
        d.drawTextWithShadow(textRenderer,sub,x+14,y+34,MUTED);
    }
    private int color(String s){return switch(s){
        case "Messages","Calls"->0xFF267C59;case "Contacts"->0xFF4C6CA8;case "Camera"->0xFF514A5D;
        case "Photos"->0xFFB65E7B;case "Google"->0xFF444B5C;case "YouTube"->0xFFB52F3D;
        case "Cases"->0xFF7954B9;default->0xFF57416F;};}
    private String icon(String s){return switch(s){case "Messages"->"MSG";case "Calls"->"CALL";case "Contacts"->"PEEP";case "Camera"->"CAM";case "Photos"->"PHOTO";case "Google"->"G";case "YouTube"->"YT";case "Cases"->"CASE";default->"SET";};}
    private void box(DrawContext d,int x,int y,int w,int h,int c){d.fill(x+4,y,x+w-4,y+h,c);d.fill(x,y+4,x+w,y+h-4,c);d.fill(x+2,y+2,x+w-2,y+h-2,c);}

    @Override public boolean mouseClicked(double mx,double my,int button){
        int x=(width-310)/2,y=(height-520)/2;
        if(app.equals("HOME")){
            String[][] a={{"Messages","Calls","Contacts"},{"Camera","Photos","Google"},{"YouTube","Cases","Settings"}};
            for(int r=0;r<3;r++)for(int c=0;c<3;c++){int ax=x+23+c*88,ay=y+218+r*82;if(mx>=ax&&mx<=ax+58&&my>=ay&&my<=ay+76){app=a[r][c];return true;}}
        }else if(mx<x+40&&my<y+90){app="HOME";return true;}
        return super.mouseClicked(mx,my,button);
    }
    @Override public boolean keyPressed(int key,int scan,int mods){
        if(key==GLFW.GLFW_KEY_ESCAPE||key==GLFW.GLFW_KEY_BACKSPACE){if(!app.equals("HOME"))app="HOME";else close();return true;}
        return super.keyPressed(key,scan,mods);
    }
    @Override public boolean shouldPause(){return false;}
}
