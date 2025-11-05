public class SmallMonster extends Monster {
    private String image = "\ud83d\ude08";

    SmallMonster(int sizeBoard) {
        super(sizeBoard);
    }
    public String getImage() {
        return image;
    }

    //    @Override
    public void setImage(String image) {
        this.image = image;
    }

    // переопредилим метод:
    @Override
    public boolean taskMonster(int difficultGame){
        System.out.println("Ты проскочил мимо монстра!:");
        return true;
    }

    public boolean taskMonster() {
        return super.taskMonster(0);
    }
}
