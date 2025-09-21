interface OutfitFactory {
    Shoe createShoe();
    Sock createSock();
}

class CasualOutfitFactory implements OutfitFactory {
    private final ShoeFactory shoeFactory = new ShoeFactory();
    private final SockFactory sockFactory = new SockFactory();

    public Shoe createShoe() {
        return shoeFactory.createShoe("Sneakers");
    }

    public Sock createSock() {
        return sockFactory.createSock("Sport");
    }
}

class WinterOutfitFactory implements OutfitFactory {
    private final ShoeFactory shoeFactory = new ShoeFactory();
    private final SockFactory sockFactory = new SockFactory();

    public Shoe createShoe() {
        return shoeFactory.createShoe("Boots");
    }

    public Sock createSock() {
        return sockFactory.createSock("Wool");
    }
}