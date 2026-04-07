interface AudioPlayable{
    void playAudio(String file);
}

interface VideoPlayable{
    void playVideo(String file);
}

class AudioPlayer implements AudioPlayable{
    @Override
    public void playAudio(String file) {
        System.out.println(file);
    }
}

class VideoPlayer implements VideoPlayable{
    @Override
    public void playVideo(String file) {
        System.out.println(file);
    }
}

class MediaPlayer{
    private AudioPlayable audio;
    private VideoPlayable video;

    public MediaPlayer(AudioPlayable audio, VideoPlayable video){
        this.audio = audio;
        this.video = video;
    }

    public AudioPlayable getAudio() {
        return audio;
    }

    public VideoPlayable getVideo() {
        return video;
    }
}
public class Main {
    public static void main(String[] args) {
        AudioPlayable aud = new AudioPlayer();
        VideoPlayable vid = new VideoPlayer();

        MediaPlayer mediaPlayer = new MediaPlayer(aud, vid);
        mediaPlayer.getAudio().playAudio("Playing audio");
        mediaPlayer.getVideo().playVideo("Playing video");
    }
}
