class oldTV{
    public void changeChannel(){
        System.out.println("Change Channel");
    }
    public void changeVolume(){
        System.out.println("Change Volume");
    }
}
class newTV extends oldTV{
    @Override
    public void changeChannel(){
        System.out.println("Change Channel of new TV");
    }
    @Override
    public void changeVolume(){
        System.out.println("Change Volume of new TV");
    }
}


class _13overriding2{
    public static void main(String[] args) {
        oldTV otv=new oldTV();
        otv.changeChannel();
        otv.changeVolume();

        oldTV otv1=new newTV();
        otv1.changeChannel();
        otv1.changeVolume();
    }
}