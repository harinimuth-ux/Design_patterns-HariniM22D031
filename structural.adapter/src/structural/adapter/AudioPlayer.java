package structural.adapter;

public class AudioPlayer implements MediaPlayer {
    MediaAdapter mediaAdapter;

    @Override
    public void play(String audioType, String fileName) {
        if(audioType.equalsIgnoreCase("mp3")){
            System.out.println("Playing mp3 file: "+fileName);
        } else if(audioType.equalsIgnoreCase("vlc") || audioType.equalsIgnoreCase("mp4")){
            mediaAdapter = new MediaAdapter(audioType);
            mediaAdapter.play(audioType, fileName);
        } else {
            System.out.println("Invalid media: "+audioType+" format not supported");
        }
    }
}

// Supporting classes for Adapter
class VlcPlayer implements AdvancedMediaPlayer{
    public void playVlc(String fileName){ System.out.println("Playing vlc file: "+fileName); }
    public void playMp4(String fileName){}
}
class Mp4Player implements AdvancedMediaPlayer{
    public void playVlc(String fileName){}
    public void playMp4(String fileName){ System.out.println("Playing mp4 file: "+fileName); }
}
