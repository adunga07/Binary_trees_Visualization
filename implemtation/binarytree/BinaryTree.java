package trees.implemtation.binarytree;

import trees.implementation.Tree;
import trees.implementation.TreeNode;

import java.util.ArrayList;
import java.util.Iterator;


public class BinaryTree<E extends Comparable<E>> implements Tree<E> {

    public TreeNode<E> root;
    public int size = 0;

    public BinaryTree() {
    }

    public BinaryTree(E[] objects) {
        for (E o: objects)
            insert(o);
    }

    private boolean search(TreeNode<E> root, E e){
        if(root == null)
            return false;
        else if(e.compareTo(root.element) == 0)
            return true;
        else{
            if(e.compareTo(root.element) > 0)
                return search(root.right, e);
            else
                return search(root.left, e);
        }
    }

  
    public boolean search(E e) {
        return search(root, e);
    }

    public TreeNode<E> insert(TreeNode<E> root, E e){
        if(root == null)
            root = createNewNode(e);
        else{
            if(e.compareTo(root.element) > 0)
                root.right = insert(root.right, e);
            else if(e.compareTo(root.element) < 0)
                root.left = insert(root.left, e);
            else
                return null;
        }
        return root;

    }

    @Override
    public boolean insert(E e) {
        root = insert(root,e);
        if(root == null)
            return false;
        size++;
        return true;
    }

    public TreeNode<E> createNewNode(E e){
        return new TreeNode<>(e);
    }



    public TreeNode<E> getRoot(){
        return root;
    }



    public ArrayList<TreeNode<E>> path(E e){
        ArrayList<TreeNode<E>> list = new ArrayList<>();
        TreeNode<E> current = root;
        while(current != null){
            list.add(current);
            if(e.compareTo(current.element) < 0)
                current = current.left;
            else if(e.compareTo(current.element) > 0)
                current = current.right;
            else
                break;
        }
        return list;
    }

    @Override
    public boolean isEmpty() {
        return getSize() == 0;
    }


	public TreeNode<E> delete(TreeNode<E> root, E e){
        if(root == null)
            return null;

        if(e.compareTo(root.element) > 0)
            root.right = delete(root.right, e);
        else if(e.compareTo(root.element) < 0)
            root.left = delete(root.left, e);

        else{
            if(root.left == null && root.right == null)
                root = null;
            else if(root.left == null)
                root = root.right;
            else if(root.right == null)
                root = root.left;
            else {
                root.element = findMax(root.left);
                root.left = delete(root.left, root.element);
            }
        }
        return root;
    }

    private E findMax(TreeNode<E> root){
        TreeNode<E> temp = root;
        while(temp.right != null)
            temp = temp.right;
        return temp.element;
    }

    @Override
    public boolean delete(E e) {
        root = delete(root, e);
        if(root == null)
            return false;
        size--;
        return true;
    }

    @Override
    public Iterator<E> iterator() {
        return null;
    }

	@Override
	public int getSize() {
		return size;
	}
    
}

