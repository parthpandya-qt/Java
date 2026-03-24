class _17stringQuestion{
    public static void main(String[] args){
        String a = "programmer@gamil.com";
        if(a.matches(".*gamil.*")){
            int index = a.indexOf("@");
            int size = a.length();
            System.out.println(a.substring(0,index));
            System.out.println(a.substring(index+1,size));
        }
    }
}