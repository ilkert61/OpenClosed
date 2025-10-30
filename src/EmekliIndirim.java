public class EmekliIndirim implements Indirim {
    @Override
    public int indirimyuzde(int fiyat){
        return fiyat*75/100;
    }
}
