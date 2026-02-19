public class Cow {
    int cowId;
    String nickName;
    boolean alive;

    Cow firstChild;
    Cow sibling;

    public Cow(int cowId, String nickName) {
        this.cowId = cowId;
        this.nickName = nickName;
        this.alive = true;
        this.firstChild = null;
        this.sibling = null;
    }
}
