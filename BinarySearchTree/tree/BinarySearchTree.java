package tree;

public class BinarySearchTree {
	Node root;
    Node savedDeletedNode;
    int leaves;
    int height;
    int compareVal=0; //Used in the height() method to get the height of the tree.
    boolean isValid=false; //Automatically set to false until proven true.
	
	public BinarySearchTree() {
		this.root=null;
	}
	
	//****** INSERT ***************************
	public void insert(int key) {
		this.root = insert(root,key);
	}

	private Node insert(Node current, int key) {
		if(current==null) {
			current = new Node(key);
			return current;
		}
		if(key<current.key) {
			current.left = insert(current.left,key);
		}else {
			if(key > current.key) {
				current.right = insert(current.right,key);	
			}
		}
		return current;
	}
	
	//****** SEARCH ***************************
	public Node search(int value) {
		Node node = search(this.root,value);
		return node;
	}
	
	private Node search(Node current, int value){
        if(current==null){
            return current;
        }
        if(value==current.key) {
            System.out.printf("Value Found: %s\n", current.key);
            return current;
        } else if(value<current.key){ 
            return search(current.left, value);
        } else if(value>current.key ){
            return search(current.right, value);
        }
		return null;
	}
	//****** DELETE ***************************
	public void delete(int key) {
        if(this.root.key == key){
            this.savedDeletedNode = deleteRoot(this.root);
            return;
        }
		delete(this.root,key); 
	}
	
	private Node delete(Node current, int value){

        if(current.right!=null && value == current.right.key)  {
            if(hasChildren(current.right)){
                this.savedDeletedNode = deleteRightChild(current); 
            } else {
                this.savedDeletedNode = current.right;
                current.right = null;
            }
            return current;
       } 
        if(current.left!=null && value == current.left.key){
            if(hasChildren(current.left)){
                savedDeletedNode = deleteLeftChild(current);
            } else {
                this.savedDeletedNode = current.left;
                current.left = null;
            }
                
            return current;
        } else if(value<current.key){
            return delete(current.left, value);
        } else if(value>current.key){
            return delete(current.right,value);
        }
		return null;
	}
    
    //If value selected is the ROOT of the tree, current root is deleted and a new root is initialized. 
    public Node deleteRoot(Node root){
        Node deletedNode = this.root;

       if(hasBothChildren(root)){
            Node temp = root.left;
            this.root = this.root.right;
            Node lowestLeftNode = lowestLeftNode(root.right); 
            lowestLeftNode.left = temp; 

        } else if(hasLeftChild(root)&&!hasRightChild(root)){
            this.root = this.root.left;

        } else if(!hasLeftChild(root)&&hasRightChild(root)){
            this.root = this.root.right;
        } else {
            System.out.print("ERR: TREE IS EMPTY, PLEASE INSERT A NEW ROOT NODE OR EXIT THE PROGRAM");
            this.root = null;
        }

       return deletedNode;
    }
    
    //If value selected is the left child of current root, delete root.left by referencing root.left to root.left.left
    public Node deleteLeftChild(Node current) {
        Node deletedNode = current.left;
        
        if(hasBothChildren(current.left)){

            Node temp = current.left.left;    
            current.left = current.left.right;

            if(hasChildren(current.left)){

                Node lowestLeftNode = lowestLeftNode(current.left);
                lowestLeftNode.left = temp;
                return deletedNode;
                
            }
            current.left.left = temp;
        } else if(hasLeftChild(current.left)&&!hasRightChild(current.left)){
            current.left = current.left.left;    
        } else if(!hasLeftChild(current.left)&&hasRightChild(current.left)){
            current.left = current.left.right;    
        } 
        return deletedNode;
    }    

    //If value selectged is the right child of current root, delete root.right by referencing root.right.right;
    public Node deleteRightChild(Node current) {
        Node deletedNode = current.right;

        if(hasBothChildren(current.right)){

            Node temp = current.right.left;    
            current.right = current.right.right;

            if(hasLeftChild(current.right)){
                Node lowestLeftNode = lowestLeftNode(current.right);
                lowestLeftNode.left = temp;
                return deletedNode;
            }
            current.right.left = temp;
        } else if(hasLeftChild(current.right)&&!hasRightChild(current.right)){
            current.right = current.right.left;    
        } else if(!hasLeftChild(current.right)&&hasRightChild(current.right)){
            current.right = current.right.right;    
        }        
        return deletedNode;
    }
	
	//****** Find Minimum Key Value ***************************
	public int findMin(Node node) {
        if(node==null) return -1;

        if(node.left==null){
            return node.key;
        } else {
            return findMin(node.left);
        }
	}

    public int getHeight(){
        return height(this.root);
    }
	
	//****** Height (Count in Nodes) ***************************
	public int height(Node root) {
        if(root==null) return compareVal;

        //Highest value of compareVal is copied into the height instance variable
        if(compareVal>height) height = compareVal;
        
        //compareVal increases until the end of the tree
        compareVal++;

        height(root.left);
        height(root.right);

        //Decreases value as the recursive navigation decrements
        compareVal--;

    	return height;
    }

    public int getLeaves(){
        leaves=0;
        return countLeaves(root); 
        
    }
    
    //****** Count Leaves ***************************
	public int countLeaves(Node root) {
        if(root==null) return leaves=0;
        
        if(hasLeftChild(root)){
            countLeaves(root.left);
        }

        if(hasRightChild(root)){
            countLeaves(root.right); 
        }

        if(hasNoChildren(root)){
            leaves++;
        }

    
        
		return leaves;
	}
	
	//****** isValidBST ***************************
	public boolean isValidBST(Node root) {
        if(root==null) return isValid=false; //Sets the tree to a false BST since there is no root node.

        if(!hasChildren(root)){ // Sets base case, automatically sets validity to true
            return isValid=true;
        }

        if(hasLeftChild(root)&&this.root.left.key>this.root.key||hasRightChild(root)&&this.root.right.key<this.root.key){
            isValid = false;
            System.out.println("TREE IS NOT VALID"); 
            return isValid;
        }
        
        if(hasLeftChild(root)&&this.root.left.key<this.root.key){
            isValid = true;
            System.out.printf("LEFT: %d << ROOT: %d ----> VALID\n", root.left.key, root.key); isValid = true; 
            isValidBST(root.left);
        }

        if(hasRightChild(root)&&this.root.right.key>this.root.key){
            isValid = true;
            System.out.printf("RIGHT: %d >> ROOT: %d ----> VALID\n", root.right.key, root.key);
            isValidBST(root.right);
        }
		return isValid;
	}
	
	
	public void inOrderTraversal(Node root) {
		// Left-Root-Right
		if(root!=null) {
			inOrderTraversal(root.left);
            displayNodeContents(root);
            inOrderTraversal(root.right);
		}
	}
	
	public void preOrderTraversal(Node root) {
		// Root-Left-Right
		if(root!=null) {
            displayNodeContents(root); 
			preOrderTraversal(root.left);
			preOrderTraversal(root.right);
		}
	}
   
    //Displays contents of a node when method is implemented
    public void displayNodeContents(Node root){
        if(hasChildren(root)&&hasRightChild(root)&&hasLeftChild(root)){
            System.out.printf("VAL: %d LEFT: %d RIGHT: %d\n", root.key, root.left.key, root.right.key);
        }else if(hasRightChild(root)){
            System.out.printf("VAL: %d LEFT: NULL RIGHT: %d\n", root.key, root.right.key);
        }else if(hasLeftChild(root)){
            System.out.printf("VAL: %d LEFT: %d RIGHT: NULL\n", root.key, root.left.key);
        } else {
            System.out.printf("VAL: %d LEFT: NULL RIGHT: NULL ----> LEAF\n", root.key);
        }
    }

    //Finds the minimum value of BST, or sub-BST
    public Node lowestLeftNode(Node current){
        if(current.left==null){
            return current;
        }
        return lowestLeftNode(current.left);
    }

    //Checks if current node has any child nodes
    public boolean hasChildren(Node current){

        if(current.right!=null||current.left!=null){
            return true;
        }

        return false;
    }
   
    //Checks if current node has a left child
    public boolean hasLeftChild(Node current){
        if(current.left!=null){
            return true;
        }
        return false;
    }

    //Checks if current node has a right child
    public boolean hasRightChild(Node current){
        if(current.right!=null){
            return true;
        }
        return false;
    }

    //Confirms if current node has both child nodes
    public boolean hasBothChildren(Node current){
        if(hasLeftChild(current)&&hasRightChild(root)){
            return true;
        }
        return false;
    }

    public boolean hasNoChildren(Node current){
        if(current.left==null&&current.right==null){
            return true;
        }
        return false;
    }

    //Checks if there are any nodes in the tree
    public boolean isEmpty(){
        if(this.root==null){
            return true;
        }
        return false;
    }
	
	public void postOrderTraversal(Node root) {
		// Left-Right-Root
		if(root!=null) {
			postOrderTraversal(root.left);
            displayNodeContents(root); 
			postOrderTraversal(root.right);
		}
	}
	
	

}
