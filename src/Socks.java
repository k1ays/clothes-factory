interface Sock {
    String getName();
}

class SportSocks implements Sock {
    public String getName() { return "Sport Socks"; }
}

class WoolSocks implements Sock {
    public String getName() { return "Wool Socks"; }
}