public class FixedWindowState {
    int requestCount;
    long windowStart;
    long lastAccessTime;

    public  FixedWindowState(){};
    public FixedWindowState(int requestCount, long windowStart, long lastAccessTime){
        this.requestCount = requestCount;
        this.windowStart = windowStart;
        this.lastAccessTime = lastAccessTime;
    }
}
