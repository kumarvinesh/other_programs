interface PlayAble{
    void play();
}
class Music implements PlayAble{
    @Override
    public void play() {
        System.out.println("Play music");
    }
}
class Video implements PlayAble{
    @Override
    public void play(){
     System.out.println("play video");
    }
}
public class oopExercise4 {
    public static void main(String[] args) {
        PlayAble playMusic = new Music();
        playMusic.play();
        PlayAble playVideo = new Video();
        playVideo.play();
    }
}
