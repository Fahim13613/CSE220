//Assignment Task (must Submit)
// Complete the isBST method
public class Task6 {

   private static Boolean isBSTHelper(BSTNode root, int min, int max) {
        if (root == null) {
            return true;
        }
         if (root.elem <= min || root.elem >= max) {
            return false;
        }
         return isBSTHelper(root.left, min, root.elem)  && isBSTHelper(root.right, root.elem, max);
    }
    public static Boolean isBST( BSTNode root ){
        return isBSTHelper(root,Integer.MIN_VALUE,Integer.MAX_VALUE);
    }
    
    //===============================================================


}
