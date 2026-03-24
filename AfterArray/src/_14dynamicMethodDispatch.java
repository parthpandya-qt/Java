
    class Super1{
        public void meth1(){
            System.out.println("Super class meth 1");
        }
        public void meth2(){
            System.out.println("Super class meth 1");
        }
    }
    class Sub1 extends Super1 {
        @Override
        public void meth2(){
            System.out.println("Sub class");
        }
        public void meth3(){
            System.out.println("Super class meth 1");
        }
    }
    class _14dynamicMethodDispatch{
        public static void main(String[] args){
            Super1 s=new Sub1();
            s.meth1();
            s.meth2();
            //s.meth3();   this can not be called

        }
    }
