package pl.gazikclient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
public class GazikHudEditorScreen extends Screen {
 private String drag=null; private int dx,dy;
 public GazikHudEditorScreen(){super(Text.literal("GazikClient - Edytuj HUD"));}
 protected void init(){ addDrawableChild(ButtonWidget.builder(Text.literal("Gotowe [ESC]"),b->close()).dimensions(width-112,10,102,22).build()); addDrawableChild(ButtonWidget.builder(Text.literal("Resetuj pozycje"),b->{ClientConfig c=ClientConfig.get();c.fpsX=8;c.fpsY=8;c.coordsX=8;c.coordsY=24;c.keysX=8;c.keysY=48;c.pingX=8;c.pingY=122;c.armorX=8;c.armorY=144;ClientConfig.save();}).dimensions(width-230,10,110,22).build()); }
 public void render(DrawContext c,int mx,int my,float d){renderBackground(c,mx,my,d);ClientConfig v=ClientConfig.get();c.drawCenteredTextWithShadow(textRenderer,Text.literal("§6GAZIKCLIENT / EDYTOR HUD"),width/2,18,0xffffff);c.drawCenteredTextWithShadow(textRenderer,Text.literal("Przeciągaj elementy myszką — pozycje zapisują się automatycznie"),width/2,34,0xcccccc);var mc=net.minecraft.client.MinecraftClient.getInstance();if(v.showFps)box(c,"FPS: "+mc.getCurrentFps(),v.fpsX,v.fpsY);if(v.showCoords&&mc.player!=null){var p=mc.player.getBlockPos();box(c,"X "+p.getX()+" Y "+p.getY()+" Z "+p.getZ(),v.coordsX,v.coordsY);}if(v.showKeystrokes)box(c,"W   A S D   JUMP",v.keysX,v.keysY);if(v.showPing)box(c,"Ping",v.pingX,v.pingY);if(v.showArmorStatus)box(c,"Armor Status",v.armorX,v.armorY);super.render(c,mx,my,d);}
 private void box(DrawContext c,String t,int x,int y){int w=Math.max(80,textRenderer.getWidth(t)+16);c.fill(x,y,x+w,y+24,0xDD151519);c.fill(x,y,x+w,y+3,0xffff7900);c.drawBorder(x,y,w,24,0xffeeeeee);c.drawTextWithShadow(textRenderer,t,x+7,y+8,0xffffff);}
 public boolean mouseClicked(double x,double y,int b){if(b==0){ClientConfig c=ClientConfig.get();String[] ids={"fps","coords","keys","ping","armor"};int[][] pos={{c.fpsX,c.fpsY},{c.coordsX,c.coordsY},{c.keysX,c.keysY},{c.pingX,c.pingY},{c.armorX,c.armorY}};boolean[] on={c.showFps,c.showCoords,c.showKeystrokes,c.showPing,c.showArmorStatus};for(int i=0;i<ids.length;i++)if(on[i]&&x>=pos[i][0]&&x<=pos[i][0]+210&&y>=pos[i][1]&&y<=pos[i][1]+70){drag=ids[i];dx=(int)x-pos[i][0];dy=(int)y-pos[i][1];return true;}}return super.mouseClicked(x,y,b);}
 public boolean mouseDragged(double x,double y,int b,double ax,double ay){if(drag!=null&&b==0){ClientConfig c=ClientConfig.get();int nx=Math.max(0,Math.min(width-80,(int)x-dx)),ny=Math.max(0,Math.min(height-25,(int)y-dy));switch(drag){case "fps"->{c.fpsX=nx;c.fpsY=ny;}case "coords"->{c.coordsX=nx;c.coordsY=ny;}case "keys"->{c.keysX=nx;c.keysY=ny;}case "ping"->{c.pingX=nx;c.pingY=ny;}case "armor"->{c.armorX=nx;c.armorY=ny;}}return true;}return super.mouseDragged(x,y,b,ax,ay);}
 public boolean mouseReleased(double x,double y,int b){if(b==0&&drag!=null){drag=null;ClientConfig.save();return true;}return super.mouseReleased(x,y,b);}
 public boolean shouldPause(){return false;}
}
