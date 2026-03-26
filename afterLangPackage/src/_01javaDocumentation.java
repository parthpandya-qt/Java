/**
 * @author Parth Pandya
 * @version 2.0
 * @since 2005
 */

/**
 * this class is about Maths calculation
 * @author Parth Pandya
 *
 */
public class Maths{
    /**
     * @value  this is default value for a
     *
     *
     */
    static int a =12;
    /**
     * @value  this is default value for b
     *
     *
     */
    static int b =12;

    /**
     * this is constructor of class Math
     * @param a
     * @param b
     */
    public Maths(int a,int b){
        this.a=a;
        this.b=b;
    }

    /**
     *  this method is used to add two numbers
     * @param a this is first argument
     * @param b this is second argument
     * @return
     */

    static int add(int a, int b){
        return a+b;
    }

    /**
     *
     * @param a
     * @param b
     * @return
     */
    static int sub(int a, int b){
        return a-b;
    }

    /**
     *
     * @param a
     * @param b
     * @return
     */
    static int mul(int a, int b){
        return a*b;
    }

    /**
     *
     * @param a
     * @param b
     * @return
     */
    static int div(int a, int b){
        return a/b;
    }
}