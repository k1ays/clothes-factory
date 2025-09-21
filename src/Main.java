public class Main {
    public static void main(String[] args) {
        OutfitFactory casualOutfit = new CasualOutfitFactory();
        OutfitFactory winterOutfit = new WinterOutfitFactory();

        Shoe casualShoe = casualOutfit.createShoe();
        Sock casualSock = casualOutfit.createSock();

        Shoe winterShoe = winterOutfit.createShoe();
        Sock winterSock = winterOutfit.createSock();

        System.out.println("Casual outfit (family): " + casualShoe.getName() + " + " + casualSock.getName());
        System.out.println("Winter outfit (family): " + winterShoe.getName() + " + " + winterSock.getName());
    }
}