interface Player{
    void play(String name);
}

class Oldplayer {
    public void playFile(String name){
        System.out.println(name);
    }
}
public class Adapter implements Player{
    private Oldplayer oldplayer = new Oldplayer();
    @Override
    public void play(String name) {
        oldplayer.playFile(name);
    }
}
