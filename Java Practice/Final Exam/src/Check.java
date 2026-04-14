public class Check extends Thread{
    private int st ;
    private int en ;
    public Check(int st, int en) {
        this.st = st;
        this.en = en;
    }

    public void run(){
        for(int i = en ; i >= st ; i--){
            System.out.println(i );
        }
    }
}
