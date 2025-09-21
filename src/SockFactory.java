class SockFactory {
    public Sock createSock(String type) {
        if (type.equalsIgnoreCase("Sport")) {
            return new SportSocks();
        } else if (type.equalsIgnoreCase("Wool")) {
            return new WoolSocks();
        } else {
            throw new IllegalArgumentException("Invalid sock type: " + type);
        }
    }
}
