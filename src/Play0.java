import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.*;

public class Play0 extends Thread{
    Player player;
    String music;
    public Play0(String file) {
        this.music = file;
    }
    public void run() {
        try {
            play();
        } catch (FileNotFoundException | JavaLayerException e) {
            e.printStackTrace();
        }
    }
    public void play() throws FileNotFoundException, JavaLayerException {
        BufferedInputStream buffer = new BufferedInputStream(new FileInputStream(music));
        player = new Player(buffer);
        player.play();
    }

    //初始化背景音乐
    static Play0 play0=new Play0("C:\\Users\\86151\\Music\\柳轻颂 - Can We Kiss Forever (重音钢琴版).mp3\\");

/*
    //游戏胜利音效
    static Play0 play01=new Play0("C:\\Users\\86151\\Downloads\\胜利小号音效下载.wav\\");
    //游戏失败音效
    static Play0 play02=new Play0("C:\\Users\\86151\\Downloads\\卡通游戏失败的声音.wav\\");

*/
} 