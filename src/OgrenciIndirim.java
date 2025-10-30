public class OgrenciIndirim implements Indirim {
    @Override
    public int indirimyuzde(int fiyat) {
        return fiyat*80/100;
    }
}
