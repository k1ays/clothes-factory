class ShoeFactory {
    public Shoe createShoe(String type) {
        if (type.equalsIgnoreCase("Sneakers")) {
            return new Sneakers();
        } else if (type.equalsIgnoreCase("Boots")) {
            return new Boots();
        } else {
            throw new IllegalArgumentException("Invalid shoe type: " + type);
        }
    }
}