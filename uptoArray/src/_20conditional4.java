import java.util.Scanner;

class _20conditional4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = sc.nextLine();
        String protocol = url.substring(0, url.indexOf(":"));
        if(protocol.equals("http")){
            System.out.println("HTTP");
        }else if(protocol.equals("https")){
            System.out.println("HTTPS");

        }else{
            System.out.println("ftp");
        }
        String type = url.substring(url.lastIndexOf('.')+1);
        if(type.equals("org")){
            System.out.println("org");
        }else if(type.equals("com")){
            System.out.println("com");
        }else if(type.equals("net")){
            System.out.println("net");
        }




    }
}