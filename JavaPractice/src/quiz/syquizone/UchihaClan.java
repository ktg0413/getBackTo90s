package syquizone;


class UchihaClan extends Ninja {
    public UchihaClan(String n) {
        super(n);
    }

    /*
    Every displayName function
    will act same in subclasses

    I didn't make this in subclass
    */
//    @Override
//    public void displayName() {
//        System.out.println(name);
//    }

    public void displayClan() {
        System.out.println("Uchiha Clan");
    }
}
